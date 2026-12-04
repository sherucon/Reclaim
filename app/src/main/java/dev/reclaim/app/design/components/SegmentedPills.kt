package dev.reclaim.app.design.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import dev.reclaim.app.design.ReclaimColors

/**
 * Options in the shared paper track. The indicator is ink, the selected label is
 * paper, and the rest sit back in ink.
 */
@Composable
fun <T> SegmentedPills(
    options: List<T>,
    selected: T,
    onSelect: (T) -> Unit,
    label: (T) -> String,
    modifier: Modifier = Modifier,
) {
    val selectedIndex = options.indexOf(selected).coerceAtLeast(0)

    SegmentedTrack(
        count = options.size,
        selectedIndex = selectedIndex,
        onSelect = { index -> onSelect(options[index]) },
        itemHeight = 48.dp,
        modifier = modifier.fillMaxWidth(),
        trackColor = ReclaimColors.Paper,
        itemContent = { index, isSelected ->
            val contentColor by animateColorAsState(
                targetValue = if (isSelected) ReclaimColors.Paper else ReclaimColors.Ink,
                animationSpec = tween(durationMillis = 160),
                label = "segmentText",
            )
            Text(
                text = label(options[index]),
                style = MaterialTheme.typography.labelMedium,
                color = contentColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        },
    )
}
