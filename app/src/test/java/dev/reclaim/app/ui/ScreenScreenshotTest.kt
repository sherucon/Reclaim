package dev.reclaim.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import com.github.takahirom.roborazzi.RoborazziOptions
import com.github.takahirom.roborazzi.captureRoboImage
import dev.reclaim.app.design.ReclaimColors
import dev.reclaim.app.design.ReclaimTheme
import dev.reclaim.app.domain.model.AppSettings
import dev.reclaim.app.domain.model.BlockReason
import dev.reclaim.app.domain.model.DayCounts
import dev.reclaim.app.domain.model.DowntimeSchedule
import dev.reclaim.app.domain.model.Platform
import dev.reclaim.app.domain.model.Sensitivity
import dev.reclaim.app.ui.apps.AppsScreen
import dev.reclaim.app.ui.home.HomeScreen
import dev.reclaim.app.ui.overlay.BlockOverlayArgs
import dev.reclaim.app.ui.overlay.BlockOverlayScreen
import dev.reclaim.app.ui.reels.ReelsScreen
import dev.reclaim.app.ui.webblock.WebBlockerScreen
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

/**
 * Screen-level goldens, so the desk, panels, and dock stay one language as the
 * app grows. Record with `./gradlew recordRoborazziPlayDebug`.
 */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [34], qualifiers = "w411dp-h891dp-xhdpi")
class ScreenScreenshotTest {
    @get:Rule
    val compose = createComposeRule()

    private val onUpdate: ((AppSettings) -> AppSettings) -> Unit = {}

    @Test
    fun home() =
        capture("screen_home") {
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
                weekCounts = listOf(
                    DayCounts(appBlocks = 1, reelsBreaks = 2),
                    DayCounts(appBlocks = 2, reelsBreaks = 3),
                    DayCounts(appBlocks = 2, reelsBreaks = 4),
                    DayCounts(appBlocks = 1, reelsBreaks = 3),
                    DayCounts(appBlocks = 3, reelsBreaks = 4),
                    DayCounts(appBlocks = 2, reelsBreaks = 1),
                    DayCounts(appBlocks = 1, reelsBreaks = 2),
                ),
                onOpenSettings = {},
                onUpdate = onUpdate,
                onFeatureToggled = { _, _ -> },
            )
        }

    @Test
    fun apps() =
        capture("screen_apps") {
            AppsScreen(
                settings = AppSettings(
                    appBlockingEnabled = true,
                    blockedPackages = (Platform.INSTAGRAM.packages + Platform.TIKTOK.packages).toSet(),
                    downtime = DowntimeSchedule(enabled = true),
                ),
                onUpdate = onUpdate,
            )
        }

    @Test
    fun reels() =
        capture("screen_reels") {
            ReelsScreen(
                settings = AppSettings(
                    contentBlockingEnabled = true,
                    contentPlatforms = setOf(Platform.INSTAGRAM.key, Platform.YOUTUBE.key),
                    sensitivity = Sensitivity.BALANCED,
                ),
                onUpdate = onUpdate,
            )
        }

    @Test
    fun web() =
        capture("screen_web") {
            WebBlockerScreen(
                settings = AppSettings(webBlockingEnabled = true),
                onUpdate = onUpdate,
            )
        }

    @Test
    fun overlay() =
        capture("screen_overlay") {
            BlockOverlayScreen(
                args = BlockOverlayArgs(packageName = "com.instagram.android", reason = BlockReason.ALWAYS),
                onGoHome = {},
                onOpenReclaim = {},
            )
        }

    private fun capture(
        name: String,
        content: @androidx.compose.runtime.Composable () -> Unit,
    ) {
        compose.setContent {
            ReclaimTheme {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(ReclaimColors.Desk),
                ) {
                    content()
                }
            }
        }
        compose.mainClock.advanceTimeBy(1_000)
        compose.onRoot().captureRoboImage(
            filePath = "src/test/screenshots/$name.png",
            roborazziOptions = RoborazziOptions(
                compareOptions = RoborazziOptions.CompareOptions(changeThreshold = 0.02f),
            ),
        )
    }
}
