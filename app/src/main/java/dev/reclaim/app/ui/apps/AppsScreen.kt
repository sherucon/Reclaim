package dev.reclaim.app.ui.apps

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import dev.reclaim.app.core.permissions.PermissionChecker
import dev.reclaim.app.design.ReclaimColors
import dev.reclaim.app.design.ReclaimTheme
import dev.reclaim.app.design.Space
import dev.reclaim.app.design.components.InkCheck
import dev.reclaim.app.design.components.InkDivider
import dev.reclaim.app.design.components.PaperDialog
import dev.reclaim.app.design.components.PaperPanel
import dev.reclaim.app.design.components.PermissionCard
import dev.reclaim.app.design.components.PillButton
import dev.reclaim.app.design.components.PillStyle
import dev.reclaim.app.design.components.PillToggle
import dev.reclaim.app.design.components.PlatformGlyph
import dev.reclaim.app.design.components.ScreenScaffold
import dev.reclaim.app.design.icons.ReclaimIcons
import dev.reclaim.app.domain.model.AppSettings
import dev.reclaim.app.domain.model.DowntimeSchedule
import dev.reclaim.app.domain.model.Platform
import java.time.DayOfWeek
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@Composable
fun AppsScreen(
    settings: AppSettings,
    onUpdate: ((AppSettings) -> AppSettings) -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val permissions = remember { PermissionChecker(context) }
    var notificationsGranted by remember { mutableStateOf(permissions.isNotificationListenerEnabled()) }
    var accessibilityGranted by remember { mutableStateOf(permissions.isAppBlockerEnabled()) }
    var showPauseDialog by remember { mutableStateOf(false) }

    LifecycleEventEffect(Lifecycle.Event.ON_RESUME) {
        notificationsGranted = permissions.isNotificationListenerEnabled()
        accessibilityGranted = permissions.isAppBlockerEnabled()
    }

    LaunchedEffect(notificationsGranted) {
        if (settings.notificationsSuppressed != notificationsGranted) {
            onUpdate { it.copy(notificationsSuppressed = notificationsGranted) }
        }
    }

    val isPaused = settings.isPaused(Instant.now())
    val blockedKeys = Platform.entries
        .filter { platform -> platform.packages.any { it in settings.blockedPackages } }
        .map { it.key }
        .toSet()

    ScreenScaffold(
        modifier = modifier,
        title = "Apps",
        subtitle = "Choose what stays out of reach, and when.",
    ) {
        if (settings.appBlockingEnabled && !accessibilityGranted) {
            PaperPanel {
                Text(
                    text = "Blocking is paused",
                    style = MaterialTheme.typography.titleLarge,
                    color = ReclaimColors.Ink,
                )
                Spacer(Modifier.height(Space.xs))
                Text(
                    text = "Accessibility is off, so Reclaim cannot see which app is open.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = ReclaimColors.Muted,
                )
                Spacer(Modifier.height(Space.lg))
                PillButton(
                    text = "Turn accessibility on",
                    onClick = { context.startActivity(permissions.accessibilitySettingsIntent()) },
                    modifier = Modifier.fillMaxWidth(),
                    style = PillStyle.Secondary,
                )
            }
            Spacer(Modifier.height(Space.cardGap))
        }

        PaperPanel {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Downtime",
                        style = MaterialTheme.typography.titleLarge,
                        color = ReclaimColors.Ink,
                    )
                    Text(
                        text = downtimeWindow(settings.downtime),
                        style = MaterialTheme.typography.bodyMedium,
                        color = ReclaimColors.Muted,
                    )
                }
                PillToggle(
                    checked = settings.downtime.enabled,
                    onCheckedChange = { enabled ->
                        onUpdate { it.copy(downtime = it.downtime.copy(enabled = enabled)) }
                    },
                    contentDescription = "Downtime",
                )
            }
            Spacer(Modifier.height(Space.lg))
            DayRow(
                days = settings.downtime.days,
                onDayToggle = { day ->
                    onUpdate { current ->
                        val days = current.downtime.days
                        current.copy(
                            downtime = current.downtime.copy(
                                days = if (day in days) days - day else days + day,
                            ),
                        )
                    }
                },
            )
        }

        Spacer(Modifier.height(Space.cardGap))

        PaperPanel {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "Blocked apps",
                    style = MaterialTheme.typography.titleLarge,
                    color = ReclaimColors.Ink,
                    modifier = Modifier.weight(1f),
                )
                Text(
                    text = "${blockedKeys.size} of ${Platform.entries.size}",
                    style = MaterialTheme.typography.labelMedium,
                    color = ReclaimColors.Muted,
                )
            }
            Spacer(Modifier.height(Space.sm))
            InkDivider()

            Platform.entries.forEach { platform ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = Space.sm),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    PlatformGlyph(platform = platform, size = 34.dp)
                    Spacer(Modifier.width(Space.md))
                    Text(
                        text = platform.displayName,
                        style = MaterialTheme.typography.bodyLarge,
                        color = ReclaimColors.Ink,
                        modifier = Modifier.weight(1f),
                    )
                    InkCheck(
                        checked = platform.key in blockedKeys,
                        onClick = {
                            onUpdate { current ->
                                val blocked = current.blockedPackages
                                val packages = platform.packages.toSet()
                                current.copy(
                                    blockedPackages = if (packages.all { it in blocked }) {
                                        blocked - packages
                                    } else {
                                        blocked + packages
                                    },
                                )
                            }
                        },
                        contentDescription = platform.displayName,
                    )
                }
                if (platform != Platform.entries.last()) InkDivider()
            }
        }

        Spacer(Modifier.height(Space.cardGap))

        PermissionCard(
            title = "Quiet notifications",
            description = "Blocked apps stop buzzing while a rule is on.",
            icon = ReclaimIcons.Bell,
            granted = notificationsGranted,
            actionLabel = if (notificationsGranted) "Open settings" else "Allow access",
            onAction = { context.startActivity(permissions.notificationSettingsIntent()) },
        )

        Spacer(Modifier.height(Space.lg))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .clickable {
                    if (isPaused) {
                        onUpdate { it.copy(pauseUntil = null) }
                    } else {
                        showPauseDialog = true
                    }
                },
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = if (isPaused) {
                    val until = settings.pauseUntil?.atZone(ZoneId.systemDefault())?.toLocalTime()
                    "Paused until ${until?.format(DateTimeFormatter.ofPattern("HH:mm")) ?: "later"}. Tap to resume."
                } else {
                    "Pause everything for five minutes"
                },
                style = MaterialTheme.typography.labelLarge,
                color = ReclaimColors.Ink,
            )
        }
    }

    if (showPauseDialog) {
        PaperDialog(
            title = "Pause everything?",
            body = "Blocking stops for five minutes, then comes back on its own.",
            confirmLabel = "Pause for five minutes",
            onConfirm = {
                showPauseDialog = false
                onUpdate { it.copy(pauseUntil = Instant.now().plusSeconds(5 * 60)) }
            },
            dismissLabel = "Not now",
            onDismiss = { showPauseDialog = false },
        )
    }
}

