package dev.reclaim.app.design

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.unit.dp
import com.github.takahirom.roborazzi.RoborazziOptions
import com.github.takahirom.roborazzi.captureRoboImage
import dev.reclaim.app.design.components.DockItem
import dev.reclaim.app.design.components.FloatingDock
import dev.reclaim.app.design.components.InkCheck
import dev.reclaim.app.design.components.MiniBarChart
import dev.reclaim.app.design.components.PaperPanel
import dev.reclaim.app.design.components.PillToggle
import dev.reclaim.app.design.components.SegmentedPills
import dev.reclaim.app.ui.nav.ReclaimDestination
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

/**
 * Goldens for the six components that carry the paper-and-ink identity. Record
 * with `./gradlew recordRoborazziPlayDebug`, verify with
 * `./gradlew verifyRoborazziPlayDebug`.
 */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [34], qualifiers = "w411dp-h891dp-xhdpi")
class ComponentScreenshotTest {
    @get:Rule
    val compose = createComposeRule()

    @Test
    fun paperPanel() =
        capture("paper_panel") {
            PaperPanel(modifier = Modifier.size(width = 320.dp, height = 160.dp)) {
                Text(
                    text = "Protection",
                    style = MaterialTheme.typography.titleLarge,
                    color = ReclaimColors.Ink,
                )
                Text(
                    text = "Two of three protections on.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = ReclaimColors.Muted,
                )
            }
        }

    @Test
    fun pillToggle() =
        capture("pill_toggle") {
            Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                PillToggle(checked = true, onCheckedChange = {}, contentDescription = "On")
                PillToggle(checked = false, onCheckedChange = {}, contentDescription = "Off")
            }
        }

    @Test
    fun segmentedPills() =
        capture("segmented_pills") {
            SegmentedPills(
                options = listOf("Gentle", "Balanced", "Strict"),
                selected = "Balanced",
                onSelect = {},
                label = { it },
            )
        }

    @Test
    fun inkCheck() =
        capture("ink_check") {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    InkCheck(checked = true, size = 26.dp)
                    Text(
                        text = " Social",
                        style = MaterialTheme.typography.bodyLarge,
                        color = ReclaimColors.Ink,
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    InkCheck(checked = false, size = 26.dp)
                    Text(
                        text = " Gambling",
                        style = MaterialTheme.typography.bodyLarge,
                        color = ReclaimColors.Ink,
                    )
                }
            }
        }

    @Test
    fun miniBarChart() =
        capture("mini_bar_chart") {
            MiniBarChart(
                values = listOf(1, 4, 2, 6, 3, 5, 2),
                highlightIndex = 6,
            )
        }

    @Test
    fun floatingDock() =
        capture("floating_dock") {
            FloatingDock(
                items = ReclaimDestination.entries.map { DockItem(icon = it.icon, label = it.label) },
                selectedIndex = 1,
                onSelect = {},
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
                        .size(width = 360.dp, height = 200.dp)
                        .background(ReclaimColors.Desk)
                        .padding(20.dp),
                    contentAlignment = Alignment.CenterStart,
                ) {
                    content()
                }
            }
        }
        compose.mainClock.advanceTimeBy(1_000)
        // Linux and macOS antialias arcs and text a little differently, so a
        // small share of edge pixels is allowed to move.
        compose.onRoot().captureRoboImage(
            filePath = "src/test/screenshots/$name.png",
            roborazziOptions = RoborazziOptions(
                compareOptions = RoborazziOptions.CompareOptions(changeThreshold = 0.02f),
            ),
        )
    }
}
