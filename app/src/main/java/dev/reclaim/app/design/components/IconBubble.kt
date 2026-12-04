package dev.reclaim.app.design.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.reclaim.app.design.ReclaimColors
import dev.reclaim.app.design.icons.ReclaimIcon

/**
 * A glyph on paper with a drawn ink edge. No tint, no colour coding.
 */
@Composable
fun IconBubble(
    @DrawableRes icon: Int,
    contentDescription: String? = null,
    modifier: Modifier = Modifier,
    size: Dp = 40.dp,
    iconSize: Dp = 18.dp,
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(ReclaimColors.Paper)
            .border(1.2.dp, ReclaimColors.Ink, CircleShape),
        contentAlignment = Alignment.Center,
    ) {
        ReclaimIcon(
            icon = icon,
            contentDescription = contentDescription,
            modifier = Modifier.size(iconSize),
            tint = ReclaimColors.Ink,
        )
    }
}
