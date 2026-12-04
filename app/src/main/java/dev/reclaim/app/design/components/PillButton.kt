package dev.reclaim.app.design.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.reclaim.app.design.ReclaimColors

enum class PillStyle { Primary, Secondary }

/**
 * The only action shape: a full capsule. Primary fills with ink, secondary is
 * paper with a drawn edge.
 */
@Composable
fun PillButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    style: PillStyle = PillStyle.Primary,
    enabled: Boolean = true,
) {
    val filled = style == PillStyle.Primary

    Surface(
        onClick = onClick,
        modifier = modifier.height(56.dp),
        enabled = enabled,
        shape = CircleShape,
        color = if (filled) ReclaimColors.Ink else ReclaimColors.Paper,
        contentColor = if (filled) ReclaimColors.Paper else ReclaimColors.Ink,
        border = if (filled) null else BorderStroke(1.2.dp, ReclaimColors.Ink),
    ) {
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .padding(horizontal = 24.dp),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge,
            )
        }
    }
}
