package dev.reclaim.app.design.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.reclaim.app.design.ReclaimColors
import dev.reclaim.app.design.icons.ReclaimIcon

data class DockItem(
    val icon: Int,
    val label: String,
)

private val DockWidth = 276.dp

/**
 * The tab bar is the same paper track as the rest of the app: one ink indicator
 * slides between tabs, and dragging across it moves the pages.
 */
@Composable
fun FloatingDock(
    items: List<DockItem>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
    onScrub: ((Int) -> Unit)? = null,
    position: (() -> Float)? = null,
) {
    SegmentedTrack(
        count = items.size,
        selectedIndex = selectedIndex,
        onSelect = onSelect,
        itemHeight = 48.dp,
        modifier = modifier.width(DockWidth),
        trackColor = ReclaimColors.Paper,
        onScrub = onScrub,
        position = position?.invoke(),
        itemContent = { index, selected ->
            val tint by animateColorAsState(
                targetValue = if (selected) ReclaimColors.Paper else ReclaimColors.Ink.copy(alpha = 0.55f),
                animationSpec = tween(durationMillis = 160),
                label = "dockIcon",
            )
            ReclaimIcon(
                icon = items[index].icon,
                contentDescription = items[index].label,
                modifier = Modifier.size(19.dp),
                tint = tint,
            )
        },
    )
}
