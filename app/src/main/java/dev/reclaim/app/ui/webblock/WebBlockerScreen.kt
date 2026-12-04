package dev.reclaim.app.ui.webblock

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
import dev.reclaim.app.design.components.InkCheck
import dev.reclaim.app.design.components.InkDivider
import dev.reclaim.app.design.components.PaperPanel
import dev.reclaim.app.design.components.PillToggle
import dev.reclaim.app.design.components.ScreenScaffold
import dev.reclaim.app.design.icons.ReclaimIcons
import dev.reclaim.app.domain.model.AppSettings
import dev.reclaim.app.domain.model.DomainCategory

@Composable
fun WebBlockerScreen(
    settings: AppSettings,
    onUpdate: ((AppSettings) -> AppSettings) -> Unit,
    modifier: Modifier = Modifier,
) {
    val webOn = settings.webBlockingEnabled
    val categories = settings.webCategories

    ScreenScaffold(
        modifier = modifier,
        title = "Web",
        subtitle = "Quiet the mobile web, in every browser on the phone.",
    ) {
        FilterPanel(
            enabled = webOn,
            onEnabledChange = { enabled -> onUpdate { it.copy(webBlockingEnabled = enabled) } },
        )

        Spacer(Modifier.height(Space.cardGap))

        PaperPanel {
            Text(
                text = "What to block",
                style = MaterialTheme.typography.titleLarge,
                color = ReclaimColors.Ink,
            )
            Spacer(Modifier.height(Space.xs))
            Text(
                text = "Pick what to keep out of every browser.",
                style = MaterialTheme.typography.bodyMedium,
                color = ReclaimColors.Muted,
            )
            Spacer(Modifier.height(Space.md))
            InkDivider()
            DomainCategory.entries.forEachIndexed { index, category ->
                CategoryRow(
                    category = category,
                    checked = category in categories,
                    onCheckedChange = { on ->
                        onUpdate {
                            it.copy(webCategories = it.webCategories.toggle(category, on))
                        }
                    },
                )
                if (index != DomainCategory.entries.lastIndex) InkDivider()
            }
        }

        Spacer(Modifier.height(Space.cardGap))

        PaperPanel {
            Row(verticalAlignment = Alignment.Top) {
                IconBubble(icon = ReclaimIcons.Info)
                Spacer(Modifier.width(Space.md))
                Column {
                    Text(
                        text = "How it works",
                        style = MaterialTheme.typography.titleMedium,
                        color = ReclaimColors.Ink,
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = "Reclaim filters these sites through a local VPN, so the list works in every browser. " +
                            "The lookup happens on the phone and no site name leaves it.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = ReclaimColors.Muted,
                    )
                }
            }
        }
    }
}

@Composable
private fun FilterPanel(
    enabled: Boolean,
    onEnabledChange: (Boolean) -> Unit,
) {
    PaperPanel {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconBubble(icon = ReclaimIcons.Shield, size = 44.dp, iconSize = 20.dp)
            Spacer(Modifier.width(Space.md))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Web filter",
                    style = MaterialTheme.typography.titleLarge,
                    color = ReclaimColors.Ink,
                )
                Text(
                    text = if (enabled) "On in every browser" else "The filter is off",
                    style = MaterialTheme.typography.bodyMedium,
                    color = ReclaimColors.Muted,
                )
            }
            PillToggle(
                checked = enabled,
                onCheckedChange = onEnabledChange,
                contentDescription = "Web filter",
            )
        }
    }
}

@Composable
private fun CategoryRow(
    category: DomainCategory,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = Space.sm),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = category.displayName,
                style = MaterialTheme.typography.titleMedium,
                color = ReclaimColors.Ink,
            )
            Text(
                text = categoryDetail(category),
                style = MaterialTheme.typography.bodyMedium,
                color = ReclaimColors.Muted,
            )
        }
        Spacer(Modifier.width(Space.sm))
        InkCheck(
            checked = checked,
            onClick = { onCheckedChange(!checked) },
            contentDescription = category.displayName,
        )
    }
}

private fun categoryDetail(category: DomainCategory): String =
    when (category) {
        DomainCategory.SOCIAL -> "Feeds, profiles, and short video on the web"
        DomainCategory.ADULT -> "Adult sites and their subdomains"
        DomainCategory.GAMBLING -> "Betting, casinos, and lotteries"
    }

private fun Set<DomainCategory>.toggle(
    category: DomainCategory,
    enabled: Boolean,
): Set<DomainCategory> = if (enabled) this + category else this - category

@Preview(showBackground = true, backgroundColor = 0xFFECECF0)
@Composable
private fun WebPreview() {
    ReclaimTheme {
        WebBlockerScreen(settings = AppSettings(), onUpdate = {})
    }
}
