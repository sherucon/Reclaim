package dev.reclaim.app.ui.home

import androidx.annotation.DrawableRes
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.reclaim.app.R
import dev.reclaim.app.design.OnboardingType
import dev.reclaim.app.design.ReclaimColors
import dev.reclaim.app.design.ReclaimTheme
import dev.reclaim.app.design.Space
import dev.reclaim.app.design.components.CircleIconButton
import dev.reclaim.app.design.components.IconBubble
import dev.reclaim.app.design.components.MiniBarChart
import dev.reclaim.app.design.components.PaperPanel
import dev.reclaim.app.design.components.PillButton
import dev.reclaim.app.design.components.PillToggle
import dev.reclaim.app.design.components.ScreenScaffold
import dev.reclaim.app.design.icons.ReclaimIcon
import dev.reclaim.app.design.icons.ReclaimIcons
import dev.reclaim.app.domain.model.AppSettings
import dev.reclaim.app.domain.model.DayCounts
import dev.reclaim.app.domain.model.DowntimeSchedule
import dev.reclaim.app.domain.model.Platform
import dev.reclaim.app.domain.model.PlatformRegistry
import dev.reclaim.app.ui.common.rememberGreeting
import kotlinx.coroutines.launch

private fun protectionSummary(active: Int): String =
    when (active) {
        0 -> "No protections are on yet."
        1 -> "One of three protections is on."
        2 -> "Two of three protections are on."
        else -> "All three protections are on."
    }

private fun heroCopy(active: Int): Pair<String, String> =
    when (active) {
        0 -> "A quieter day starts here" to "Turn one on and the day gets lighter."
        1 -> "Good start" to "Two more switches and the whole day is covered."
        2 -> "Almost there" to "One more switch and the whole day is covered."
        else -> "All covered" to "Every protection is on. The whole day is covered."
    }

private fun appsDetail(
    settings: AppSettings,
    blockedApps: Int,
): String {
    val count = when (blockedApps) {
        0 -> return "No apps chosen yet"
        1 -> "One app"
        else -> "$blockedApps apps"
    }
    return when {
        !settings.appBlockingEnabled -> "$count chosen"
        settings.downtime.enabled -> "$count and quiet evenings"
        else -> "$count blocked"
    }
}

private fun reelsDetail(settings: AppSettings): String {
    val platforms = settings.contentPlatformSet.sortedBy { it.ordinal }.map { it.displayName }
    return if (platforms.isEmpty()) "No platforms chosen yet" else platforms.joinToString(", ")
}

private fun webDetail(settings: AppSettings): String {
    val categories = settings.webCategories.sortedBy { it.ordinal }
    return when (categories.size) {
        0 -> "No categories chosen yet"
        1 -> "${categories.first().displayName} sites filtered in every browser"
        else -> "${categories.size} categories filtered in every browser"
    }
}

