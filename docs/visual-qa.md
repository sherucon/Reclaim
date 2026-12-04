# Visual QA

Reviewed in Phase 2 on the Redmi `garnet` (HyperOS, 1220 x 2712, density 2.75), plus the
Roborazzi goldens in `app/src/test/screenshots`.
The December 2026 redesign pass is recorded at the end of this file.

## What was checked

- Screens: Home, Apps, Reels, Web.
- Goldens: soft card, pill toggle, segmented pills, status ring, mini bar chart.
- Reports: 9 golden screenshots and 61 unit tests green, lint reports 0 issues.
- Tokens: no hardcoded colors, radii, or shadows outside `design/`.
- Touch targets: 48 dp minimum on every interactive element.
- TalkBack: every toggle announces its role and label, charts carry a summary, and the dock
  announces the selected tab.

## Findings and fixes

| Finding | Fix |
|---|---|
| The secondary pill was nearly invisible on white cards (`SurfaceMuted` on `Surface`). | The secondary style uses `CanvasRaised`, which reads as a control without a border. |
| Uppercase tracked overlines read like template badges. | Sentence case with light tracking, per the unslop adaptation in the plan. |
| The variable font ignored every weight; all text rendered regular. | Static PT Serif Regular and Bold are bundled, and the scale's five weights resolve to those two. |
| The Pip idle float was motion without meaning. | Removed. Illustration is static and motion is reserved for state changes. |
| The Home subtitle was generic. | It states the real number of active protections and updates as the switches change. |
| The date overline shouted. | `Sunday, 15 November`, not `SUNDAY, 15 NOVEMBER`. |
| Zero-value chart bars looked like data. | They render as a 4 dp baseline tick, visibly different from a real bar. |
| Gaps between cards measured 8 to 27 dp because an 8 dp shadow filled the 14 dp spacers, and gradient cards faded into the canvas so their bottom edge disappeared. | Shadow drops to 4 dp, gradients end on their own tint instead of the canvas, and every card gap is 16 dp. Measured clean canvas between cards is now 8 to 10 dp, evenly. |
| The mascot added a character to maintain and a card to explain it. | Removed. Personality comes from type, color, and object illustrations. |
| Package names and "Detected natively" exposed internals. | Removed. Rows show the app or platform name only. |
| Filler overlines above every page title. | Removed from Apps, Reels, and Web. Home keeps the date, which is real information. |
| The section color lived inside the hero card, so the page itself was flat and the card had to carry both identity and content. | The wash is now the page background: it crossfades in place on tab change, fades to the canvas by 78 percent of the height, and every card is plain white. |
| Outline icons at a 1.75 stroke read thin against the pastel circles. | Font Awesome Free solid at 24 dp, drawn from one bundled font. One filled shape per idea, no stroke tuning. |
| The default Navigation crossfade lasted long enough to ghost two screens at once. | Tabs are a pager now: the page follows the finger, the dock scrub jumps pages, and the wash crossfades to the new section color once the page settles. |
| Toggles and the sensitivity control read as flat stickers on the page. | Both sit in a shallow recess: a 6 percent warm inner shade, a top inner shadow, and a raised white thumb or pill. The segmented control is draggable as well as tappable. |
| Every switch stayed sage green, even on the lilac and sky tabs. | Controls read the tab accent from a composition local: switch on-state, checks, day chips, selected segment label, and the active dock icon all follow the section. Neutral chrome stays neutral so color still means "on". |
| The tab bar and the sensitivity control were two different components with two different drag behaviors. | Both are one `SegmentedTrack`: one sliding pill, one drag gesture, one inset treatment. |
| The dock was fully opaque, so scrolling content vanished behind a solid bar. | The dock alone is glass at 74 percent white, with a 168 dp canvas scrim behind it. Content fades as it passes under, shapes show through, and the labels stay readable. |
| Tab switches felt jittery: the page spring, the wash fall, the capsule step, and the accent snap all started at the halfway point on different timings. | One eased 420 ms page glide, a 340 ms wash crossfade that starts with the page, a capsule that tracks the pager continuously, and accent colours that change at the same moment. |
| The dock sat flat on the content behind it. | A 12 dp shadow under the bar, visible through the glass at its lower edge. |
| The section accent never changed on screens after a tab switch, so Apps kept sage controls. | `LocalSectionAccent` was a static composition local, which Compose does not track. It is a tracked `compositionLocalOf` now. |
| A blocked app showed a material alert for the pause confirmation. | `SoftDialog` uses the app card, pills, and type instead. |

