package dev.reclaim.app.ui.reels

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.reclaim.app.design.ReclaimColors
import dev.reclaim.app.design.ReclaimTheme
import dev.reclaim.app.design.Space
import dev.reclaim.app.design.components.IconBubble
import dev.reclaim.app.design.components.InkDivider
import dev.reclaim.app.design.components.PaperPanel
import dev.reclaim.app.design.components.PillToggle
import dev.reclaim.app.design.components.PlatformGlyph
import dev.reclaim.app.design.components.ScreenScaffold
import dev.reclaim.app.design.components.SegmentedPills
import dev.reclaim.app.design.icons.ReclaimIcons
import dev.reclaim.app.domain.model.AppSettings
import dev.reclaim.app.domain.model.DetectionStrength
import dev.reclaim.app.domain.model.Platform
import dev.reclaim.app.domain.model.Sensitivity

@Composable
fun ReelsScreen(
    settings: AppSettings,
    onUpdate: ((AppSettings) -> AppSettings) -> Unit,
    modifier: Modifier = Modifier,
) {
    val sensitivity = settings.sensitivity
    val enabledPlatforms = settings.contentPlatforms

    ScreenScaffold(
        modifier = modifier,
        title = "Reels",
        subtitle = "A budget for short video, applied where you actually scroll.",
    ) {
        BudgetPanel(
            sensitivity = sensitivity,
            onSensitivityChange = { level -> onUpdate { it.copy(sensitivity = level) } },
        )

        Spacer(Modifier.height(Space.cardGap))

        PaperPanel {
            Text(
                text = "Where it applies",
                style = MaterialTheme.typography.titleLarge,
                color = ReclaimColors.Ink,
            )
            Spacer(Modifier.height(Space.xs))
            Text(
                text = "Turn each surface on or off.",
                style = MaterialTheme.typography.bodyMedium,
                color = ReclaimColors.Muted,
            )
            Spacer(Modifier.height(Space.md))
            InkDivider()
            Platform.entries.filter { it.detection != DetectionStrength.None }.forEachIndexed { index, platform ->
                ReelsPlatformRow(
                    platform = platform,
                    enabledPlatforms = enabledPlatforms,
                    onUpdate = onUpdate,
                )
                if (index != Platform.entries.count { it.detection != DetectionStrength.None } - 1) InkDivider()
            }
        }

        Spacer(Modifier.height(Space.cardGap))

        PaperPanel {
            Row(verticalAlignment = Alignment.Top) {
                IconBubble(icon = ReclaimIcons.Shield)
                Spacer(Modifier.width(Space.md))
                Column {
                    Text(
                        text = "The endless part only",
                        style = MaterialTheme.typography.titleMedium,
                        color = ReclaimColors.Ink,
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = "Chats, comments, and stories are left alone. " +
                            "Reclaim steps in when the feed becomes a slot machine.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = ReclaimColors.Muted,
                    )
                }
            }
        }
    }
}

@Composable
private fun BudgetPanel(
    sensitivity: Sensitivity,
    onSensitivityChange: (Sensitivity) -> Unit,
) {
    PaperPanel {
        Text(
            text = "Scroll budget",
            style = MaterialTheme.typography.labelMedium,
            color = ReclaimColors.Muted,
        )
        Spacer(Modifier.height(Space.xs))
        Row(verticalAlignment = Alignment.Bottom) {
            Text(
                text = formatScreens(sensitivity.budgetScreens),
                style = MaterialTheme.typography.displayLarge,
                color = ReclaimColors.Ink,
            )
            Spacer(Modifier.width(Space.sm))
            Text(
                text = if (sensitivity.budgetScreens == 1f) "screen" else "screens",
                style = MaterialTheme.typography.bodyLarge,
                color = ReclaimColors.Ink,
                modifier = Modifier.padding(bottom = 4.dp),
            )
        }
        Spacer(Modifier.height(Space.xs))
        Text(
            text = "${budgetDescription(sensitivity)}, then a ${sensitivity.cooldownSeconds} second pause.",
            style = MaterialTheme.typography.bodyMedium,
            color = ReclaimColors.Muted,
        )
        Spacer(Modifier.height(Space.lg))
        InkDivider()
        Spacer(Modifier.height(Space.lg))
        SegmentedPills(
            options = Sensitivity.entries.toList(),
            selected = sensitivity,
            onSelect = onSensitivityChange,
            label = ::sensitivityLabel,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

@Composable
private fun ReelsPlatformRow(
    platform: Platform,
    enabledPlatforms: Set<String>,
    onUpdate: ((AppSettings) -> AppSettings) -> Unit,
) {
    val checked = platform.key in enabledPlatforms
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        PlatformGlyph(platform = platform, size = 36.dp)
        Spacer(Modifier.width(Space.md))
        Text(
            text = platform.displayName,
            style = MaterialTheme.typography.bodyLarge,
            color = ReclaimColors.Ink,
            modifier = Modifier.weight(1f),
        )
        PillToggle(
            checked = checked,
            onCheckedChange = { enabled ->
                onUpdate { current ->
                    current.copy(
                        contentPlatforms = if (enabled) {
                            current.contentPlatforms + platform.key
                        } else {
                            current.contentPlatforms - platform.key
                        },
                    )
                }
            },
            contentDescription = platform.displayName,
        )
    }
}

private fun sensitivityLabel(sensitivity: Sensitivity): String =
    when (sensitivity) {
        Sensitivity.RELAXED -> "Gentle"
        Sensitivity.BALANCED -> "Balanced"
        Sensitivity.STRICT -> "Strict"
    }

private fun budgetDescription(sensitivity: Sensitivity): String =
    when (sensitivity) {
        Sensitivity.RELAXED -> "Three screens"
        Sensitivity.BALANCED -> "One and a half screens"
        Sensitivity.STRICT -> "Less than one screen"
    }

private fun formatScreens(screens: Float): String =
    if (screens % 1f == 0f) screens.toInt().toString() else screens.toString()

@Preview(showBackground = true, backgroundColor = 0xFFECECF0)
@Composable
private fun ReelsPreview() {
    ReclaimTheme {
        ReelsScreen(settings = AppSettings(), onUpdate = {})
    }
}
