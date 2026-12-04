---
name: Reclaim
description: A calmer phone, starting with a sunrise conversation.
colors:
  ink: "#1F1F1F"
  paper: "#F7F7F9"
  desk: "#ECECF0"
  muted: "#686868"
  placeholder: "#919191"
  dawn-coral: "#FC4E2A"
  dawn-crimson: "#FC3536"
  dawn-ember: "#FD6B3F"
  dawn-tangerine: "#FE8337"
  dawn-apricot: "#FEA16B"
  dawn-haze: "#FFC39F"
typography:
  wordmark:
    fontFamily: "Inter, sans-serif"
    fontSize: "42.7sp"
    fontWeight: 600
    lineHeight: 1.17
    letterSpacing: "0em"
  title:
    fontFamily: "Inter, sans-serif"
    fontSize: "32sp"
    fontWeight: 500
    lineHeight: 1.22
    letterSpacing: "0em"
  body:
    fontFamily: "Inter, sans-serif"
    fontSize: "16sp"
    fontWeight: 400
    lineHeight: 1.22
    letterSpacing: "0em"
  caption:
    fontFamily: "Inter, sans-serif"
    fontSize: "13.3sp"
    fontWeight: 400
    lineHeight: 1.2
    letterSpacing: "0em"
rounded:
  pill: "9999dp"
  card: "33dp"
  checkbox: "6.67dp"
spacing:
  text-gutter: "9.33dp"
  card-gutter: "16.67dp"
  card-gap: "6.67dp"
  tap-target: "48dp"
components:
  button-primary:
    backgroundColor: "{colors.ink}"
    textColor: "{colors.paper}"
    typography: "{typography.body}"
    rounded: "{rounded.pill}"
    height: "66.67dp"
    width: "100%"
  button-inline:
    backgroundColor: "{colors.paper}"
    textColor: "{colors.ink}"
    typography: "{typography.body}"
    rounded: "{rounded.pill}"
    height: "66.67dp"
    width: "100%"
  choice:
    backgroundColor: "{colors.paper}"
    textColor: "{colors.ink}"
    typography: "{typography.body}"
    rounded: "{rounded.pill}"
    padding: "10dp 26.67dp 10dp 24dp"
  permission-card:
    backgroundColor: "{colors.paper}"
    textColor: "{colors.ink}"
    rounded: "{rounded.card}"
    padding: "18dp"
  status-pill:
    backgroundColor: "{colors.paper}"
    textColor: "{colors.ink}"
    typography: "{typography.caption}"
    rounded: "{rounded.pill}"
    size: "52dp"
  text-field:
    backgroundColor: "{colors.paper}"
    textColor: "{colors.ink}"
    typography: "{typography.body}"
    rounded: "{rounded.pill}"
    height: "66.67dp"
  summary-card:
    backgroundColor: "{colors.paper}"
    textColor: "{colors.ink}"
    rounded: "{rounded.card}"
    padding: "20dp 24dp"
  back-button:
    backgroundColor: "{colors.ink}"
    textColor: "{colors.paper}"
    rounded: "{rounded.pill}"
    size: "50dp"
---

# Design System: Reclaim

## Overview

**Creative North Star: "The Sunrise Threshold"**

The onboarding is the product's front door: one saturated sunrise wash, a desk of cool paper, and a pen of near-black ink.
It is a short conversation, not a setup checklist, and the visual system is built to keep it that way.
Color belongs to the room, paper belongs to the controls, and ink belongs to every edge and every word that sits on paper.

The onboarding surface is the reference implementation for the whole product.
The daily screens now share its paper and ink; the warm-cream, PT Serif, soft-shadowed surface is gone.
The orange wash is the threshold: it belongs to first run and to moments that deserve arrival or ceremony, such as the block overlay.
Every other surface is a cool desk with flat paper panels, drawn ink edges, and Inter.

The feel is tactile and confident.
Controls are full capsules with hard ink outlines, the primary action is a single dark pill, and cards are flat paper with a drawn edge.
Nothing floats, nothing glows, and nothing competes with the question.

