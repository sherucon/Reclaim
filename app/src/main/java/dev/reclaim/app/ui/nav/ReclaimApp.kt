package dev.reclaim.app.ui.nav

import androidx.activity.compose.LocalActivity
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import dev.reclaim.app.AppContainer
import dev.reclaim.app.analytics.AnalyticsEvents
import dev.reclaim.app.design.ReclaimColors
import dev.reclaim.app.design.Space
import dev.reclaim.app.design.components.DockItem
import dev.reclaim.app.design.components.FloatingDock
import dev.reclaim.app.domain.model.AppSettings
import dev.reclaim.app.domain.model.DayCounts
import dev.reclaim.app.ui.apps.AppsScreen
import dev.reclaim.app.ui.home.HomeScreen
import dev.reclaim.app.ui.reels.ReelsScreen
import dev.reclaim.app.ui.settings.SettingsScreen
import dev.reclaim.app.ui.webblock.WebBlockerScreen
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import java.time.LocalDate

/**
 * Four screens on a horizontal pager, so the page and the dock can both be
 * dragged. Every page shares one desk, one dock, and one paper language.
 */
@Composable
fun ReclaimApp(
    container: AppContainer,
    settings: AppSettings,
) {
    var showSettings by rememberSaveable { mutableStateOf(false) }
    val destinations = ReclaimDestination.entries
    val pagerState = rememberPagerState(pageCount = { destinations.size })
    val scope = rememberCoroutineScope()
    val onUpdate: ((AppSettings) -> AppSettings) -> Unit = { transform ->
        scope.launch { container.settingsRepository.update(transform) }
    }

    val today = LocalDate.now().toEpochDay()
    val weekCounts by produceState(
        initialValue = emptyList<DayCounts>(),
        key1 = today,
    ) {
        container.counterRepository.observe(today).collectLatest { value = it }
    }

    val view = LocalView.current
    val activity = LocalActivity.current
    val onWash = !showSettings && destinations[pagerState.currentPage] == ReclaimDestination.HOME
    DisposableEffect(activity, view, onWash) {
        val controller = activity?.let { WindowCompat.getInsetsController(it.window, view) }
        val previous = controller?.isAppearanceLightStatusBars
        controller?.isAppearanceLightStatusBars = !onWash
        onDispose {
            if (controller != null && previous != null) {
                controller.isAppearanceLightStatusBars = previous
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ReclaimColors.Desk),
    ) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize(),
            // Compose the neighbour tab up front so the first swipe into it
            // does not pay for the whole screen mid-gesture.
            beyondViewportPageCount = 1,
            key = { destinations[it].route },
        ) { page ->
            when (destinations[page]) {
                ReclaimDestination.HOME -> HomeScreen(
                    settings = settings,
                    weekCounts = weekCounts,
                    onOpenSettings = { showSettings = true },
                    onUpdate = onUpdate,
                    onFeatureToggled = { feature, enabled ->
                        container.analytics.logEvent(
                            AnalyticsEvents.FEATURE_TOGGLED,
                            mapOf(
                                AnalyticsEvents.Params.FEATURE to feature,
                                AnalyticsEvents.Params.ENABLED to enabled,
                            ),
                        )
                    },
                )
                ReclaimDestination.APPS -> AppsScreen(settings = settings, onUpdate = onUpdate)
                ReclaimDestination.REELS -> ReelsScreen(settings = settings, onUpdate = onUpdate)
                ReclaimDestination.WEB -> WebBlockerScreen(settings = settings, onUpdate = onUpdate)
            }
        }

        FloatingDock(
            items = ReclaimDestination.entries.map { DockItem(icon = it.icon, label = it.label) },
            selectedIndex = pagerState.currentPage,
            onSelect = { index ->
                scope.launch {
                    pagerState.animateScrollToPage(
                        page = index,
                        animationSpec = tween(durationMillis = 420, easing = FastOutSlowInEasing),
                    )
                }
            },
            position = { pagerState.currentPage + pagerState.currentPageOffsetFraction },
            onScrub = { index -> scope.launch { pagerState.scrollToPage(index) } },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .windowInsetsPadding(WindowInsets.navigationBars)
                .padding(bottom = Space.lg),
        )

        if (showSettings) {
            SettingsScreen(container = container, onClose = { showSettings = false })
        }
    }
}
