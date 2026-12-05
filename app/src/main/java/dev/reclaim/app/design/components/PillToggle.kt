package dev.reclaim.app.design.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import dev.reclaim.app.design.ReclaimColors

/**
 * Paper capsule with a drawn ink edge. On is an ink field with a paper thumb,
 * off is paper with an ink thumb: two materials, no tint and no shadow. A screen
 * may pass an accent instead, which fills the track and drops the edge. The
 * 48dp target is larger than the 32dp track, so the row stays comfortable.
 */
@Composable
fun PillToggle(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    contentDescription: String? = null,
    accentColor: Color? = null,
) {
    val trackColor by animateColorAsState(
        targetValue = when {
            checked && accentColor != null -> accentColor
            checked -> ReclaimColors.Ink
            accentColor != null -> ReclaimColors.ToggleOff
            else -> ReclaimColors.Paper
        },
        animationSpec = tween(durationMillis = 160),
        label = "toggleTrack",
    )
    val thumbColor by animateColorAsState(
        targetValue = if (checked || accentColor != null) ReclaimColors.Paper else ReclaimColors.Ink,
        animationSpec = tween(durationMillis = 160),
        label = "toggleThumb",
    )
    val thumbOffset by animateDpAsState(
        targetValue = if (checked) 23.dp else 3.dp,
        animationSpec = tween(durationMillis = 160),
        label = "toggleOffset",
    )

    Box(
        modifier = modifier
            .size(width = 52.dp, height = 48.dp)
            .semantics { if (contentDescription != null) this.contentDescription = contentDescription }
            .toggleable(
                value = checked,
                enabled = enabled,
                role = Role.Switch,
                onValueChange = onCheckedChange,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Box(
            modifier = Modifier
                .size(width = 52.dp, height = 32.dp)
                .clip(CircleShape)
                .background(trackColor)
                .then(
                    // An accent fills the on state, so only the off track needs an
                    // ink edge to stay a visible control on paper.
                    if (accentColor == null || !checked) {
                        Modifier.border(1.2.dp, ReclaimColors.Ink, CircleShape)
                    } else {
                        Modifier
                    },
                ),
            contentAlignment = Alignment.CenterStart,
        ) {
            Box(
                modifier = Modifier
                    .offset { IntOffset(thumbOffset.roundToPx(), 0) }
                    .size(24.dp)
                    .clip(CircleShape)
                    .background(thumbColor),
            )
        }
    }
}
