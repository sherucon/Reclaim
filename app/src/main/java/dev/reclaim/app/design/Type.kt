package dev.reclaim.app.design

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import dev.reclaim.app.R

val InterFamily = FontFamily(
    Font(R.font.inter_regular, FontWeight.W400),
    Font(R.font.inter_medium, FontWeight.W500),
    Font(R.font.inter_semibold, FontWeight.W600),
)

private fun inter(
    weight: FontWeight,
    size: Int,
    lineHeight: Int,
) = TextStyle(
    fontFamily = InterFamily,
    fontWeight = weight,
    fontSize = size.sp,
    lineHeight = lineHeight.sp,
)

val ReclaimTypography = Typography(
    displayLarge = inter(FontWeight.W500, 32, 39),
    displayMedium = inter(FontWeight.W500, 28, 34),
    displaySmall = inter(FontWeight.W500, 24, 30),
    headlineLarge = inter(FontWeight.W600, 28, 34),
    headlineMedium = inter(FontWeight.W600, 24, 30),
    headlineSmall = inter(FontWeight.W600, 20, 26),
    titleLarge = inter(FontWeight.W600, 19, 25),
    titleMedium = inter(FontWeight.W600, 16, 22),
    titleSmall = inter(FontWeight.W600, 14, 20),
    bodyLarge = inter(FontWeight.W400, 16, 23),
    bodyMedium = inter(FontWeight.W400, 15, 22),
    bodySmall = inter(FontWeight.W400, 13, 19),
    labelLarge = inter(FontWeight.W600, 15, 20),
    labelMedium = inter(FontWeight.W500, 13, 18),
    labelSmall = inter(FontWeight.W500, 12, 16),
)