private fun countLabel(
    count: Int,
    singular: String,
    plural: String,
): String = if (count == 1) "1 $singular" else "$count $plural"

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HomeScreen(
    settings: AppSettings,
    weekCounts: List<DayCounts>,
    onOpenSettings: () -> Unit,
    onUpdate: ((AppSettings) -> AppSettings) -> Unit,
    onFeatureToggled: (String, Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    val active = listOf(
        settings.appBlockingEnabled,
        settings.contentBlockingEnabled,
        settings.webBlockingEnabled,
    ).count { it }

    val blockedApps = PlatformRegistry.all.count { platform ->
        platform.packages.any { it in settings.blockedPackages }
    }

    // shortcut: web blocks join this total when the VPN records them in Phase 6.
    val weekAppBlocks = weekCounts.sumOf { it.appBlocks }
    val weekReelsBreaks = weekCounts.sumOf { it.reelsBreaks }
    val chartValues = weekCounts.map { it.appBlocks + it.reelsBreaks }
    val (heroTitle, heroBody) = heroCopy(active)
    val adjustRequester = remember { BringIntoViewRequester() }
    val scope = rememberCoroutineScope()

    ScreenScaffold(
        modifier = modifier,
        title = rememberGreeting(),
        subtitle = protectionSummary(active),
        titleStyle = OnboardingType.Title,
        subtitleStyle = OnboardingType.Body,
        titleColor = ReclaimColors.Paper,
        subtitleColor = ReclaimColors.Paper,
        backdrop = {
            Image(
                painter = painterResource(R.drawable.home_pink),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
            )
        },
        headerActions = {
            CircleIconButton(
                icon = ReclaimIcons.Settings,
                contentDescription = "Settings",
                onClick = onOpenSettings,
                containerColor = ReclaimColors.Ink,
                contentColor = ReclaimColors.Paper,
                outlineColor = null,
            )
        },
    ) {
        HeroPanel(
            title = heroTitle,
            body = heroBody,
            active = active,
            onAdjust = { scope.launch { adjustRequester.bringIntoView() } },
        )

        Spacer(Modifier.height(Space.cardGap))

        WeekPanel(
            interventions = weekAppBlocks + weekReelsBreaks,
            appBlocks = weekAppBlocks,
            reelsBreaks = weekReelsBreaks,
            values = chartValues,
        )

        Spacer(Modifier.height(Space.cardGap))

        FeatureCard(
            modifier = Modifier.bringIntoViewRequester(adjustRequester),
            icon = ReclaimIcons.Apps,
            title = "Apps",
            detail = appsDetail(settings, blockedApps),
            checked = settings.appBlockingEnabled,
            onCheckedChange = { enabled ->
                onFeatureToggled("app_blocking", enabled)
                onUpdate { it.copy(appBlockingEnabled = enabled) }
            },
        )

        Spacer(Modifier.height(Space.cardGap))

        FeatureCard(
            icon = ReclaimIcons.Reels,
            title = "Reels",
            detail = reelsDetail(settings),
            checked = settings.contentBlockingEnabled,
            onCheckedChange = { enabled ->
                onFeatureToggled("reels_blocking", enabled)
                onUpdate { it.copy(contentBlockingEnabled = enabled) }
            },
        )

        Spacer(Modifier.height(Space.cardGap))

        FeatureCard(
            icon = ReclaimIcons.Web,
            title = "Web",
            detail = webDetail(settings),
            checked = settings.webBlockingEnabled,
            onCheckedChange = { enabled ->
                onFeatureToggled("web_blocking", enabled)
                onUpdate { it.copy(webBlockingEnabled = enabled) }
            },
        )
    }
}

@Composable
private fun HeroPanel(
    title: String,
    body: String,
    active: Int,
    onAdjust: () -> Unit,
) {
    PaperPanel {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    color = ReclaimColors.Ink,
                )
                Spacer(Modifier.height(Space.xs))
                Text(
                    text = body,
                    style = MaterialTheme.typography.bodyMedium,
                    color = ReclaimColors.Ink,
                )
                Spacer(Modifier.height(Space.lg))
                PillButton(
                    text = "Adjust",
                    onClick = onAdjust,
                    modifier = Modifier.width(148.dp),
                )
            }
            Spacer(Modifier.width(Space.md))
            ProtectionRing(active = active)
        }
    }
}

