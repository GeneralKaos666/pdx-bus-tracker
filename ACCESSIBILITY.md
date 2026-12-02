# Accessibility

PDX Bus Tracker aims to be usable with Android's accessibility features. This page
says what the app supports today, what it does not, and how to report a barrier.
It is a plain statement of intent and current state, not a certification or the
result of an independent audit.

## Supported environments

- Android 12 or newer (the app's `minSdk` is 31)
- TalkBack and other screen readers that use Android's accessibility tree
- System font size and display size scaling
- Android's "remove animations" setting and the animator, transition, and window
  animation scales set to zero
- Light and dark themes, including the true-black AMOLED theme
- English and Spanish (the app follows the device language)

## What works today

- **Screen readers.** Compose controls expose roles and state: tab bars announce
  the selected tab, expandable line and stop rows report expanded or collapsed,
  settings rows expose switch and radio-button state, and section titles are marked
  as headings so they can be navigated by level.
- **Images and maps.** Decorative and map surfaces carry labels or are marked as
  images rather than left unlabelled.
- **Live updates.** The trip planner's itinerary list is announced politely when
  results change, so a new set of options is not silent.
- **Reduced motion.** With animations off, the app drops movement and keeps opacity
  and color changes. Shimmer placeholders stop animating instead of looping.
- **Large text.** Text follows the system font size. Layouts use scrolling
  containers so scaled text stays reachable.
- **Color.** Each theme pairs a background with a foreground color rather than
  relying on hue alone for meaning, and per-line badge colors are user-adjustable.
  Departure rows also carry text and icons next to countdowns.

## Known limitations

- **Maps.** The trip planner map is a visual aid. Stop pins and route lines are not
  individually focusable, so the map is not fully navigable with a screen reader.
  The same itineraries are always available as text in the results list; use that
  list to read and choose options.
- **Countdowns.** Arrival rows are read as text and are not announced on every
  refresh. There is no option to have the board speak changes as they happen.
- **Widget and notifications.** The home-screen widget and departure notifications
  are built from Android's remote views and notification APIs, so their
  accessibility depends on the launcher and on TalkBack's notification handling.
  Notification text is kept short and self-contained.
- **No formal conformance claim.** The project has not been audited against WCAG
  2.2 or the Android accessibility guidelines as a whole. Individual issues are
  fixed as they are reported.

## Reporting a barrier

Open an issue with the accessibility template:
<https://github.com/GeneralKaos666/pdx-bus-tracker/issues/new/choose>

Include:

- The app version (Settings → About), Android version, and device
- What you used: TalkBack, large font size, reduced motion, a specific theme,
  switch access, or another setting
- What you did, what happened, and what you expected
- A screen recording with TalkBack audio if you can make one; it is the most
  useful evidence

If the issue needs private details, use the contact in
[SECURITY.md](SECURITY.md) instead of a public issue.
