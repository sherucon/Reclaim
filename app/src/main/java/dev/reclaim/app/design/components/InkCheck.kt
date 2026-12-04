package dev.reclaim.app.design.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.toggleable
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.reclaim.app.design.ReclaimColors
import dev.reclaim.app.design.ReclaimShapes
import dev.reclaim.app.design.icons.ReclaimIcon
import dev.reclaim.app.design.icons.ReclaimIcons

/**
 * The selection box in the paper world: a square with softly cut corners and a
 * drawn edge. Checked fills with ink and draws a paper tick.
 */
@Composable
fun InkCheck(
    checked: Boolean,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    size: Dp = 26.dp,
    contentDescription: String? = null,
) {
    val fill by animateColorAsState(
        targetValue = if (checked) ReclaimColors.Ink else ReclaimColors.Paper,
        animationSpec = tween(durationMillis = 140),
        label = "checkFill",
    )
    val tick by animateFloatAsState(
        targetValue = if (checked) 1f else 0f,
        animationSpec = tween(durationMillis = 140),
        label = "checkTick",
    )

    val interaction = if (onClick != null) {
        Modifier.toggleable(value = checked, role = Role.Checkbox, onValueChange = { onClick() })
    } else {
        Modifier
    }

    Box(
        modifier = modifier
            .size(48.dp)
            .then(interaction)
            .semantics { if (contentDescription != null) this.contentDescription = contentDescription },
        contentAlignment = Alignment.Center,
    ) {
        Box(
            modifier = Modifier
                .size(size)
                .clip(ReclaimShapes.Checkbox)
                .background(fill)
                .border(1.2.dp, ReclaimColors.Ink, ReclaimShapes.Checkbox),
            contentAlignment = Alignment.Center,
        ) {
            if (tick > 0f) {
                ReclaimIcon(
                    icon = ReclaimIcons.Check,
                    contentDescription = null,
                    modifier = Modifier.size(size * 0.56f),
                    tint = ReclaimColors.Paper.copy(alpha = tick),
                )
            }
        }
    }
}
