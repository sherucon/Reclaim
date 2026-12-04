package dev.reclaim.app.ui.settings

import android.content.Intent
import android.os.PowerManager
import android.provider.Settings
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import dev.reclaim.app.AppContainer
import dev.reclaim.app.BuildConfig
import dev.reclaim.app.design.ReclaimColors
import dev.reclaim.app.design.Space
import dev.reclaim.app.design.components.CircleIconButton
import dev.reclaim.app.design.components.PaperPanel
import dev.reclaim.app.design.components.PillButton
import dev.reclaim.app.design.components.PillStyle
import dev.reclaim.app.design.components.ScreenScaffold
import dev.reclaim.app.design.components.StatusPill
import dev.reclaim.app.design.components.SwitchRow
import dev.reclaim.app.design.icons.ReclaimIcons
import dev.reclaim.app.domain.model.AppSettings
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@Composable
fun SettingsScreen(
    container: AppContainer,
    onClose: () -> Unit,
) {
    val settings by produceState<AppSettings?>(initialValue = null) {
        container.settingsRepository.settings.collectLatest { value = it }
    }
    val scope = rememberCoroutineScope()
    val current = settings
    val context = LocalContext.current
    val powerManager = remember { context.getSystemService(PowerManager::class.java) }
    var ignoringBattery by remember {
        mutableStateOf(powerManager?.isIgnoringBatteryOptimizations(context.packageName) == true)
    }

    LifecycleEventEffect(Lifecycle.Event.ON_RESUME) {
        ignoringBattery = powerManager?.isIgnoringBatteryOptimizations(context.packageName) == true
    }

    ScreenScaffold(
        title = "Settings",
        headerActions = {
            CircleIconButton(
                icon = ReclaimIcons.Close,
                contentDescription = "Close settings",
                onClick = onClose,
            )
        },
    ) {
        PaperPanel {
            Text(
                text = "Privacy",
                style = MaterialTheme.typography.titleLarge,
                color = ReclaimColors.Ink,
            )
            SwitchRow(
                title = "Anonymous analytics",
                detail = "Usage events and crash reports. No apps, sites, or content.",
                checked = current?.analyticsEnabled == true,
                onCheckedChange = { enabled -> setAnalytics(scope, container, enabled) },
            )
        }

        Spacer(Modifier.height(Space.cardGap))

        PaperPanel {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "Stay awake",
                    style = MaterialTheme.typography.titleLarge,
                    color = ReclaimColors.Ink,
                    modifier = Modifier.weight(1f),
                )
                StatusPill(active = ignoringBattery)
            }
            Spacer(Modifier.height(Space.xs))
            Text(
                text = "MIUI freezes background apps, which stops blocking silently. " +
                    "Set Reclaim to no restrictions so it keeps watching.",
                style = MaterialTheme.typography.bodyMedium,
                color = ReclaimColors.Muted,
            )
            Spacer(Modifier.height(Space.lg))
            PillButton(
                text = "Open battery settings",
                onClick = {
                    context.startActivity(
                        Intent(Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS)
                            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK),
                    )
                },
                modifier = Modifier.fillMaxWidth(),
                style = PillStyle.Secondary,
            )
        }

        Spacer(Modifier.height(Space.cardGap))

        PaperPanel {
            Text(
                text = "Setup",
                style = MaterialTheme.typography.titleLarge,
                color = ReclaimColors.Ink,
            )
            Spacer(Modifier.height(Space.xs))
            Text(
                text = "Run the questions again and rebuild your plan. Your current rules stay until you finish.",
                style = MaterialTheme.typography.bodyMedium,
                color = ReclaimColors.Muted,
            )
            Spacer(Modifier.height(Space.lg))
            PillButton(
                text = "Run setup again",
                onClick = {
                    scope.launch {
                        container.settingsRepository.update {
                            it.copy(onboardingComplete = false, onboardingStep = "welcome")
                        }
                        onClose()
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                style = PillStyle.Secondary,
            )
        }

        Spacer(Modifier.height(Space.cardGap))

        PaperPanel {
            Text(
                text = "Reclaim ${BuildConfig.VERSION_NAME}",
                style = MaterialTheme.typography.titleMedium,
                color = ReclaimColors.Ink,
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = "Free and open source under GPL-3.0. No account, no cloud, no ads.",
                style = MaterialTheme.typography.bodyMedium,
                color = ReclaimColors.Muted,
            )
        }
    }
}

private fun setAnalytics(
    scope: CoroutineScope,
    container: AppContainer,
    enabled: Boolean,
) {
    scope.launch {
        container.settingsRepository.update { it.copy(analyticsEnabled = enabled) }
        container.analytics.setEnabled(enabled)
        container.crashReporter.setEnabled(enabled)
        if (!enabled) container.analytics.reset()
    }
}
