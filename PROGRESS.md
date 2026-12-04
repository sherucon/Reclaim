# Reclaim progress

Status snapshot for the native Android build.
Last updated: 2026-12-04.
Branch: `main`, with the app-wide UI refresh merged.
Repo: https://github.com/sherucon/Reclaim

## Snapshot

| Item | State |
|---|---|
| Phases complete | 0, 1, 2, 3, 4 |
| Next phase | 5, Reels and Shorts detection |
| Unit tests | 97, all passing |
| Android Lint | 0 issues |
| ktlint | Clean |
| CI | Last green on `662761a`; this merge runs on push |
| Device verified | Redmi Garnet `2312DRA50I`, Android 16; UI refresh checked on hardware, including both overlay states |
| Not yet verified on hardware | Redmi Note 5 Pro with Pixel ROM, never connected |
| Uncommitted work | None |

## Phase status

| Phase | Scope | State |
|---|---|---|
| 0 | Environment, Firebase, build flavors, telemetry, CI | Done and verified live |
| 1 | Domain model, settings, counters, 61 tests | Done |
| 2 | Design system, four-tab shell, golden tests | Done; rebuilt in the onboarding language on `ui-redesign` |
| 3 | Conversational onboarding, permissions, settings screen | Done, walked end to end |
| 4 | App blocker service, block overlay, notification suppression | Done and verified, except notification cancellation |
| 5 | Reels and Shorts detection | Not started |
| 6 | DNS-filtering VPN | Not started |
| 7 | Widgets and deep links | Not started |
| 8 | In-app web experience | Not started |
| 9 | Ads, visual polish, Play release | Not started |

## What works today

- Four-tab shell on one cool desk, with a swipeable pager and a paper dock you can also drag across.
- Home shows the three protection switches and the blocking summary that matters today.
- Apps screen owns downtime, the blocked app list, notification state, and a five-minute pause.
- Reels screen leads with the scroll budget, then the sensitivity capsules and the five detectable surfaces.
- Web screen holds the filter switch, the three categories, and the local-VPN explanation, with no VPN behind it yet.
- Onboarding asks up to twelve questions, persists every answer, resumes after a kill, and can be skipped.
- Accessibility and notification services are registered and their permission state is read from the system.
- A blocked app is interrupted by a full-screen overlay within about one second.
- Downtime blocks even when the master switch is off, and a running app is re-checked every fifteen seconds.
- Blocked app notifications are cancelled when suppression is on.
- Settings has analytics consent, a battery exemption card, and "run setup again".

## Design system

- One language now: cool desk `#ECECF0`, paper `#F7F7F9`, ink `#1F1F1F`, muted `#686868`.
- Flat 33 dp paper panels with a 1.5 dp ink edge; no shadows, no tonal steps, no pastel bubbles.
- Full capsules for actions and segmented controls; ink fills the selected state.
- Inter only, with a working scale for daily screens and the larger onboarding scale over the wash.
- The wash appears on first run and the block overlay, never behind daily work.
- Icons are Font Awesome Free, drawn as glyphs; platform marks are the app's own initial-on-paper glyphs.
- The dock is a paper capsule with one sliding ink indicator.

## Telemetry

- Firebase project `reclaim-5972d`, Analytics and Crashlytics behind consent.
- Analytics is off by default and debug builds override it so DebugView works.
- The event taxonomy carries step ids, option codes, counts, and buckets only.
- No names, package names, domains, URLs, or page content are sent, and a test enforces it.
- Local daily counters are recorded for app blocks, reels breaks, and blocked queries.

## Platform behaviour learned on hardware

- MIUI freezes background app processes. The accessibility service stays "bound" but stops receiving events, so blocking silently dies.
  The Settings "Stay awake" card reports the battery exemption and links to the system list.
- MIUI removes an app's accessibility grant when the app is force-stopped.
- Apps installed over ADB need `ACCESS_RESTRICTED_SETTINGS` allowed before any accessibility service can be enabled.
- The overlay launches fine from the accessibility service on this ROM, so no `SYSTEM_ALERT_WINDOW` fallback is built.

## Known gaps and decisions waiting

1. Notification suppression has not been exercised with a real blocked-app notification.
2. Charts are absent for now. App blocks are recorded locally; reels and DNS recording land with phases 5 and 6, so no screen shows a number it cannot back.
3. Onboarding text still sits below WCAG AA on the brightest part of the wash without a scrim; the muted token was darkened, but the paper type over the wash is unresolved.
4. The onboarding uses real brand logos, which contradicts plan decision D18 (own glyphs only). Confirmation pending.
5. The device pass covered every tab, Settings, and both overlay states at 1.0 and 1.3 font scale; TalkBack and reduced motion still need a pass.
6. `app/gradients/` holds 20 MB of source PNGs, four of them unused, and the packaged orange drawable is 3.5 MB.
7. No golden test covers onboarding, so its visuals have no automated net.
8. Phase 6 owns the VPN, so the Web switch persists but filters nothing yet.
9. Phase 5 owns reels enforcement, so the Reels switches persist but detect nothing yet.

## Roadmap

1. Phase 5: Instagram and YouTube view-id detection, TikTok heuristic, chat-safety guard, reels overlay.
2. Phase 6: DNS-filtering VPN with category lists and custom domains.
3. Phase 7: widgets and deep links.
4. Phase 8: in-app web experience with injected CSS and scripts.
5. Phase 9: AdMob sponsor cards, illustration set, Play declarations, staged rollout.

## Build and verify

```sh
export JAVA_HOME=/Users/sher/.gradle/jdks/eclipse_adoptium-17-aarch64-os_x.2/jdk-17.0.16+8/Contents/Home
./gradlew ktlintCheck lintPlayDebug testPlayDebugUnitTest testLibreDebugUnitTest verifyRoborazziPlayDebug assemblePlayDebug assembleLibreDebug
```

- JDK 17, Gradle 8.14.7, AGP 8.13.2, Kotlin 2.2.21, Compose BOM 2025.10.01.
- `compileSdk` and `targetSdk` 36, `minSdk` 29.
- Flavors: `play` (Firebase today, AdMob later) and `libre` (no proprietary SDKs).
- Roborazzi goldens live in `app/src/test/screenshots` and allow 2 percent pixel drift for cross-platform antialiasing.
  They cover the five core components, the dock, Home, Apps, Reels, Web, and the block overlay.
- Debug tools: `DebugCrashReceiver` for Crashlytics and `DebugSettingsReceiver` for forcing downtime or pause.

## Repo notes

- The project lives in worktrees: `main` at `662761a` and `smooth-tabs` at `11ab325`, which is now behind.
- The implementation plan is `IMPLEMENTATION_PLAN.md`; visual review notes are `docs/visual-qa.md`.
- Commits are only made when the user asks for a specific batch.
