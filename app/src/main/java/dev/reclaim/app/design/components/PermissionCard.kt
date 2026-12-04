package dev.reclaim.app.design.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.reclaim.app.design.ReclaimColors
import dev.reclaim.app.design.Space

/**
 * A sensitive permission, its plain-language reason, its true system state, and
 * one action.
 */
@Composable
fun PermissionCard(
    title: String,
    description: String,
    @DrawableRes icon: Int,
    granted: Boolean,
    actionLabel: String,
    onAction: () -> Unit,
    modifier: Modifier = Modifier,
) {
    PaperPanel(modifier = modifier) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconBubble(icon = icon)
            Spacer(Modifier.width(Space.md))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = ReclaimColors.Ink,
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = ReclaimColors.Muted,
                )
            }
            Spacer(Modifier.width(Space.sm))
            StatusPill(active = granted)
        }
        Spacer(Modifier.height(Space.lg))
        PillButton(
            text = actionLabel,
            onClick = onAction,
            modifier = Modifier.fillMaxWidth(),
            style = PillStyle.Secondary,
        )
    }
}

@Composable
fun StatusPill(
    active: Boolean,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .border(1.2.dp, ReclaimColors.Ink, CircleShape)
            .padding(horizontal = 10.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(6.dp)
                .background(
                    if (active) ReclaimColors.Ink else ReclaimColors.Placeholder,
                    CircleShape,
                ),
        )
        Text(
            text = if (active) "On" else "Off",
            style = MaterialTheme.typography.labelSmall,
            color = ReclaimColors.Ink,
        )
    }
}
