package dev.reclaim.app.design

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val ReclaimColorScheme =
    lightColorScheme(
        primary = ReclaimColors.Ink,
        onPrimary = ReclaimColors.Paper,
        secondary = ReclaimColors.Ink,
        onSecondary = ReclaimColors.Paper,
        background = ReclaimColors.Desk,
        onBackground = ReclaimColors.Ink,
        surface = ReclaimColors.Paper,
        onSurface = ReclaimColors.Ink,
        surfaceVariant = ReclaimColors.Paper,
        onSurfaceVariant = ReclaimColors.Muted,
        outline = ReclaimColors.Ink,
        error = ReclaimColors.Ink,
        onError = ReclaimColors.Paper,
    )

/**
 * v1 is light only, and the daily app is flat: paper on a cool desk, separated
 * by drawn ink edges rather than elevation.
 */
@Composable
fun ReclaimTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ReclaimColorScheme,
        typography = ReclaimTypography,
        shapes = ReclaimMaterialShapes,
        content = content,
    )
}
