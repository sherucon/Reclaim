package dev.reclaim.app.design.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import dev.reclaim.app.design.ReclaimColors

private val TrackGap = 4.dp
private val TrackPadding = 4.dp

/**
 * Paper capsule with a drawn ink edge and one ink indicator that slides between
 * equal cells. Used by the dock and by any option picker.
 */
@Composable
fun SegmentedTrack(
    count: Int,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    itemHeight: Dp,
    modifier: Modifier = Modifier,
    trackColor: Color = ReclaimColors.Paper,
    onScrub: ((Int) -> Unit)? = null,
    position: Float? = null,
    itemContent: @Composable (index: Int, selected: Boolean) -> Unit,
) {
    val density = LocalDensity.current
    val interaction = remember { MutableInteractionSource() }

    BoxWithConstraints(
        modifier = modifier
            .clip(CircleShape)
            .background(trackColor)
            .border(1.5.dp, ReclaimColors.Ink, CircleShape)
            .padding(TrackPadding),
    ) {
        val cellWidth = (maxWidth - TrackGap * (count - 1)) / count
        val stepPx = with(density) { (cellWidth + TrackGap).toPx() }

        val animatedOffset by animateDpAsState(
            targetValue = (cellWidth + TrackGap) * selectedIndex,
            animationSpec = tween(durationMillis = 220, easing = FastOutSlowInEasing),
            label = "trackIndicator",
        )
        val indicatorOffset = if (position != null) {
            (cellWidth + TrackGap) * position.coerceIn(0f, (count - 1).toFloat())
        } else {
            animatedOffset
        }

        Box(
            modifier = Modifier
                .offset { IntOffset(indicatorOffset.roundToPx(), 0) }
                .width(cellWidth)
                .height(itemHeight)
                .clip(CircleShape)
                .background(ReclaimColors.Ink),
        )

        Row(
            modifier = Modifier.pointerInput(count, stepPx, onScrub) {
                fun indexAt(x: Float): Int = (x / stepPx).toInt().coerceIn(0, count - 1)
                val scrub: (Int) -> Unit = onScrub ?: onSelect

                detectHorizontalDragGestures(
                    onDragStart = { offset -> scrub(indexAt(offset.x)) },
                    onHorizontalDrag = { change, _ -> scrub(indexAt(change.position.x)) },
                )
            },
            horizontalArrangement = Arrangement.spacedBy(TrackGap),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            repeat(count) { index ->
                val selected = index == selectedIndex
                Box(
                    modifier = Modifier
                        .width(cellWidth)
                        .height(itemHeight)
                        .clip(CircleShape)
                        .selectable(
                            selected = selected,
                            interactionSource = interaction,
                            indication = null,
                            role = Role.Tab,
                            onClick = { onSelect(index) },
                        ),
                    contentAlignment = Alignment.Center,
                ) {
                    itemContent(index, selected)
                }
            }
        }
    }
}