## Known gaps, by phase

- There is no mascot. Object illustrations are still placeholders until the Phase 9 art pass.
- The Phase 2 chart numbers were demo values; the December redesign removed the charts until reels and DNS counters exist.
- Toggles hold local state only in this phase; persistence arrives with the ViewModels.
- Bar and ring values animate from zero on first composition; reduced motion support lands in Phase 3.
- Light theme only; the warm dark theme is a v1.1 item.

## Measuring rhythm

`tools/measure_rhythm.py <screenshot> [x]` walks one column and prints card runs and clean-canvas
gaps in dp. It is how the uneven spacing above was found and confirmed fixed, rather than judged by eye.

Goldens are recorded on macOS and verified on Linux CI, where antialiasing of arcs and text differs.
`ComponentScreenshotTest` allows 2 percent of pixels to move for that reason; anything structural still fails.
Comparison images land in `app/build/outputs/roborazzi` and are uploaded when CI fails.

## Deliberate choices that a reviewer may question

- Bold display type (700) is kept against the general preference for 400 to 600. The direction in
  plan section 5.1 depends on it, and the deviation is recorded in 5.11.
- Cards float with a warm diffuse shadow instead of a hairline border. This is the one place the
  app spends elevation, and it is what makes the surface read as tactile rather than flat.
- The floating dock scrolls content underneath it. Content still ends above the dock when scrolled
  to the bottom, because the scaffold reserves the dock height.


## UI redesign pass, 4 December 2026

Reviewed on the Redmi Garnet after installing the play debug build, plus new Roborazzi goldens.

- Screens: Home, Apps, Reels, Web, Settings, and the block overlay in both the always-blocked and quiet-hours states.
- Goldens: paper panel, pill toggle, segmented pills, ink check, mini bar chart, dock, four tabs, and the overlay.
- Reports: 97 unit tests green, lint 0 issues, ktlint clean, both flavors assemble.
- Touch targets: 48 dp on toggles, checks, day chips, segments, dock cells, and buttons.
- Contrast: the muted token moved from `#7A7A7A` to `#686868`, so 15 sp detail copy clears 4.5:1 on both desk and paper.

### Findings and fixes

| Finding | Fix |
|---|---|
| Four tab-tinted washes, pastel icon bubbles, soft shadows, and PT Serif fought the onboarding language. | One cool desk, flat paper panels with ink edges, and Inter across every tab. |
| Toggle tracks were 32 dp tall, so the whole target was below 48 dp. | The track stays 32 dp, wrapped in a 48 dp toggleable area. |
| An unchecked `InkCheck` had no accessible name; the label sat on the tick that only exists when checked. | The label lives on the checkbox, and the decorative tick is cleared from semantics. |
| Segmented options and day chips were 40 dp tall. | Both are 48 dp, and a day chip announces the full day name instead of "Mo". |
| Home, Reels, and Web showed invented weekly numbers. | Removed. App blocks are recorded locally; reels and DNS recording arrive with Phases 5 and 6. |
| The onboarding muted caption failed 4.5:1 on the pale wash. | The shared muted token is now `#686868`. |
| The launcher icon and window background were sage on warm cream. | Ink glyph on the cool desk, so launch and app match. |

### Known gaps

- Device checks ran at 1.0 and 1.3 font scale; TalkBack and reduced motion have not been re-run for the new screens.
- Settings is verified on device but has no golden, because it needs an `AppContainer`.
- The overlay is covered by a golden and was also launched in both states on device.