@Composable
private fun ProtectionRing(
    active: Int,
    modifier: Modifier = Modifier,
) {
    val progress by animateFloatAsState(
        targetValue = active / 3f,
        animationSpec = tween(durationMillis = 600),
        label = "protectionRing",
    )

    Box(
        modifier = modifier.size(124.dp),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val stroke = 14.dp.toPx()
            val inset = stroke / 2
            val arcSize = Size(size.width - stroke, size.height - stroke)
            val topLeft = Offset(inset, inset)

            drawArc(
                color = ReclaimColors.BloomSoft,
                startAngle = -90f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = stroke, cap = StrokeCap.Round),
            )

            if (progress > 0f) {
                rotate(-90f, center) {
                    drawArc(
                        brush = Brush.sweepGradient(
                            0f to ReclaimColors.Bloom,
                            0.72f to ReclaimColors.BloomLight,
                            1f to ReclaimColors.Bloom,
                        ),
                        startAngle = 0f,
                        sweepAngle = 360f * progress,
                        useCenter = false,
                        topLeft = topLeft,
                        size = arcSize,
                        style = Stroke(width = stroke, cap = StrokeCap.Round),
                    )
                }
            }
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "$active of 3",
                style = MaterialTheme.typography.headlineSmall,
                color = ReclaimColors.Ink,
            )
            Text(
                text = "on",
                style = MaterialTheme.typography.labelMedium,
                color = ReclaimColors.Muted,
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun WeekPanel(
    interventions: Int,
    appBlocks: Int,
    reelsBreaks: Int,
    values: List<Int>,
) {
    PaperPanel {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "This week",
                    style = MaterialTheme.typography.bodyMedium,
                    color = ReclaimColors.Muted,
                )
                Spacer(Modifier.height(2.dp))
                Row(verticalAlignment = Alignment.Bottom) {
                    Text(
                        text = interventions.toString(),
                        style = MaterialTheme.typography.displayLarge,
                        color = ReclaimColors.Ink,
                    )
                    Spacer(Modifier.width(Space.sm))
                    Text(
                        text = "interventions",
                        style = MaterialTheme.typography.bodyMedium,
                        color = ReclaimColors.Muted,
                        modifier = Modifier.padding(bottom = 3.dp),
                    )
                }
            }
            Spacer(Modifier.width(Space.md))
            MiniBarChart(
                values = values,
                highlightIndex = if (values.isEmpty()) null else values.lastIndex,
                height = 62.dp,
                barWidth = 8.dp,
                barColor = ReclaimColors.BloomLight,
                highlightColor = ReclaimColors.Bloom,
                contentDescription = "Interventions for the last seven days",
            )
        }
        Spacer(Modifier.height(10.dp))
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            StatPill(
                icon = ReclaimIcons.Apps,
                text = countLabel(appBlocks, "app block", "app blocks"),
            )
            StatPill(
                icon = ReclaimIcons.Reels,
                text = countLabel(reelsBreaks, "reel break", "reels breaks"),
            )
        }
    }
}

@Composable
private fun StatPill(
    @DrawableRes icon: Int,
    text: String,
) {
    Row(
        modifier = Modifier
            .clip(CircleShape)
            .background(ReclaimColors.BloomSoft)
            .padding(horizontal = 10.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        ReclaimIcon(
            icon = icon,
            contentDescription = null,
            size = 13.dp,
            tint = ReclaimColors.Bloom,
        )
        Spacer(Modifier.width(5.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium,
            color = ReclaimColors.Ink,
            maxLines = 1,
        )
    }
}

@Composable
private fun FeatureCard(
    @DrawableRes icon: Int,
    title: String,
    detail: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    PaperPanel(
        modifier = modifier,
        contentPadding = PaddingValues(horizontal = 18.dp, vertical = 16.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconBubble(
                icon = icon,
                size = 52.dp,
                iconSize = 21.dp,
                containerColor = ReclaimColors.BloomSoft,
                outlineColor = null,
            )
            Spacer(Modifier.width(Space.lg))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    color = ReclaimColors.Ink,
                )
                Text(
                    text = detail,
                    style = MaterialTheme.typography.bodyMedium,
                    color = ReclaimColors.Muted,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            Spacer(Modifier.width(Space.md))
            PillToggle(
                checked = checked,
                onCheckedChange = onCheckedChange,
                contentDescription = title,
                accentColor = ReclaimColors.Bloom,
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFECECF0)
@Composable
private fun HomePreview() {
    ReclaimTheme {
        HomeScreen(
            settings = AppSettings(
                appBlockingEnabled = true,
                blockedPackages = listOf(
                    Platform.INSTAGRAM,
                    Platform.YOUTUBE,
                    Platform.TIKTOK,
                    Platform.REDDIT,
                ).flatMap { it.packages }.toSet(),
                downtime = DowntimeSchedule(enabled = true),
                contentBlockingEnabled = true,
                contentPlatforms = setOf(
                    Platform.INSTAGRAM.key,
                    Platform.YOUTUBE.key,
                    Platform.TIKTOK.key,
                ),
            ),
            weekCounts = previewWeekCounts(),
            onOpenSettings = {},
            onUpdate = {},
            onFeatureToggled = { _, _ -> },
        )
    }
}

private fun previewWeekCounts(): List<DayCounts> =
    listOf(
        DayCounts(appBlocks = 1, reelsBreaks = 2),
        DayCounts(appBlocks = 2, reelsBreaks = 3),
        DayCounts(appBlocks = 2, reelsBreaks = 4),
        DayCounts(appBlocks = 1, reelsBreaks = 3),
        DayCounts(appBlocks = 3, reelsBreaks = 4),
        DayCounts(appBlocks = 2, reelsBreaks = 1),
        DayCounts(appBlocks = 1, reelsBreaks = 2),
    )