private fun downtimeWindow(schedule: DowntimeSchedule): String {
    fun time(minutes: Int): String = "%02d:%02d".format(minutes / 60, minutes % 60)
    val days = when (schedule.days.size) {
        DayOfWeek.entries.size -> ", every day"
        0 -> ", no days chosen"
        else -> ", ${schedule.days.size} days a week"
    }
    return "${time(schedule.startMinutes)} to ${time(schedule.endMinutes)}$days"
}

private fun DayOfWeek.fullName(): String = name.lowercase().replaceFirstChar(Char::uppercase)

@Composable
private fun DayRow(
    days: Set<DayOfWeek>,
    onDayToggle: (DayOfWeek) -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        DayOfWeek.entries.forEach { day ->
            val selected = day in days
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .background(
                        if (selected) ReclaimColors.Ink else ReclaimColors.Paper,
                        CircleShape,
                    ).border(1.2.dp, ReclaimColors.Ink, CircleShape)
                    .toggleable(
                        value = selected,
                        role = Role.Checkbox,
                        onValueChange = { onDayToggle(day) },
                    ).semantics { contentDescription = day.fullName() },
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = day.name.take(1) + day.name
                        .drop(1)
                        .lowercase()
                        .take(1),
                    style = MaterialTheme.typography.labelSmall,
                    color = if (selected) ReclaimColors.Paper else ReclaimColors.Ink,
                )
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFECECF0)
@Composable
private fun AppsPreview() {
    ReclaimTheme {
        AppsScreen(settings = AppSettings(), onUpdate = {})
    }
}