**Key Characteristics:**
- A full-bleed satin sunrise gradient behind every onboarding step and the block overlay, cropped to fill the screen.
- Cool paper controls on top of the wash, never translucent scrims.
- Hard ink outlines at 1.2dp or 1.5dp define every control silhouette.
- Inter only, with a soft black type shadow wherever paper-colored text sits on the wash.
- Full-round capsules for actions and choices; 33dp corners for cards.
- One question, one input pattern, and one pinned action per step.
- Motion is a short horizontal slide plus a fade, with no bounce.

## Colors

The palette is two materials: a saturated dawn and a cool paper desk under committed ink.

### Primary

- **Committed Ink** (#1F1F1F): every primary action, every control outline, and every primary text run on paper.
  It is the only brand-bearing color the controls use, so there is no second accent competing with it.
  Secondary detail lines fall back to Graphite Whisper.

### The Wash

The wash is a single raster asset, `app/src/main/res/drawable-nodpi/onboarding_orange.png` at 1080 by 1920.
The hex values below are sampled anchors for recreating or extending it, not flat fills to paint on controls.

- **Dawn Coral** (#FC4E2A): the warm bloom on the left edge.
- **Dawn Crimson** (#FC3536): the saturated red field along the top and upper right.
- **Dawn Ember** (#FD6B3F): the hot transition between red and orange.
- **Dawn Tangerine** (#FE8337): the saturated central orange that the questions sit over.
- **Dawn Apricot** (#FEA16B): the softer orange where the field opens into light.
- **Dawn Haze** (#FFC39F): the pale lower haze that keeps the navigation bar and the last text legible.

### Neutral

- **Cool Desk** (#ECECF0): the background of every daily screen, one step behind the paper.
- **Cool Paper** (#F7F7F9): the fill for every actionable surface and the label color on ink: choice capsules, permission cards, summary cards, text fields, status pills, and primary button labels.
- **Graphite Whisper** (#686868): secondary copy inside paper cards, detail lines, and the "Off" state dot.
- **Soft Graphite** (#919191): placeholder text only.

### Named Rules

**The One Wash Rule.** Saturated color exists only as the full-bleed backdrop.
It never fills a control, a card, or a text run.

**The Ink Edge Rule.** On paper, an ink stroke does the separating: 1.2dp on fields and inline actions, 1.5dp on choice capsules and cards.
No soft gray borders and no elevation.

**The No Pure Extremes Rule.** Ink is #1F1F1F and Paper is #F7F7F9.
Pure black and pure white stay out of fills and type; the only black in the system is the 20 percent legibility shadow.

## Typography

**Display Font:** Inter (400, 500, 600 bundled; system sans fallback)
**Body Font:** Inter (same family)

**Character:** Inter keeps the conversation plain-spoken and current.
Large sizes and tight line heights make one question read as a statement rather than a form label.
The soft type shadow is the only decorative treatment the type gets.

### Hierarchy

- **Wordmark** (600, 42.7sp, 50sp line): the Reclaim name on the welcome step and in the step header, in Cool Paper.
- **Title** (500, 32sp, 39sp line): exactly one question per step, two lines maximum, in Cool Paper.
- **Body** (400, 16sp, 19.5sp line): helper copy, choice labels, button labels, field text, and card copy.
  It is Paper on the wash and Ink on paper.
- **Caption** (400, 13.3sp, 16sp line): the On and Off status pill only, in Ink with no shadow.

### Named Rules

**The Inter Only Rule.** New screens use Inter.
PT Serif belongs to the legacy app and is not part of this language.

**The Shadowed Type Rule.** Paper-colored type over the wash carries a `0 1px 7px` black-at-20-percent shadow.
Ink-colored type on paper carries no shadow at all.

**The Two-Line Rule.** A step title never exceeds two lines, and helper copy never exceeds two lines.
Titles are hand-broken at the question's natural pause, as in the shipped copy.
If a question needs more room, shorten it rather than shrinking the type.

### Daily scale

Daily screens use the same Inter family with a working scale, defined in `Type.kt`.
Screen titles and hero figures are 32sp at 500 weight.
Panel titles are 19sp at 600, row titles 16sp at 600, and body copy 15sp at 400.
Capsule labels are 15sp at 600, and detail labels are 13sp at 500.
Nothing on the desk carries the on-wash shadow.

## Layout

Every step is a full-screen single column with no maximum width.
The backdrop always fills the viewport and is cropped, never tiled.

The frame owns three fixed zones.
On every step after the welcome, the top zone respects the status bar, then places a 50dp back circle at the left and the wordmark at the right, with 9.33dp side gutters and a 50dp minimum row height.
The content zone begins 117.33dp from the top.
The welcome is the one step without a nav row: it opens with the wordmark at 178dp, a 94dp breath, then the question and helper copy.
The bottom zone is the primary action: 16.67dp side gutters, a 66.67dp capsule, and 10dp of clearance above the navigation area.

Question and helper copy use the 9.33dp text gutter.
Cards and choice lists use 16.67dp side gutters.
Choice capsules stack with a 6.67dp gap.
Each step header reserves a minimum height so the question block holds its position: 145.67dp standard, 125.67dp on the app picker, and 188.34dp on permission steps.
The tall app-picker list scrolls inside its own viewport and fades its top and bottom edges by 20dp so the list reads as a continuation rather than a cut.
The step itself scrolls at large font scales; it never clips.

The system bar appearance is part of the frame.
Status bar icons turn light over the wash, and the navigation bar stays dark because the gradient fades pale behind it.

Daily screens share one frame, defined in `ScreenScaffold.kt`.
A 20dp side gutter, a 32sp title, a 28dp gap before the first panel, and 12dp between panels.
Panels are 33dp paper cards with a 1.5dp ink edge and 20dp of internal padding.
The 276dp dock floats 16dp above the navigation bar and reserves 112dp of scroll clearance.
No daily screen paints the wash.
Every target is at least 48dp, the back circle is 50dp, and every choice capsule is at least 66.67dp tall.

A step change is a 320ms horizontal slide at one fifth of the screen width, paired with a 220ms fade in and a 180ms fade out.
Reduced motion is required to collapse the slide to a fade; verify that before shipping.

### Named Rules

**The Pinned Continue Rule.** The primary action is always one full-width capsule pinned to the bottom of the step, outside the scroll.
There is never a second primary action on the same step.

**The One Input Rule.** Each step has exactly one input pattern: a choice list, a single text field, a permission card, or a summary.
Never two patterns on one screen.

## Elevation & Depth

There are no card shadows in this language.
Depth comes from the wash behind the paper, the hard ink edge around each surface, and the type shadow over the wash.
The primary action is the darkest flat object on the screen, and nothing floats.

### Shadow Vocabulary

- **On-wash type shadow** (`0 1px 7px rgba(0,0,0,0.20)`): paper-colored type over the gradient only.
  Never on ink text, controls, or cards.

### Named Rules

**The Flat Paper Rule.** A surface on paper is flat.
A type run on the wash may cast the legibility shadow, but no surface ever does.

## Shapes

Every interactive control except the checkbox is a full capsule with 9999dp corners: the primary button, choice capsules, the text field, inline actions, and the back button.
The status pill follows the same capsule form without being interactive.

Containers use 33dp corners.
The permission card and the summary card are the only rectangular containers.
The checkbox is the only small rectangular control, with 6.67dp corners.

Strokes are drawn, not implied.
Fields and inline actions use 1.2dp.
Choice capsules, cards, the checkbox, and the status pill use 1.5dp.
There are no 1dp hairlines anywhere in the system.

The gradient is never clipped into a card or a shape.
It is the room, not a material.

### Named Rules

**The Capsule Rule.** Every pressable control is a capsule except the checkbox.
The only rectangles in the system are the 33dp cards and the checkbox with its 6.67dp corners.

## Components

### Buttons

- **Shape:** full capsule.
- **Primary:** Ink fill, Cool Paper label, full width, 66.67dp tall, Inter Body at 16sp.
  One per step, pinned.
- **Inline:** Cool Paper fill, Ink label, 1.2dp Ink border, full width inside a card, 66.67dp tall.
- **Back:** a 50dp Ink circle with an 18dp Cool Paper chevron.
  It has no outline and no container chrome.
- **States:** the ink edge and fill stay put while pressed.
  A Compose ripple is the only feedback; there is no scale and no color flash in the specification.

### Choice Capsules

- **Style:** Cool Paper fill, 1.5dp Ink border, full capsule, 66.67dp minimum height.
- **Layout:** 24dp start padding, 26.67dp end padding, 10dp vertical padding, a 10dp gap to the leading mark, and a 12dp gap to the checkbox.
- **Leading mark:** a 25dp box holding a 20dp ink glyph, either the platform brand mark or a product icon.
- **Type:** title in Body at 16sp Ink, with an optional detail line in Body at 16sp Graphite Whisper.
- **Checkbox:** 25dp, 6.67dp radius, 1.5dp Ink border, Cool Paper fill, and a 16dp Ink check.
  The whole capsule is the target; the checkbox never owns a separate tap area.

### Permission Card

- **Style:** a 33dp Cool Paper card with a 1.5dp Ink border, a 180dp minimum height, and 18dp padding.
- **Header:** a 25dp shield glyph, an "Access" label in 16sp Ink, the permission footnote in 16sp Ink, and a status pill.
- **Status pill:** a Cool Paper capsule with a 1.5dp Ink border, a 52dp minimum width, a 24.67dp minimum height, a 5dp state dot, and a 13.3sp On or Off label.
  The dot is Ink when on and Graphite Whisper when off.
  The pill fill never changes.
- **Action:** a Cool Paper capsule with a 1.2dp Ink border, 66.67dp tall and full width.
  It sits inside the card, below the header.

### Text Field

- **Style:** a Cool Paper capsule, 66.67dp tall, with a 1.2dp Ink border and 24dp horizontal padding.
- **Type:** centered Body at 16sp Ink.
- **Placeholder:** "John Doe" in Soft Graphite.
  The title carries the question, so there is no floating label and no label above the field.

### Summary Card

- **Style:** a 33dp Cool Paper card with a 1.5dp Ink border and 24dp horizontal by 20dp vertical padding.
- **Rows:** an 18dp Ink check, a 16dp gap, and a Body line at 16sp Ink.
  Rows sit 18dp apart.
- **Content:** the summary lists human outcomes, not settings keys.

### Step Frame

- The frame owns the wash, the system bar appearance, the back-and-wordmark row, the content region, the pinned action, and the step transition.
- Steps own only their content.
- There are no progress dots in the shipped frame.
  Do not add them without a product decision.

### Onboarding Backdrop

- A full-bleed 1080 by 1920 raster sunrise, cropped with ContentScale.Crop.
- It is never tinted, tiled, or replaced with a flat fill.
- The sampled wash anchors exist to rebuild or extend the asset, not to paint UI.

## Do's and Don'ts

### Do:

- **Do** start every new surface from this language: paper, ink, Inter, capsules, and hard edges.
- **Do** keep exactly one primary action per screen, full width and pinned.
- **Do** apply the type shadow to every Paper-colored run that sits directly on the wash.
- **Do** keep copy sentence case, warm, specific, and short, with one question per step.
- **Do** keep button labels to the product's short human verbs: "Let's begin", "Continue", "Allow access", "Start using Reclaim".
- **Do** let content scroll at large font scales and keep every target at least 48dp.
- **Do** use the wash as the room rather than as paint for controls.
- **Do** carry this language into the rest of the app as those screens are revamped; this file is the source of truth for that work.

### Don't:

- **Don't** revive the legacy PT Serif, warm cream #F6F4EF, pastel icon bubbles, or soft floating cards in new work.
- **Don't** add drop shadows to paper surfaces or use Material elevation and tonal surfaces.
- **Don't** fill a button, card, or text run with the saturated dawn colors.
- **Don't** use 1dp hairlines or soft gray outlines; every outline is ink and at least 1.2dp.
- **Don't** place text on the brightest orange without the type shadow; the contrast issue on that region is still open in PRODUCT.md.
- **Don't** use uppercase, tracked labels, emoji, or exclamation marks.
- **Don't** add progress dots or Material components to the step frame; it has one back control, one wordmark, and one action.
- **Don't** expand official platform logos beyond the current onboarding picker until the open identity decision in PRODUCT.md is resolved.
- **Don't** design a dark variant for v1; the product ships light only.
