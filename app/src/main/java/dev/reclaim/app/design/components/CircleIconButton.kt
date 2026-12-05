package dev.reclaim.app.design.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import dev.reclaim.app.design.ReclaimColors
import dev.reclaim.app.design.icons.ReclaimIcon

/**
 * A drawn paper circle with an ink edge. 48 dp, so it stays a valid target.
 * A screen on its own wash can fill it with ink and drop the edge.
 */
@Composable
fun CircleIconButton(
    @DrawableRes icon: Int,
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    containerColor: Color = ReclaimColors.Paper,
    contentColor: Color = ReclaimColors.Ink,
    outlineColor: Color? = ReclaimColors.Ink,
) {
    Box(
        modifier = modifier
            .size(48.dp)
            .clip(CircleShape)
            .background(containerColor)
            .then(
                if (outlineColor != null) {
                    Modifier.border(1.2.dp, outlineColor, CircleShape)
                } else {
                    Modifier
                },
            ).clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        ReclaimIcon(
            icon = icon,
            contentDescription = contentDescription,
            modifier = Modifier.size(18.dp),
            tint = contentColor,
        )
    }
}
