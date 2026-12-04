package dev.reclaim.app.ui.home

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import dev.reclaim.app.design.ReclaimColors
import dev.reclaim.app.design.ReclaimTheme
import dev.reclaim.app.design.Space
import dev.reclaim.app.design.components.CircleIconButton
import dev.reclaim.app.design.components.InkDivider
import dev.reclaim.app.design.components.PaperPanel
import dev.reclaim.app.design.components.ScreenScaffold
import dev.reclaim.app.design.components.SwitchRow
import dev.reclaim.app.design.icons.ReclaimIcons
import dev.reclaim.app.domain.model.AppSettings
import dev.reclaim.app.domain.model.PlatformRegistry
import dev.reclaim.app.ui.common.rememberGreeting

private fun protectionSummary(active: Int): String =
    when (active) {
        0 -> "No protections on yet."
        1 -> "One of three protections on."
        2 -> "Two of three protections on."
        else -> "All three protections on."
    }

@Composable
fun HomeScreen(
    settings: AppSettings,
    onOpenSettings: () -> Unit,
    onUpdate: ((AppSettings) -> AppSettings) -> Unit,
    onFeatureToggled: (String, Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    val active = listOf(
        settings.appBlockingEnabled,
        settings.contentBlockingEnabled,
        settings.webBlockingEnabled,
    ).count { it }

    val blockedApps = PlatformRegistry.all.count { platform ->
        platform.packages.any { it in settings.blockedPackages }
    }

    ScreenScaffold(
        modifier = modifier,
        title = rememberGreeting(),
        subtitle = protectionSummary(active),
        headerActions = {
            CircleIconButton(
                icon = ReclaimIcons.Settings,
                contentDescription = "Settings",
                onClick = onOpenSettings,
            )
        },
    ) {
        PaperPanel {
            Text(
                text = "Protection",
                style = MaterialTheme.typography.titleLarge,
                color = ReclaimColors.Ink,
            )
            Spacer(Modifier.height(Space.xs))

            SwitchRow(
                title = "Apps",
                detail = when {
                    blockedApps == 0 -> "Nothing blocked yet"
                    !settings.appBlockingEnabled -> "$blockedApps chosen, blocking is off"
                    else -> "$blockedApps blocked, downtime included"
                },
                checked = settings.appBlockingEnabled,
                onCheckedChange = { enabled ->
                    onFeatureToggled("app_blocking", enabled)
                    onUpdate { it.copy(appBlockingEnabled = enabled) }
                },
            )
            InkDivider()
            SwitchRow(
                title = "Reels",
                detail = "Short video in chosen apps",
                checked = settings.contentBlockingEnabled,
                onCheckedChange = { enabled ->
                    onFeatureToggled("reels_blocking", enabled)
                    onUpdate { it.copy(contentBlockingEnabled = enabled) }
                },
            )
            InkDivider()
            SwitchRow(
                title = "Web",
                detail = "Social sites in every browser",
                checked = settings.webBlockingEnabled,
                onCheckedChange = { enabled ->
                    onFeatureToggled("web_blocking", enabled)
                    onUpdate { it.copy(webBlockingEnabled = enabled) }
                },
            )
        }

        Spacer(Modifier.height(Space.section))

        Text(
            text = "Reclaim runs on this phone. No account, no cloud, and your blocked apps and sites stay here.",
            style = MaterialTheme.typography.bodyMedium,
            color = ReclaimColors.Muted,
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFECECF0)
@Composable
private fun HomePreview() {
    ReclaimTheme {
        HomeScreen(
            settings = AppSettings(),
            onOpenSettings = {},
            onUpdate = {},
            onFeatureToggled = { _, _ -> },
        )
    }
}
