package dev.reclaim.app.design.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import dev.reclaim.app.design.ReclaimColors
import dev.reclaim.app.design.ReclaimShapes
import dev.reclaim.app.design.Space

/**
 * A flat paper surface with a drawn ink edge. No shadow, no elevation, no
 * tonal step: the stroke is what separates it from the desk.
 */
@Composable
fun PaperPanel(
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(Space.panelPadding),
    outlined: Boolean = true,
    content: @Composable ColumnScope.() -> Unit,
) {
    Column(
        modifier = modifier
            .clip(ReclaimShapes.Card)
            .background(ReclaimColors.Paper)
            .then(
                if (outlined) {
                    Modifier.border(1.5.dp, ReclaimColors.Ink, ReclaimShapes.Card)
                } else {
                    Modifier
                },
            ).padding(contentPadding),
        content = content,
    )
}
