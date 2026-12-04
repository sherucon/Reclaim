package dev.reclaim.app.design.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.reclaim.app.design.ReclaimColors
import dev.reclaim.app.design.Space

/**
 * The daily frame: a cool desk, one scroll column, a title that carries its own
 * weight, and room for the dock. No eyebrow, no wash, no shadow.
 */
@Composable
fun ScreenScaffold(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    headerActions: @Composable RowScope.() -> Unit = {},
    content: @Composable ColumnScope.() -> Unit,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ReclaimColors.Desk)
            .windowInsetsPadding(WindowInsets.systemBars)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = Space.screenHorizontal)
            .padding(bottom = DockReservedHeight),
    ) {
        Spacer(Modifier.height(Space.xxl))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = title,
                style = MaterialTheme.typography.displayLarge,
                color = ReclaimColors.Ink,
                modifier = Modifier.weight(1f),
            )
            headerActions()
        }

        if (subtitle != null) {
            Spacer(Modifier.height(Space.sm))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = ReclaimColors.Muted,
            )
        }

        Spacer(Modifier.height(Space.section))
        content()
    }
}

/** Space the dock occupies, so the last panel can scroll clear of it. */
private val DockReservedHeight = 112.dp
