package dev.reclaim.app.design

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

object ReclaimShapes {
    val Card = RoundedCornerShape(33.dp)
    val Checkbox = RoundedCornerShape(6.67.dp)
    val Capsule = CircleShape
}

val ReclaimMaterialShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(20.dp),
    large = ReclaimShapes.Card,
    extraLarge = ReclaimShapes.Card,
)
