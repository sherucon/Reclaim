# Product

<!-- impeccable:product-schema 1 -->

## Platform

android

## Users

People aged 13 and up using their own Android phone who want to use social media deliberately rather than reflexively.
They install Reclaim themselves and configure it for their own habits.
The product is not a parental-control or managed-device tool, and v1 has no child profiles or remote supervision.

## Product Purpose

Reclaim helps a person use social media deliberately by combining three controls on one device: blocking short-form video surfaces inside native social apps, blocking selected apps outright and during a daily downtime window, and filtering distracting websites system-wide through a local DNS-filtering VPN.
It also plans home-screen widgets and a distraction-reduced in-app web view for each supported platform.
Success means protection is actually on and the phone feels calmer, measured through onboarding completion, permission grant rates, first protection enabled within 24 hours, D1/D7/D30 retention, active protection days, and low false-positive overlays, crashes, and ANRs.

## Positioning

The three controls ship together, work locally with no account and no cloud sync, and every feature is free.
Funding comes from at most one sponsor card at a time, rendered in Reclaim's own visual language and kept out of onboarding, permissions, Settings, widgets, the app picker, the web view, and the block overlay.
A neighboring social-media blocker could copy one control, but not the combination plus the local-first, no-account, fully free, open-source terms.

## Operating Context

Android 10 (API 29) and newer, targeting Android 16 (API 36).
Blocking relies on Android accessibility services (foreground app detection and Reels/Shorts detection), a local `VpnService` for DNS filtering, an optional notification listener, and a foreground service for the VPN.
Onboarding is a twelve-step conversation that grants permissions in context, adapts to earlier answers, can be skipped, and resumes after a kill.
Distribution is Google Play first with a 13+ audience and GitHub Releases as backup; `play` and `libre` flavors ship from one codebase.
Hardware verification happens on a Redmi Garnet (`2312DRA50I`, Android 16); MIUI/HyperOS freezes background processes, drops accessibility grants on force-stop, and requires restricted-settings approval for ADB-installed apps.

## Capabilities and Constraints

Shipped through phase 4: the four-tab shell (Home, Apps, Reels, Web), conversational onboarding, Settings, the app blocker service with a full-screen block overlay, notification suppression, downtime, a five-minute pause, local counters, consent-gated Firebase Analytics and Crashlytics in the `play` flavor, and golden tests.
The Web switch persists but filters nothing until the VPN phase; the Reels switch persists but detects nothing until phase 5.

Planned: Reels/Shorts detection and enforcement (phase 5), DNS-filtering VPN with category lists and custom domains (phase 6), widgets and deep links (phase 7), in-app web experience with injected CSS and scripts (phase 8), then AdMob sponsor cards, the illustration set, Play declarations, and staged rollout (phase 9).

Technical constraints: Kotlin and Jetpack Compose only, with no Flutter, React Native, or WebView-based app shell; no DI framework or premature modularization; no third-party SDKs beyond Firebase Analytics, Crashlytics, AdMob, and the UMP consent library; the `libre` flavor must build without proprietary dependencies.

Product constraints: no accounts, login, cloud sync, device pairing, parental controls, child profiles, billing, paywall, paid ad removal, usage-stats dashboard, iOS app, root-only features, dark theme in v1, remote config, A/B testing, or feature flags in v1.
Protection must fail open for system usability: never lock the user out of Settings, the launcher, the IME, or Reclaim itself.
DNS filtering cannot stop DoH/DoT, secondary devices, or browsers that bypass it.

Terminology: "block" for a deliberate interruption, "downtime" for the daily protected window, "pause" for the five-minute emergency bypass, "reels" for short-form video surfaces, and "sponsor card" for the native ad unit.

Open decisions: the shipped onboarding uses real platform brand logos while decision D18 commits to Reclaim's own glyphs and letter tiles; the conflict is unresolved.

## Brand Commitments

Name: Reclaim. Tagline: "A calmer phone."
Voice is friendly, calm, specific, and concise, with no guilt, no fear, no medical claims, and no "addiction" language.
Buttons are short and human.
The product is free and open source under GPL-3.0, has no account, and does not sell data.
Funding is a single capped sponsor card, always labeled `Sponsored` with the mandatory AdChoices control, never disguised as Reclaim content.

## Evidence on Hand

- `IMPLEMENTATION_PLAN.md`: v3 product, technical, visual, onboarding, analytics, monetization, and launch plan.
- `PROGRESS.md`: current phase status, hardware findings, and open decisions.
- `docs/visual-qa.md`: phase 2 visual review, device notes, and deliberate choices.
- Roborazzi goldens in `app/src/test/screenshots`, 91 unit tests, and green CI on `662761a`.
- Device verification on a Redmi Garnet; the Redmi Note 5 Pro with a Pixel ROM has never been connected.
- No user research, testimonials, press, install-base numbers, or customer logos exist; future work must not fabricate any.

## Product Principles

1. Local-first and private by default: no account, no backend, no cloud sync, and no names, package names, domains, URLs, page content, or notification content leave the device.
2. Free for everyone, quietly funded: every feature stays free, and at most one sponsor card appears in a low-intent surface, capped and never inside a blocking or setup moment.
3. Fail open and explain: protection never locks the user out of Settings, the launcher, the keyboard, or Reclaim itself, and every sensitive permission is requested with a plain-language reason and its true system state.
4. Smallest complete implementation: no SDK sprawl, no DI framework, and no premature modularization.
5. Calm, not clinical: the product helps without guilt, fear, medical claims, or "addiction" language.

## Accessibility & Inclusion

TalkBack coverage is part of the visual QA bar: every toggle announces its role and label, charts carry a summary, and the dock announces the selected tab, with 48 dp minimum touch targets.
Onboarding must scroll rather than clip at large font scales and reduce motion to a fade.
Known open issue: onboarding text falls below WCAG AA on the brightest part of the wash without a scrim, and the fix is undecided.
