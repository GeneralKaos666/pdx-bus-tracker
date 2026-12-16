## What's New in v4.22.1

- **A newer foundation underneath:** refreshed libraries and build tools, with the app now compiling against Android SDK 37.2. Nothing is meant to look different.

## What's New in v4.22.0

- **The Lines tab looks like lines:** its tab icon is now a route sign instead of a map.
- **Rotation keeps your place:** the search text, an expanded arrivals list, the tracked vehicle, and the open line in the routes browser all survive a rotation.
- **The data-age note counts up:** the "Updated X min ago" line now ticks over while you watch instead of freezing at the first value.
- **Departure alerts are not thrown away:** a departure that came due while notifications were blocked is still eligible to alert once they are allowed.
- **Screen readers hear the state:** settings and widget rows announce themselves as switches or choices with their on/off or selected state, section titles are headings, and alert links have a full-size tap target.
- **Colour choices are translated:** the accent preset names are read in Spanish instead of English.
- **Times speak your language:** the clock follows the phone's 12- or 24-hour convention instead of always showing AM/PM in English, and trip durations are translated.
- **Station alerts reach the stop:** an alert scoped to a stop, such as a lift outage or a closure with no line attached, now appears above that stop's arrivals.
- **Midnight trips stay on the right day:** a trip that starts before midnight and ends after it now keeps the correct arrival day and shows its transfer wait.
- **The widget says what it means:** after the last favourite is removed it shows the no-favourites hint instead of a permanent "Refreshing" message.
- **Readable where colour is customised:** route badges pick a contrasting glyph colour, and option cards no longer clip their times at large font sizes.
- **The return trip keeps its place:** the swap control re-plans the trip in the opposite direction, and the current plan stays on the map and in the results while the return trip loads instead of blanking.
- **Trip results now say where they go:** the results view names the origin and destination above the options.
- **Steps lead somewhere:** tapping a bus or train leg opens the arrivals board for the stop you board at, instead of leaving the leg as a dead end. Streetcar and lettered lines now highlight their own line on that board.
- **Browsing trips is one tap:** earlier and later controls step the plan half an hour at a time from the results view, a share control sends the selected option as text, and changing an option or refreshing no longer blanks the map and closes the results while the new request runs.
- **Fewer taps to schedule:** the depart-at and arrive-by chips show their chosen time instead of hiding it in a second control, quick presets add 15 minutes, 30 minutes, 1 hour, or 2 hours above the date picker, and the stop picker opens with the keyboard already in the search field.
- **A way out of dead ends:** a failed request offers Try again, and a plan with no trips offers to allow more walking or depart now.
- **Your usual origins, too:** the origin picker remembers where you started from and lists recent origins, while the destination picker lists recent destinations, instead of both showing past destinations under one "Recent trips" heading.
- **Clearer results for screen readers:** the selected trip option announces itself as selected, the origin and destination are announced when results open, and a leg that opens arrivals says so before it is activated.
- **A map that keeps up:** a locate control centers the planner map on your position, the trip card starts collapsed on compact screens, and travel mode and priority moved into the options sheet so the map keeps more room.
- **Motion that follows every change:** planning a trip now eases its results in instead of swapping screens, switching between trip options fades the totals and legs, search panels fade between loading, results, and "no stops found", the trip status sheet fades from its spinner to the stop list, and the wider-screen arrivals pane fades in when it opens. The line chip above the routes list now expands and collapses with the accordion it belongs to.
- **Every control reacts:** the buttons that were still static now press like the rest of the app — the retry button in error states, the arrivals trip-info button, the line chip's close button, Recents actions, the results back and refresh controls, the time picker, widget setup, and the Settings colour picker. Selected colour swatches and corner-style rows also fade their highlight, and switching between a scheduled and a live arrival fades the countdown pill instead of snapping.

## What's New in v4.21.0

- **Plan for any time:** the trip planner now offers Depart now, Depart at, and Arrive by. Pick a day and a time in one sheet, so tomorrow's trip no longer has to be planned as today's.
- **Results that use the whole screen:** trip options open in a full view with the route map at the top, one card per option showing its departure and arrival times, duration, transfers, and line badges, then the full leg list with waiting times between legs. Back returns to the planner with your trip still there.
- **Your usual stops, one tap away:** the origin and destination picker now opens with your recent trips, favorite stops, and recent stops above the search box.
- **Fewer taps to plan:** travel mode and the fastest/fewest-transfers/least-walking choice are visible in the planner card instead of behind the options sheet, and Find trips stays pinned at the bottom of the card so it never scrolls away.

## What's New in v4.20.3

- **A newer foundation underneath:** the build toolchain now runs on the latest Gradle and Android Gradle Plugin, with the Kotlin compiler on 2.5. Nothing is meant to look different — this release clears the way for the next round of features.
- **Library refresh:** Material 3, the home-screen widget libraries, Navigation, WorkManager, the network client, the date/time library, and the map engine are all on their newest releases. Maps keep the same OpenGL renderer, so phones without Vulkan support are unaffected.
- **Status bar icons still follow your theme:** the full-screen layout setup moved to the newer AndroidX API, which leaves the status and navigation bar icon colours to the app. They are still set from your light or dark theme, so they never disappear into the background.

## What's New in v4.20.2

- **MAX shuttles show the line they replace:** when construction sends shuttle buses out for the MAX Blue, Orange, Red, and Yellow lines, their arrivals and map markers now carry that line's badge and colours instead of a generic bus one, and the bus lines numbered above 99 (155-Sunnyside and 156-Mather Rd) get a proper bus badge.
- **A delay that says which way:** the trip status sheet now names whether a vehicle is running early or delayed instead of showing a bare number of seconds.
- **The scheduled time is the scheduled time again:** the clock under each arrival shows the timetable's posted time, as the "Show scheduled time" setting promises, instead of the live estimate that drifts with a bus's lateness. A late bus now reads its scheduled departure while the countdown and the "min late" note keep tracking it in real time.

## What's New in v4.20.1

- **Motion that feels alive and responsive:** buttons and dialogs across the trip planner, favorites, and widget setup now press with a visible response, switching between trip options fades instead of snapping, and the lists you open most — recent stops, arrivals, and search results — introduce their rows one at a time.
- **Drags that glide to a stop:** reordering favorites and widget stops now springs the row home instead of snapping, and the widget setup screen fades in when it opens and transitions between its list, message, and error states.

## What's New in v4.19.0

- **Nearby stops recover from a denied location:** if location permission is permanently denied, the app now offers to open its settings instead of showing a retry that does nothing. An approximate location is also accepted, so "Nearby stops" works without precise GPS.
- **Honest trip options:** the option chips in Trip Planner are now named for what they are — "Fastest", "Fewest transfers", and "Least walking" — instead of by their position in the list, so the same name can no longer appear on two different options.
- **One back button in Settings:** the back arrow in the bottom bar now closes an open Settings page first, matching the system back gesture instead of jumping straight out of Settings.
- **Honest errors you can retry:** the Favorites and Recent lists no longer blame your connection for a problem that is local to the app, and every list error now offers a working "Try Again" — including the live arrivals board.
- **Your trip stays put:** planning a trip and then switching tabs no longer throws the results away — the plan is fetched again and the options sheet comes back, including after Android recreates the app in the background.
- **Search that recovers:** if the stop list fails to load while you are searching, the panel now offers a "Try Again" button instead of leaving you to clear the box and retype the query.
- **A steadier bottom bar:** the tabs no longer shift sideways when you switch between them, and every button in the bar is easier to hit. The bar is icon-only now, so each tab's name appears at the top of its own screen.
- **Clearer tab names:** the first tab is now "Home" (it is where you search as well as your favorites), "Recent" is "Recents", and "Routes" is "Lines" — which is what that screen actually lists.
- **Save stops from anywhere you find them:** search results, recent stops, and the lines browser now show a heart on each stop that you can tap to save or unsave it. It fills in when a stop is saved, so you can always see at a glance what is in your favorites. The same heart now replaces the trash icon in your favorites list and the star in Recents. Removing a favorite from your list still asks you to confirm first — but it no longer offers an Undo afterwards.
- **A lines browser that keeps up with you:** tapping a route now brings it into view so its directions are not hidden below the fold, a chip tells you which route and direction you are looking at (with one tap back to the full list), and being offline says so plainly instead of blaming the connection and offering a button that cannot work — the list reloads itself the moment you are back online.
- **Nearby stops now tell you how far and which way:** each row in the nearby list shows how far away the stop is and the compass direction to it, nearest first. Distances come from TriMet; the direction is worked out from where you are. Lists that do not know your location are unchanged.
- **Arrivals holds up better:** a scheduled time no longer looks like a live one, and the stop number is easier to read.
- **Smaller craft fixes across the lists:** stop names and line badges survive a large font setting without clipping, searching shows the same shimmering placeholders as every other list, the corner-radius slider previews as you drag, and reordering your favorites now explains itself once.
- **One heart everywhere:** the heart on the arrivals screen is now the same one used on search results, Recents, Lines and Favorites.
- **One vocabulary:** the app now calls a transit line a "line" everywhere (it previously mixed "route" and "line"), the heart always "saves", and the Recents screen uses the same name as its tab.
- **The app no longer crashes on a background schedule refresh:** it was downloading TriMet's whole schedule file and parsing a 44 MB table of route shapes that nothing in the app uses. That alone needed more memory than the app is allowed, so the refresh never once completed — and because the failure was caught, it left the app running out of memory, free to be killed at any moment (which is why it could die while you were in Settings or looking at nearby stops). That table is no longer read, and the refresh now completes.
- **Better with a screen reader:** expandable rows say whether they are open or closed, the Settings submenu header announces itself as the way back, trip origin and destination fields say which they are, and stop details are read with commas instead of middle dots.
- **Trip planner asks first:** it no longer asks for your location just because you opened the page, each endpoint row can pick a spot on the map directly, an arrive-by time that has already passed is not sent, and the time picker follows your phone's 12- or 24-hour setting.
- **A way to check the API key from inside the app:** Settings → About now shows whether a TriMet API key is configured, so the "API key not configured" message points at something you can actually look at.

## What's New in v4.18.8

- **No more ghost navigation:** opening the app from a departure alert or widget tap no longer jumps back to that stop after Android recreates the app in the background.
- **No duplicate screens:** rapid double taps on a stop or on Find Nearby open a single screen instead of stacking two.
- **Deep links:** other apps and automation tools can open a stop's live arrivals directly with a `pdxbus://arrivals/<stopId>` link.
- **Tablets keep their place:** on wide screens, the arrivals detail pane restores its selected stop after the app is recreated.
- **Trip Planner works again:** finding trips between two stops no longer shows a bogus "temporarily unavailable" message caused by the XML parser asking Android's DOM factory for an unsupported feature.

## What's New in v4.18.7

- **Better offline transit coverage:** the app can cache the standard GTFS network,
  route shapes, and protobuf vehicle positions in private storage, refresh the
  cache on a controlled schedule, and continue reading the last valid feed offline.
- **More reliable route and trip data:** an empty route response now shows an empty list instead of a load failure, malformed coordinates are ignored, and saved Trip Planner points survive recreation without unsafe state casts.
- **Safer background lists:** widget departures and detours stay scoped to their stop and line, duplicate rows cannot collide in widget rendering, and legacy favorite ordering remains stable.
- **Trip details at a glance:** arrival rows can show live trip progress, delays, passed or canceled stops, drop-off-only stops, and scheduled fallbacks when live estimates are unavailable.

## What's New in v4.18.6

- **Steadier live boards:** an empty stop no longer shows another stop's buses, duplicate arrival rows stay collapsed to one entry, and countdowns keep flipping exactly on the minute including in picture-in-picture.
- **Tidier background refresh:** widgets and departure alerts keep fetching all stops in one request with a little extra headroom so busy stops do not crowd out quiet ones.
- **Clearer color settings:** every color option in Settings now says what it changes — the accent source explains it recolors buttons, sliders, switches, and the selected tab, vibrancy describes its saturation boost, the bottom-bar pill and each transit badge say where they appear and what happens when unset, and card outlines and map styles name the surfaces they affect.
- **Fix: silence FlowPreview and unnecessary safe-call warnings in release build.**

## What's New in v4.18.5

- **Favorites, your order:** long-press and drag favorite stops into any order, and remove one with a confirmation plus a chance to undo.
- **Recent stops you can tidy:** save a recent stop to favorites with one tap, remove single entries, or clear the whole history with a confirmation — favorites are never affected.
- **A friendlier first launch:** new installs get a one-time welcome explaining favorites, nearby stops, and live bus tracking, and empty Favorites and Recents screens now offer direct shortcuts to browse routes or find nearby stops.

## What's New in v4.18.4

- **Tracked buses glide on the stop map:** the bus you're following now eases smoothly to each new live position instead of snapping, while every other bus still updates instantly. Turning on your device's "Remove animations" setting keeps the instant updates.
- **Countdowns flip exactly on the minute:** arrival countdowns now re-align to the clock, so "8 min" becomes "7 min" right on time instead of up to half a minute late.
- **Calmer stop-list taps:** tapping a stop keeps its gentle press feedback but no longer plays a second bounce mid-navigation.
- **Settings icon steps aside:** while you're in Settings, its navigation icon hides so the bar shows only the destinations you can go to.
- **Fixed:** switching which bus you follow no longer streaks the marker across the map, countdowns refresh the moment you return to the app, and background workers fetch all stops in one request instead of one per stop.

## What's New in v4.18.3

- **Accent swatches announce themselves:** in Settings → Colors, screen readers now say each curated swatch's name (TriMet blue, Transit orange, …), and the active one is announced as "Selected".
- **Trip Planner errors show their cause:** when a trip request fails because you're offline (or an API key isn't configured), the planner now displays the reason instead of quietly showing nothing.
- **Stop search is faster and safer on relaunch:** the stop database behind search and the Trip Planner is now shared across the app and written atomically, so it isn't rebuilt on every screen (first search after opening the app is noticeably quicker) and an interrupted write can't corrupt it.

## What's New in v4.18.2

- **Settings sections explain themselves:** each settings submenu now opens with a short description of what it controls under its title — Appearance, Colors, Display, Cards, Maps, and Arrivals each say what you can change there, so the menu reads clearly even before you dive into the options.

- **Settings, organised into submenus:** Settings now opens to a menu of categories — Appearance, Colors, Display, Cards, Maps, Arrivals, Departure alerts, Widget, About, and Open source licenses — each its own screen, so the long scrolling list is gone. Every category row shows your current setting at a glance (for example, the theme under Appearance, or the refresh cadence under Arrivals), and tapping back returns to the menu. Inside each submenu all options are shown directly — no hidden dropdown cards — and user-facing text uses American spellings ("colors").
- **Fixed: settings content no longer sits under the status bar.** Previously the top of the Settings screen drew beneath the status bar (most visible on the new submenu headers); the whole screen now clears it, and opening a submenu always starts at its top.

- **Your device's "Remove animations" setting is now honored:** when it's on, the app keeps quick fade transitions but drops sliding screen changes, bouncing springs, list cascades, and the shimmer sweep — and countdown flips swap straight to the new time.
- **Calmer, snappier motion:** the bottom navigation labels fade in without re-flowing the bar, arriving-bus countdowns flip faster and out of sync with each other, alert pills and the nav pill appear more subtly, and button press feedback is gentler.

## What's New in v4.18.0

- **Pick your colour:** a new "Colours" section in Settings replaces the old dynamic-colour toggle. From here you can keep following your wallpaper or switch to a custom accent colour — choose one of eight curated swatches or design your own with a full colour wheel (hue, saturation, value, and opacity). Light and dark modes each get a palette from your choice.
- **Vibrancy control:** dial the saturation of the whole colour scheme up or down with three presets — Muted for calm, desaturated tones, Default for the standard look, and Vibrant for punchier colours.
- **Pure-black dark mode:** an AMOLED option turns dark-mode backgrounds true black, for deeper contrast and kinder battery life on OLED screens.
- **Bottom bar accent:** the selected icon in the bottom navigation pill (and its little label chip) can take on any colour you like; otherwise it keeps following the theme.
- **Per-line colours:** the bus, MAX/rail, streetcar, and WES badges throughout the app — stop lists, arrivals, and the trip map — can each be set to your own colour, instead of always following the theme's palette.
- **Widgets match:** the home-screen widget now follows those same choices — your accent colour, vibrancy, and AMOLED rendering apply to it too, alongside its own light/dark/auto option.
- **Compact lists:** a new Displays setting switches stop lists, arrivals, and route lists from roomy "Comfortable" rows to a tighter "Compact" layout that fits more on screen.
- **Text size override:** the same Display section adds an in-app text-size setting (Smaller / Default / Larger) that scales text on top of the system font size, without changing spacing.
- **Tunable arrivals refresh:** the arrivals screen can silently re-fetch every 15 or 30 seconds, every minute, or every two minutes — balance freshness against battery as you like.
- **Motion, your way:** a new motion preset in Settings chooses how the interface animates — Expressive keeps the lively springs with a gentle bounce, Balanced firms them up without overshoot, and Subtle calms everything down for a quieter, reserved feel.
- **Map styles:** the trip-planner map and the stop map can use a different basemap — Streets (the default), a high-contrast Bright look, a quiet Light-grey map, or Always dark. Light maps switch to a dark basemap in dark mode automatically; "Always dark" stays dark everywhere.
- **Arrivals rows, trimmed:** three new switches let you hide the scheduled clock time under each arrival, the coloured route badge on the left, or the on-time/early/late detail under the countdown — handy when you only want the countdown.
- **Fixed:** choosing a refresh cadence in Settings (15 s / 30 s / 1 min / 2 min) once made the Arrivals screen crash on open when cadence was saved as an integer but read as text; the cadence is now stored and read consistently.

## What's New in v4.17.0

- **Wide screens get two panes:** on tablets and in landscape, the app switches to a two-pane layout with a navigation rail — lists sit alongside detail content, so favorites and arrivals can be seen at a glance.
- **Denser lists on wide screens:** when the window is wide enough, favorites, recent stops, stop search results, and the route browser flow into two tidy columns instead of one stretched list.
- **New typography:** the interface now uses Bricolage Grotesque, a self-hosted open-source font family, giving headings and route lists a crisper, friendlier look.
- **Trip Planner map follows the streets:** bus and streetcar legs now trace the real route and stop sequence between your pickup and drop-off points instead of a straight line. MAX legs keep their route lines.
- **Cards and pills, consistent:** card outlines, fill, and corner radius now apply uniformly to cards, pills, and badges throughout the app, matching your Card outline and corner-radius settings.
- **New to arrivals:** the first time you open arrivals, a one-time tip explains that tapping a bus line opens its live tracking map — tap a row and you'll see the bus move on the map; tap it again to close.

## What's New in v4.16.0

- **Español (Spanish):** the whole app is now translated into Spanish — favorites, arrivals, route browser, nearby stops, the Trip Planner (including its new options), home-screen widget, and Settings — following your device's language automatically. English remains the default.
- **Departure alerts (opt-in):** get a notification when the next bus, train, or MAX at a stop you choose is about to leave. Turn "Departure alerts" on in Settings, pick the favorite stops to monitor, and choose to be pinged 5, 10, or 15 minutes before departure. Alerts pause overnight (11 PM–5 AM), and each departure notifies you once. Everything is off by default.
- **Offline stop search:** the latest stop list is cached on-device, so looking up a stop keeps working without a connection (e.g., in a tunnel or on airplane mode). Stops refresh more often while online, and the cached copy is only ever replaced by a newer, complete network list.
- **Trip Planner options:** customize how trips are planned — travel by all modes, buses, or MAX & trains only; cap the walking distance (0.1–0.9 mi); and choose how many route options to compare (1–6). Choices are remembered across launches.
- **The Wear OS companion is discontinued:** the dedicated watch app and its "Next departure" tile are no longer developed or shipped. Existing watch installs keep the last published version, which will not receive further updates. The phone app is unaffected.
- **Fixed:** the Trip Planner stopped working whenever TriMet answered — Android's XML parser rejected a security-hardening flag, so every itinerary request failed with "Trip Planner is temporarily unavailable" even though the service responded correctly. Plans now load as before. The Trip Planner also now tells real TriMet outages apart from connectivity hiccups — a dropped network shows "Can't reach TriMet right now" and retries once, reserving "temporarily unavailable" for genuine server trouble.

### Dependencies

- **Toolchain:** Android Gradle Plugin bumped 9.3.1 → 9.4.0 and the Compose compiler plugin 2.4.10 → 2.4.20 (Gradle wrapper stays on 9.7.1).
- **Libraries:** Compose BOM 2026.08.00 → 2026.09.00, Material 3 to 1.5.0-alpha28, Navigation Compose 2.9.8 → 2.10.1, the home-screen widget libraries (Glance) to 1.2.0, and the map engine unified on 13.6.1 across phone and planner.

## What's New in v4.15.2

- **Settings, reorganized:** card outlines, outline colour, and corner radius now live in their own collapsible "Cards" section (arrow to expand/collapse, like the Show-all rows on Arrivals). Widget settings are grouped into one section sitting right below Arrivals, and the About section moved to the bottom.

## What's New in v4.15.1

- Stop search no longer re-downloads the entire transit network on every keystroke.
- Alert pills on arrival rows have a larger touch target for accessibility.
- Fixed several cases where a cancelled refresh could leave stale state on screen.
- Bottom navigation tabs now announce their selected state to screen readers.
- Wear clean-up dialog and settings now use the correct Control components for screen readers.

## What's New in v4.15.0

### Home-screen widget, smarter
- **Rank the arrivals:** the widget now fetches every stop's arrivals at once (in parallel) and retries briefly when the network wavers, so rows fill in faster and stale "refreshing" states shrink.
- **Spot disruptions on the widget:** alerts from TriMet that touch a stop's line appear as a compact detour pill beneath that stop's departures.
- **See the type at a glance:** each row's badge now follows its transit type (bus, MAX, WES, streetcar) and you can hide badges entirely.
- **Canceled and delayed arrivals self-identify:** a row marks "Canceled" or "Delayed" arrivals instead of showing a misleading countdown.
- **Tap a row, land on that stop:** tapping any stop on the widget opens that stop's live arrivals screen in the app, so you can follow the bus on the map.
- **Control density and volume:** each widget's new Display and Limit settings toggle the route badge, detour alerts, and arrival-status markers, cap how many stops show (1–12), and filter to specific route numbers.

### Content glides under the navigation bar
- **Scrolls behind, edge to edge:** the app's bottom navigation now floats over the content, so every list glides smoothly up and behind the navigation pill instead of stopping at a hard bar — in Home, Stops, Arrivals, Settings, and the Trip Planner.
- **Widget setup screen under the system bars:** the widget's settings screen now draws edge-to-edge with a floating, translucent action bar, and its title sits comfortably below the status bar instead of crowding it.

## What's New in v4.14.1

### Cards, your way
- **Card outlines you can switch on or off:** every card across the app gets a crisp 1px outline you can enable or disable from Settings, giving screens a modern, defined-edge look instead of floating grey panels.
- **Pick any outline colour you like:** the outline defaults to a subtle tone that follows your light/dark/color theme, but an "Outline colour" picker lets you choose any colour with a simple hue/saturation/luminance/opacity slider dialog.
- **Tune how rounded things are:** a corner-radius slider (0–28 dp, default 16 dp) controls the rounding of every card and surface — cards, the search bar, bottom navigation, countdown and detour pills, and transit badges — so you can go fully square for a crisp look or extra round for a softer one, applied live across Home, Stops, Arrivals, Settings, and the Trip Planner.

## Privacy & compliance

- **Privacy policy link in Settings:** the About card now includes a "Privacy Policy" row that opens the full policy, and the policy itself now documents the home-screen widget's periodic background refresh of arrival data.
- **Trademark attribution:** the About card on phone and watch, plus the README and privacy policy, now carry TriMet's required trademark attribution line for the "TriMet" and "TransitTracker" marks.

## What's New in v4.13.0

### Home-screen widget, your way
- **Bigger bus-tracking map:** the live map that follows a bus on the arrivals screen is now taller, showing more of the surrounding streets so you can see the vehicle coming.
- **Configure each widget on your home screen:** long-pressing a "Next arrivals" widget now opens a dedicated settings screen where you choose exactly which of your favorite stops it shows and how many of their arrivals — 1, 2, or 3.
- **Put your stops in your own order:** favorite stops on the widget can be dragged into whatever order you like, and that order is saved per widget.
- **Countdown or clock:** each widget shows either the familiar minutes-to-arrival countdown or the actual clock time of the arrival, whichever you prefer.
- **Theme it independently:** the widget can follow your system theme or be locked to light or dark, independent of the app.
- **Compact or detailed rows:** a compact mode squeezes more arrivals into the same space when you want glance-ability over detail.
- **A title that's yours (or none):** give each widget its own label, or hide the title entirely for a cleaner look.
- **Tune how often widgets refresh:** a global setting controls the background refresh frequency (15, 30, 45, or 60 minutes), applied immediately and kept app-wide.

## What's New in v4.12.3

### Expressive motion everywhere
- **Screen transitions that feel alive:** navigating between screens now uses Material 3 Expressive motion springs — the entering screen glides in with a subtle overshoot while the outgoing screen slips away quickly, on both the phone app and the Wear companion (the watch's system swipe/scale navigation is unchanged).
- **Same expressive physics inside screens:** pull-to-refresh, loading/error/empty reloads, favorite toggling, the arrivals countdown roll, collapsible route lists, the search panel, settings, and the trip planner all share the same Material 3 Expressive spring rhythm instead of fixed-duration tweens.
- **Tappable things press with intent:** every pressable card, button, chip, and stop row now dips down and springs back with a slight overshoot as you release.
- **Theme changes melt, not snap:** switching between light, dark, and Material You palettes now animates through the expressive color springs, and the app's Material theme is wired to the Expressive motion scheme so built-in components inherit it too.

## What's New in v4.12.2

### Trip Planner polish
- **The map is accessible to every user:** when picking an endpoint, screen-reader users can now drop the origin or destination pin at the center of the map instead of needing a physical tap, and the map announces which point it's waiting for.
- **Bigger tap targets:** the swap, clear, and cancel buttons on the trip planner now meet the recommended 48 dp touch-target size.
- **Endpoints look like search fields:** the origin and destination rows are now pill-shaped like the app's search bars, with a smooth crossfade when a picked stop replaces the placeholder.
- **Your draft survives a screen flip:** rotating the device (or the OS reclaiming the app) no longer wipes your chosen origin, destination, and departure time.
- **No more late plans overwriting your changes:** editing endpoints or schedule options while a plan is loading cancels the stale request instead of letting it land on top of your new choices.
- **Your results don't vanish when closed:** tapping "Find trips" again reopens the itinerary sheet for the same trip without re-querying TriMet.
- **The planner card can hide:** a collapse button tucks the endpoint and schedule controls away so you can see more of the map, and large font sizes scroll inside the card instead of clipping.
- **A proper Material time picker:** "Arrive by" now uses the Material 3 time picker instead of the older system dialog.
- **Crisper results:** itinerary tabs scroll horizontally so short screens aren't squeezed, and route badges are a touch bigger for legibility.
- **Clearer voice-over on the trip planner:** the endpoint search field, route badges, and the walk icon now announce their meaning to screen reader users instead of appearing unlabeled or vague.

## What's New in v4.12.1

### Drop-off-only arrivals handled everywhere
- **Phone arrivals stay live:** the arrivals screen now silently re-fetches every 30 seconds while open, so a bus flipping to drop-off-only (or canceled/delayed) updates the row and map label without a manual pull-to-refresh. Those rows keep showing "Dropoff Only".
- **Watch skips non-boarding buses:** the watch arrivals list and the "Next departure" countdown tile now skip drop-off-only trips entirely and count down to the next bus you can actually catch.
- **Home-screen widget labels them:** the widget shows "Dropoff Only" in place of the countdown for non-boarding arrivals.

### Reliability, localization & cleanup
- **Trip Planner can no longer crash on identical legs:** duplicate itinerary legs no longer collide on the same list key, so planning a trip can't throw a duplicate-key exception.
- **The watch tile and its background refresh are crash-proof against missing keys:** a blank or expired API key is handled gracefully, and transient fetch failures retry with a bounded limit instead of running forever.
- **One countdown rule everywhere:** "Due" now shows during the final minute on the phone, the home-screen widget, and the watch tile — every countdown rounds down consistently.
- **More accurate routing data:** shuttle-only stops are labeled as buses, and the live vehicle feed's block-ID field is parsed under its correct name again.
- **Repositories used app-wide:** the phone, widget, watch, and watch tile all reach transit, favorites, and recent-stops data through the shared repository layer.
- **Localization-ready text:** every remaining user-facing string — stop-type labels, countdowns, delay text, and widget/watch-tile labels — now lives in standard Android string resources.

## What's New in v4.12.0

### Navigation revamp
- **A sleeker, shorter bottom pill:** the floating navigation bar is now a more compact 40 dp pill with three tabs — Favorites, Recent, and Routes.
- **Settings is always one tap away:** the Settings button now stays in the bar on every screen, including Arrivals, Nearby Stops, and Settings itself, instead of vanishing on sub-screens.
- **Sliding indicator:** the active tab is marked with a filled capsule that glides between tabs as you switch screens.
- **Labels adapt to narrow screens:** tab labels hide automatically on compact-width devices so the bar always fits without crowding.
- **What's Nearby replaced by Trip Planner:** the live nearby map leaves the bottom bar, making room for the new from-A-to-B Trip Planner tab described below.

### Trip Planner
- **Plan trips on a map:** the new Trips tab lets you pick an origin and destination by tapping the map, searching stops by name or ID, or using your current location — then it plans your trip across the TriMet network.
- **Depart now or arrive by:** choose whether to leave immediately or arrive by a time you pick, and compare up to three itinerary options side by side.
- **Routes drawn right on the map:** each itinerary's transit legs and walking segments are drawn over the basemap with mode-colored lines, boarding badges, and stop dots, and the camera frames your whole route automatically.
- **Itinerary details:** every option shows its total time, walk/transit split, number of transfers, "transfer to another line" vs. "stay on board" continuations, and the fare, with per-leg departure times and places.
- **Swap in one tap:** a swap button flips your origin and destination instantly.
- **Indicator tracks swipes in real time:** the capsule follows the screen as you swipe from tab to tab, not just after the swipe settles.
- **Indicator covers the whole tab:** the capsule tracks the label as it springs open, so the highlighted tab's label never sticks out past the highlight, and it appears right away on launch.

### Trip Planner fixes
- **Duration figures were wrong on the Trips tab:** itinerary chips and the walk/transit split read as "0m" even though the plan had real travel times. Trip lengths are now counted in minutes as the data source intends.
- **Walk-only trips no longer show "now" as a scheduled time:** when a plan is purely a walk (no scheduled transit), its header shows a dash instead of pretending you catch a bus at the current time.

## What's New in v4.11.4

### Reliability & error handling
- **Arrivals screen now survives network blips:** if a live-data refresh fails while the screen is open, it shows a clear error message and keeps retrying with a growing wait between attempts, instead of dropping into a broken state during a stretch of bad coverage.
- **Retry buttons on every error screen:** the "Try Again" / "Refresh" actions on the Favorites, Stop lists, What's Nearby, and Nearby Stops screens now reliably restart a failed load, so a hiccup is one tap from resolving.
- **What's Nearby location handling modernized:** your location is resolved through the current Android location services instead of the deprecated callback approach, and permission-denied messages now point you straight to granting access.

### Polish & accessibility
- **Localized navigation labels:** the Favorites, Recent, Routes, and What's Nearby buttons in the bottom bar (and their descriptions for screen readers) are now proper, translatable strings instead of hardcoded text.
- **Consistent descriptions for the back, refresh, and mini-window buttons** so screen readers announce them the same way across screens.
- **All user-facing text is now in standard string resources**, ready for localization into other languages.

## What's New in v4.11.3

### Animation polish
- The open-source licenses section in Settings now expands and collapses with a smooth animated transition instead of a hard cut.

## What's New in v4.11.2

### Signing
- **Debug builds now use the release keystore:** debug and release installs of the app now share the same signing identity, so switching between them no longer requires an uninstall. When release signing credentials aren't set, debug builds gracefully fall back to the default debug key.

## What's New in v4.11.0

### Map cleanup
- **Removed the header bar from the live map on the Arrivals screen:** the stop-name strip and close button are gone, so the map fills its card edge to edge. Tapping the tracked arrival row again still closes the map.
- **The map now follows the tracked bus instead of framing the stop and bus together:** once a bus position arrives the camera stays centered on that vehicle, so its countdown label no longer gets clipped at the top edge and the empty area beyond the line is gone.

### Fixes & polish
- **Routes accordion layout fixed:** the direction list and stop list inside the Routes screen's expanded accordion sub-cards were not wrapped in a `Column`, so items could stack incorrectly. Both sub-cards now lay out properly.
- **Wider nearby stops radius:** the What's Nearby map now searches up to 1,800 ft (~⅓ mile) from your location, up from 1,200 ft — more stops appear without leaving the screen.
- **Theme-aware countdown chip:** the "N min" / "Due" countdown badge on each arrival row now follows the app's light/dark theme instead of using a fixed colour, so it stays legible on both basemaps.

## What's New in v4.10.1

### Map countdown fix
- **Every tracked bus now shows its countdown on the arrivals map:** some buses were appearing as a route badge with no "N min" label above it. This happened when a bus was part of an interlined or night-service block whose reported block route number differed from the line actually serving the stop. Buses on the map are now matched to their own arrival regardless of block routing, so each marker shows the correct time (or "Dropoff Only") — and the wrong line's buses no longer clutter the map either.

## What's New in v4.10.0

### Refresh & map polish
- **Expressive pull-to-refresh:** the Arrivals screen now uses the new Material 3 Expressive loading indicator — the shape-morphing marker that spins up while you pull (Material 3 `1.5.0-alpha27`). It replaces the old circular spinner for a smoother, more distinctive refresh gesture.
- **Snappier live bus tracking:** while you have an arrival row's live map open, the tracked bus positions now refresh every 15 seconds instead of 30, so the buses on the map move noticeably more responsively.

## What's New in v4.9.8

### Animations & visual polish
- **Shimmer loading states:** every list screen (Favorites, Stops, Arrivals, Nearby) and the What's Nearby map now show a translucent skeleton shimmer placeholder instead of a spinner while data loads, giving a smoother feel on slow connections.
- **Animated theme transitions:** switching between System/Light/Dark theme now smoothly animates every M3 colour token (350 ms ease) instead of snapping instantly — the transition is visible across all screens including maps.
- **Me-dot breathing halo:** on the What's Nearby map your current-location dot now pulses its halo ring with a cosine-stepped glow while the screen is visible, making it easier to spot.
- **Sub-card crossfades:** Detour pills, nearby-stop refresh and the arrivals sub-card content all crossfade instead of snapping, and the recent-heading entrance fades in from below.

### Home-screen widget ("Next Arrivals")
- **All-favourites list widget:** add the "Next Arrivals" widget to your home screen to see the two soonest departures for every favourited stop at a glance, with route-number badges and a countdown (due / N min). Tap any row to open the app.
- **Background refresh:** a WorkManager periodic worker keeps the widget snapshot fresh every ~30 minutes and also triggers a refresh when the app comes to the foreground, so the widget stays reasonably current without draining the battery.
- **Dynamic theming:** the widget follows the system light/dark theme automatically via Glance's `DynamicThemeColorProviders`.

## What's New in v4.9.7

### Release & repo polish
- **Map rendering engine updated:** MapLibre GL Native (OpenGL backend) is bumped to the latest 13.6.0 release; maps keep the theme-aware light/dark basemap behavior.
- **Cleaner build:** every recently caught lint finding was fixed outright instead of hidden, and the lint baselines are back to empty — this covers state autoboxing, modifier parameter ordering, and SQLite transactions using the KTX extension.

## What's New in v4.9.6

- **Drop-off-only arrivals are now consistent everywhere:** the arrivals list already labeled drop-off-only buses "Dropoff Only"; the tracked-bus map pin and the Picture-in-Picture countdown now show the same "Dropoff Only" label instead of a misleading minutes countdown.
- **Maps follow the theme:** the Arrivals stop map and the What's Nearby map now switch their basemap between OpenFreeMap's light ("Liberty") and dark ("Dark") styles to match the app's System/Light/Dark theme setting, updating live when the theme or device night mode changes. Stop labels and the tracked-bus countdown gain theme-aware halo colors so they stay legible on the dark basemap.

## What's New in v4.9.5

- **Collapsed navigation pill on sub-screens:** on Arrivals, Nearby Stops and Settings the floating bottom bar now collapses to a single pill branded with that screen's own icon and name (clock for Arrivals, compass pin for Nearby Stops, gear for Settings) instead of the last-viewed main tab, with a dedicated back-arrow button on its left; the Settings gear now appears only on the four main tabs.
  (`app/src/main/java/com/trimettransit/tracker/activities/MainActivity.kt`)
- **Fresher Picture-in-Picture countdowns:** the PiP arrivals window now pulls fresh data every 20 seconds (was 30) and also re-computes "X min" countdowns between refreshes, so times keep rolling over even if a fetch fails.
  (`feature/arrivals/src/main/java/com/trimettransit/tracker/feature/arrivals/ArrivalsScreen.kt`)

### Release & repo polish
- **Smaller release builds:** the blanket keep-all-app-classes R8 rule was removed (OkHttp, MapLibre, Compose and AndroidX ship their own rules), so `minifyEnabled` actually shrinks the release APK/AAB now; Joda-Time keeps retained. Unused bundled icon fonts (Font Awesome 4.7 + Ionicons 2.0.1, ~354 KB of dead assets) were deleted, as was the unused `viewBinding` build flag.
  (`app/proguard-rules.pro`, `app/build.gradle`)
- **Repo cleanup:** internal planning notes (`nav-pill-collapse-plan.md`, `.opencode/plans/…`) are no longer tracked in git; `.opencode/` is ignored.
- **Docs:** README corrections (JDK version, Gradle wrapper version, duplicated architecture row) plus a new Release builds section covering signed APKs and the Play-required AAB. Google Play submission guidance (data-safety answers, listing assets, trademark guardrails) is kept out of the repo and lives locally on the device.

## What's New in v4.9.4

### Trademark & licensing compliance ("PDX Bus Tracker")
- **New app identity:** the app is renamed to **PDX Bus Tracker** (launcher label, About card, Gradle project name, APK filenames). It remains an unofficial tracker for TriMet service; the package/applicationId is unchanged, so updates and local data are unaffected.
- **Original launcher icon:** the official TriMet logo is replaced with original artwork — stylized transit route lines (with interchange dots) over a public-domain USGS aerial image of Portland's downtown riverfront. TriMet trademarks, logos, and map designs are no longer used anywhere in the app's branding. Theme color resources were also given neutral names (`brand_blue`, `brand_orange`); map imagery courtesy USGS National Map (public domain).
- **In-app attribution:** the Settings → About card now states that the app is unofficial and not affiliated with or endorsed by TriMet, and credits TriMet's public Developer API as the data source.
- **Open-source licenses:** added `THIRD-PARTY-NOTICES.md` with every bundled library and full license texts, plus a new expandable "Open source licenses" section in Settings → About listing the libraries in-app.
- **Privacy policy:** added `docs/privacy-policy.md` describing exactly how location is used (on-device lookups + coordinates sent to TriMet's API for nearby-stop searches), what is stored locally, and third-party map tile providers.
- **Location pre-permission explainer:** Nearby Stops and What's Nearby now show a short one-time explanation of why location is used before the Android permission dialog appears.
  (`feature/stops/.../NearbyStopsScreen.kt`, `feature/vehicles/.../WhatsNearbyScreen.kt`)
- **Docs:** README retitled with an accurate trademark/attribution statement and links to the privacy policy and third-party notices.

### Codebase polish & dependency updates
- **Battery:** the Arrivals screen's 30-second countdown recompute loop no longer runs while the app is backgrounded — it pauses with the screen and resumes on return, matching the live-position polling behavior.
  (`feature/arrivals/.../ArrivalsScreen.kt`)
- **Smoother What's Nearby:** the "Location permission is off" banner now fades/slides in and out instead of popping; the Nearby Stops refresh button shows an inline progress spinner while loading.
  (`feature/vehicles/.../WhatsNearbyScreen.kt`, `feature/stops/.../NearbyStopsScreen.kt`)
- **Press feedback everywhere:** the Routes list error-state "Try Again" button now scales on press like every other tappable element.
  (`feature/stops/.../StopListContent.kt`)
- **Under the hood:** shared map-marker bitmap helpers and the Favorites/Recent-Stops loader were deduplicated into common code, all logging unified on Timber, a recent-stops database write is now transactional, dead code and stale comments removed, and misindented blocks reformatted.
  (`common/ui/.../MapBitmaps.kt`, `feature/home/.../StopListLoader.kt`, `component/transit/.../TransitApi.kt`, `component/localdata/.../DatabaseHelper.kt`)

### Build
- AGP `9.3.0` → `9.3.1`, MapLibre `13.5.0` → `13.5.1`. All other dependencies verified current (Compose BOM 2026.08.00, Kotlin 2.4.10, OkHttp 5.5.0, Coroutines 1.11.0, material3 1.4.0, navigation 2.9.8).

### What's Nearby map: stop dots render again & reliable tap-to-open
- **Stop markers are back on the map:** the ringed stop dots (and their labels) had silently disappeared from the What's Nearby map — the layer requested an `Open Sans Regular` font stack, but the OpenFreeMap Liberty basemap only hosts Noto font stacks, so glyph loading failed and MapLibre refused to place any symbol in the layer. The label now uses `Noto Sans Regular`, which the style actually serves, so stop dots render everywhere again.
  (`feature/vehicles/.../WhatsNearbyScreen.kt`)
- **Bigger nearby radius:** the What's Nearby search area and map circle grew from 800 ft to 1200 ft, so stops up to a quarter-mile away now show up.
  (`feature/vehicles/.../WhatsNearbyScreen.kt`)
- **Tapping a stop dot is forgiving:** taps were matched against a single pixel, so a finger landing even slightly off a small dot silently missed and just panned the map. Tap matching now queries a ~24dp square around your fingertip and opens the arrivals of the nearest stop dot in range.
  (`feature/vehicles/.../WhatsNearbyScreen.kt`)

## What's New in v4.9.3

### Bottom bar polish on the Arrivals screen
- **The pill nav no longer vanishes while scrolling arrivals:** the bottom bar used to auto-hide as you scrolled the list down and slide back when you scrolled up; it now stays put at all times. The now-unused scroll-hide effect was removed from `common/ui`.
  (`feature/arrivals/.../ArrivalsScreen.kt`, `common/ui/.../NavState.kt`)
- **Compact nav bar on Arrivals:** whenever you're on the Arrivals screen the bottom pill shrinks by 4dp in height (48dp → 44dp per item) and springs back to full size everywhere else, freeing a little extra room for the arrival list without hiding anything.
  (`app/.../MainActivity.kt`)

## What's New in v4.9.2

### Per-line alerts on arrival cards
- Alerts are now per-line: a pill-shaped `errorContainer` warning button (icon-only, `RoundedCornerShape(50)`) appears **next to the countdown** on each arrival card when that route has an active detour. Tap it to open a dialog filtered to that line's detours. The global floating alerts button/strip at the top of the list is removed.
  (`feature/arrivals/.../ArrivalsScreen.kt`)

### Bug fixes
- **Alerts pills actually appear now:** the detour parser read a `"routes"` array from the TriMet V2 response, but the API ships detour routes under `"route"` (singular) — so every detour parsed with an empty route list and no card ever showed its alert pill, even with 6 alerts active. The parser now reads `"route"` first and falls back to `"routes"`.
  (`component/transit/.../TransitApi.kt`)
- **"Show all arrivals" works with the route filter:** the expand button used to appear only when more than 5 arrivals survived the "only show selected route" filter — but live data shows most multi-route stops cap out around 4–5 arrivals per line within 30 minutes (e.g. Rose Quarter: 15 arrivals split 5/5/5 across Blue/Green/Red), so the button was missing almost everywhere while other routes' arrivals stayed invisible. The button now appears whenever anything is hidden — more of your route beyond the first 5 **or** other routes under the filter — counts everything it will reveal, and tapping it deliberately lifts the filter to show all upcoming arrivals for every route at the stop (each row keeps its own per-line alert pill); "Show fewer" collapses back to the filtered top 5.
  (`feature/arrivals/.../ArrivalsScreen.kt`)
- **Duplicate arrivals can't crash the list:** identical arrival rows (same trip/route/schedule/block/vehicle — possible with detoured trips) would throw a LazyColumn duplicate-key exception on load or expand; arrivals are now deduplicated on fetch via a shared `arrivalKey`.
  (`feature/arrivals/.../ArrivalsScreen.kt`)

### Build
- AGP pinned to `9.3.0` (wrapper 9.7.1 satisfies AGP 9.3's Gradle ≥ 9.5 requirement). An earlier session misdiagnosed a transient classpath-resolution hang as "9.3.1 does not exist" and downgraded toward 9.0.0; 9.3.x is available on Google Maven and stays.
  (`build.gradle`)

## What's New in v4.9.1

### Bug fixes & code-quality pass
- **Build fixed:** the v4.9.0 merge left unresolved conflict markers in `app/build.gradle` (release signing) and `MainActivity.kt` (What's Nearby page wiring) that broke Gradle configuration and compilation. Both are resolved (HEAD side kept), and the README conflict is cleaned up too.
- **Rail routes show as rail again:** Yellow/Orange MAX (190/290), WES (203), the streetcar lines (193–195), and the Vintage Trolley (196) were drawn with bus badges, bus icons, and bus colors. All MAX lines, streetcar, and WES now get their correct badge letter, icon, and color everywhere (arrival rows, map markers, legends, route list). A stop served by a shuttle bus no longer masks a real rail type behind the generic "Z" type.
- **Stop names with spaces survive navigation:** stop names were URL-encoded with `URLEncoder` (spaces become `+`, which Navigation never decodes), so "SW 6th & Washington" arrived at Arrivals as "SW+6th+&+Washington" in the title, PiP header, map card, and saved favorites. Names are now encoded with `Uri.encode`.
- **Arrivals countdowns tick in the foreground:** the "8 min" badges no longer sit frozen until you refresh — the list recomputes every 30 seconds, so "Due" appears on its own.
- **Arrivals refresh can't show stale data:** a slow older response can no longer overwrite a newer pull-to-refresh; the in-flight fetch is cancelled first. Also: "Show all arrivals" now works for stops served by a single route with more than 5 arrivals, and no longer bypasses the "only show selected route" setting.
- **Delay labels are honest:** a bus 1:59 late was shown as "On time" (integer truncation); delays are now rounded so "1 min late"/"1 min early" can actually appear.
- **Map fixes:** tapping the map card and closing it within a second no longer risks touching a destroyed map (deferred camera fits are dropped once the view detaches); vehicles with missing coordinates (0,0 — the Gulf of Guinea) are filtered out of markers and camera fits on both maps.
- **What's Nearby refresh keeps last-known stops:** a failed refresh no longer blanks every stop marker (vehicles already kept stale data; stops now do too), and a tap that misses every stop dot no longer opens a bogus arrivals screen for stop #0.
- **Bottom pill scroll behavior fixed:** the Arrivals pill auto-hide was inverted (it appeared while scrolling down and hid while scrolling up); it now hides on scroll-down and returns on scroll-up, and no longer flickers at list-item boundaries.
- **Location handling:** the Nearby Stops screen no longer leaks a live GPS listener on every successful refresh (battery drain) and a cancelled refresh no longer kills the newer load's spinner; What's Nearby survives permission revocation between check and call.
- **Search polish:** typing no longer re-downloads the full stop list per keystroke, offline search shows "No connection." instead of "No stops found.", and stale results are cleared while the new query is computing.
- **Misc:** stop cards no longer stay permanently enlarged after the first tap; an arrival exactly one week out now shows its day name (previously omitted for same-weekday-next-week); directions/stops fetch failures in the Routes accordion now offer a Try Again button; Settings can't be pushed twice by a fast double-tap; a favorite saved before the stop's coordinates resolve is fetched on the spot instead of being parked at 0,0; overlapping resume loads on Favorites/Recent are deduped.

## What's New in v4.9.0

### Stop search moves to the Home screen
- The standalone Search screen (top-pager page 3) and its `feature:search` module are gone. Search is now a search field pinned at the top of the Home screen — typing a query opens a floating results dropdown over the Favorites/Recent tabs, with loading / connection-error / "No stops found." states; tapping a result navigates to arrivals and clears the query. All stops lazy-load on the first keystroke instead of on screen open. This also kills the old screen's bug: the M3 `DockedSearchBar` expanded over the screen with an empty panel, so results showed through behind the scrim on the background — nothing expands anymore.
- The bottom pill drops its Search item: Home / Routes / What's Nearby, and the top-level pager shrinks from 4 to 3 pages.
  (`feature/home/.../HomeSearchBar.kt`, new; `feature/home/.../HomeScreen.kt`; `app/.../activities/MainActivity.kt`; `feature/search/` deleted; `settings.gradle`, `app/build.gradle`)

### Bottom pill stays put everywhere but Arrivals
- The scroll auto-hide is now Arrivals-only: the pill no longer slides away while scrolling through the Home lists, Routes, Nearby Stops, or Settings. The `ScrollState` variant of `AutoHideBottomBarEffect` was removed; the `LazyListState` variant remains in use solely on the Arrivals screen.
  (`common/ui/.../components/ScrollHideEffect.kt`; `common/ui/.../NavState.kt`; `feature/home/HomeStopListScreen.kt`, `feature/settings/SettingsScreen.kt`, `feature/stops/StopListContent.kt` + `NearbyStopsScreen.kt`)

### Favorites and Recent are separate screens
- The Favorites/Recent tabs inside the Home screen are gone. They're now two top-level screens of their own: Favorites (with the stop-search field pinned on top, as before) and Recent Stops (a bold "Recent Stops" title header above the list, matching the What's Nearby screen's layout). The inner 2-page home pager (`homePagerState`) and the Home tab-swap in the pill are removed.
- The bottom pill no longer morphs between a Home item and Favorites/Recent tab items depending on which page you're on — it's now a fixed 4-item bar: Favorites / Recent / Routes / What's Nearby.
  (`feature/home/.../FavoritesScreen.kt`, new; `feature/home/.../RecentStopsScreen.kt`, new; `feature/home/.../HomeScreen.kt` deleted; `app/.../activities/MainActivity.kt`)

## What's New in v4.8.2

### Alerts are a dialog now
- The detours "Alerts (N)" card that expanded inline at the top of the arrivals list is gone. Alerts are now a small round button — warning icon in error-container colors, with a count badge straddling the circle's top-right edge like a notification badge — right-aligned at the top of the arrivals list; tapping it opens a standard dialog listing every detour description, with a Close button. (The icon is a vector drawable rendered via `painterResource` — the material `Icons.Default.Warning` glyph did not render on some devices.)
- As you scroll, the button itself is the strip: one pinned element continuously morphs between the 40dp round button and a 4dp full-width red bar at the top of the list — size, offset, and color interpolate with the scroll progress while the icon and badge shrink and fade away. The collapsed bar stays fully visible for the rest of the scroll and freely overlaps the arrival cards as they pass beneath it; it is purely decorative (not tappable). Scroll back up and the button stretches out of the bar again.
  (`feature/arrivals/.../ArrivalsScreen.kt`)

## What's New in v4.8.1

### Bug fixes & cleanup
- **Lint baselines cleared:** every one of the 38 baselined lint issues across all 12 modules is fixed — all `lint-baseline.xml` files are now empty and the full CI gate (`clean test lint assembleDebug`) passes with no warnings.
- **Pictures-in-picture:** pressing Home (or swiping away) while on the Arrivals screen now auto-enters PiP with the countdown still visible; the PiP entry animation zooms from the mini-window button itself. The manual button still works.
  (`app/.../activities/MainActivity.kt`)
- **State correctness:** lat/lng, tracking IDs, and the alerts-bar alpha now use primitive state (`mutableDoubleStateOf`/`mutableIntStateOf`/`mutableFloatStateOf`) instead of boxed `mutableStateOf`, and the location age in What's Nearby uses `mutableLongStateOf` — no autoboxing churn on every recomposition.
  (`common/ui/.../NavState.kt`; `feature/arrivals/ArrivalsScreen.kt`; `feature/vehicles/WhatsNearbyScreen.kt`)
- **Logging:** migrated the last two `android.util.Log` calls to Timber (5.0.1), now planted in `TrimetTransitTracker.onCreate` when debuggable; `TAG` constants are gone.
  (`app/.../TrimetTransitTracker.kt`; `feature/arrivals/ArrivalsScreen.kt`)
- **Modernized APIs:** `Bitmap.createBitmap` → core-ktx `createBitmap` (×3); `Configuration.screenWidthDp` → `LocalWindowInfo.current.containerSize` for the bottom-pill label hide threshold (same 400dp behavior); dead pre-minSdk-31 `SDK_INT` branches removed; the map's touch-consumer now calls `performClick()` (accessibility).
  (`feature/arrivals/ArrivalsScreen.kt`; `app/.../activities/MainActivity.kt`; `common/ui/.../theme/Theme.kt`; `common/utils/.../ConnectionUtils.kt`)
- **Manifest & resources:** removed the redundant activity label and `enableOnBackInvokedCallback`; added `android:dataExtractionRules` (backup/transfer stay disabled, matching `allowBackup="false"`); merged `mipmap-anydpi-v26` into `mipmap-anydpi` (minSdk 31 makes the qualifier dead); deleted the unused `trimet_blue_dark` color; declared `ACCESS_NETWORK_STATE` in `common:utils` so the offline check is permission-visible at the module level.
  (`app/.../AndroidManifest.xml`, `app/src/main/res/`; `common/utils/.../AndroidManifest.xml`)
- **Dependencies:** Gradle wrapper 9.5.0 → 9.7.0, appcompat 1.7.0 → 1.8.0, core 1.15.0 → 1.19.0 (feature/home), Timber 5.0.1 added; release builds now also shrink resources (`shrinkResources true`).
  (`gradle/wrapper/`; `app/build.gradle`, `feature/home/build.gradle`, `feature/arrivals/build.gradle`)
- **Conventions:** `rememberOnResume` renamed to `RememberOnResume` (Compose naming rule); `LoadingState`/`StopMapCard`/`ArrivalItem` modifier params moved first; the arrivals list's odd indentation fixed.
  (`common/ui/.../components/AutoRefreshEffect.kt`, `StateComponents.kt`; `feature/arrivals/ArrivalsScreen.kt`, `feature/home/HomeScreen.kt`, `feature/stops/NearbyStopsScreen.kt`, `feature/vehicles/WhatsNearbyScreen.kt`)

## What's New in v4.8.0

### Auto-hiding bottom bar
- The bottom pill now slides away while you scroll down through arrivals, stop lists, search results, and settings, and slides back in as soon as you scroll up — more room for content with no extra taps. A new `AutoHideBottomBarEffect` watches scroll offsets (a `LazyListState` variant for lists, a `ScrollState` variant for Settings) and writes `NavState.bottomBarVisible`, which the outer scaffold animates into the pill's slide/fade. The bar always stays put in picture-in-picture, and resets to visible whenever you change screens.
  (`common/ui/.../components/ScrollHideEffect.kt`, new; `common/ui/.../NavState.kt`; `app/.../activities/MainActivity.kt`; `feature/arrivals/ArrivalsScreen.kt`, `feature/home/HomeStopListScreen.kt`, `feature/stops/StopListContent.kt` + `NearbyStopsScreen.kt`, `feature/search/SearchStopsScreen.kt`, `feature/settings/SettingsScreen.kt`)

### Bottom pill: FAB gone, Back button on Settings
- The standalone Settings FAB is removed entirely — Settings is opened from the pill's trailing button on every screen, and while the Settings screen is open that same trailing button becomes a Back button. The Settings top bar is gone, so Settings now navigates like every other screen.
- Tapping a pill item or a Home tab now always returns to the top-level pager first (popping the nav stack back to `"home"` if needed) before switching pages.
  (`app/.../activities/MainActivity.kt`)

### Dependency updates
- Compose BOM 2024.12.01 → 2026.08.00, material3 1.4.0-alpha12 → 1.4.0 (stable), navigation-compose 2.8.5 → 2.9.8, activity-compose 1.9.3 → 1.13.0, core/core-ktx 1.15.0 → 1.19.0, material 1.12.0 → 1.14.0, MapLibre OpenGL 13.4.1 → 13.5.0, okhttp 4.12.0 → 5.5.0, coroutines-android 1.7.3 → 1.11.0, android.joda 2.12.1 → 2.14.2.1, Compose compiler plugin 2.2.10 → 2.4.10.
  (per-module `build.gradle`; root `build.gradle`)

### Settings: real version number
- The About card's version string is now read live from `PackageManager` instead of a hardcoded `BuildConfig.VERSION_NAME` that had frozen at 4.6.5 — it can no longer drift from the installed APK (the settings module's `buildConfig` feature was removed).
  (`feature/settings/SettingsScreen.kt`; `feature/settings/build.gradle`)

### Official TriMet logo icon
- The launcher icon is now TriMet's official brand mark — an orange (`#E0651F`) disc with the three white strokes of the "T" swirl logo — adapted from the public-domain `TriMet logo 2.svg` (the same logo trimet.org uses). The old white bus glyph on dark blue is gone. The strokes are exact copies of the official vector's bezier paths, so the icon matches the brand mark pixel-for-pixel; the monochrome layer still reuses them for themed icons.
  (`app/src/main/res/values/colors.xml`; `ic_launcher_background.xml` / `ic_launcher_foreground.xml`)

### Housekeeping
- The TriMet base route URL is resolved once via `stringResource` instead of per-composable `context.getString` calls in Search and the Stops screens.
  (`feature/search/SearchStopsScreen.kt`; `feature/stops/StopsScreen.kt`, `StopsRouteList.kt`)

## What's New in v4.7.0

### Floating navigation pill
- The bottom navigation bar is now a Material 3 Expressive floating pill (material3 1.4.0-alpha12 `HorizontalFloatingToolbar`) that hovers above the system navigation bar, using the vibrant expressive color tokens — primaryContainer pill, surfaceContainer pop-out for the selected item, tertiaryContainer action button — so it follows the app's dynamic color scheme in light and dark.
- The FAB moved into the pill as its trailing button: a plain Settings button that opens the Settings screen directly (no expanding menu).
- Home's Favorites/Recent tabs moved into the pill: on Home, the pill's first slot becomes the two tab buttons.
  (`app/.../activities/MainActivity.kt`)

### Swipe between top-level screens
- Home, Routes, What's Nearby, and Search stops are now pages of one swipeable pager — swipe left/right to move between the main screens. The pill highlights the current screen and tapping a pill item animates the pager; system back walks back to Home before leaving the app.
- Settings moved off the nav bar into the FAB, opening as its own screen with a back button.
- Swipes keep their context: Home swipes its Favorites/Recent tabs, the map pans on What's Nearby, and Routes/Search swipe between screens.
- Pressing Home in the pill from any other screen always opens the Favorites tab.
  (`app/.../activities/MainActivity.kt`)

### Routes accordion
- The Routes screen's three tabs (Routes / Directions / Stops) are gone. Tapping a route now expands its directions inline under the row — the same expand-and-fade pattern as the arrivals map card — and tapping a direction expands its stops; tap again to collapse.
- The expanded drill-down survives swiping to another screen and back, and returns from Arrivals intact.
  (`feature/stops/StopsScreen.kt`, `StopsRouteList.kt`; `AnimatedTabRow.kt` removed)

### QR scanning removed
- QR code scanning is gone: the CameraX + ML Kit camera scanner (`QRCameraActivity`), the loading/security screen (`feature/qr` module), the `qr2.it` network-security domain, and the CAMERA permission were all removed, along with the repo's only unit test. The FAB is now a plain Settings button.
  (`feature/qr` deleted; `app/.../activities/MainActivity.kt`, `AndroidManifest.xml`, `network_security_config.xml`)

### Dead code cleanup
- Removed the unused `TransitApi.fetchAlerts` function and its `base_alerts_url` string (detours already come through `fetchArrivals`), the empty `values/integers.xml`, and five empty drawable density folders left over from the old PNG launcher icons.
  (`component/transit/.../TransitApi.kt`, `component/transit/.../res/values/strings.xml`; `app/src/main/res/`)

## What's New in v4.6.5

### New app icon
- The launcher icon is now an adaptive icon: a white bus glyph on the dark TriMet blue (`#005A91`), with a monochrome variant for themed icons. The old static PNG icons are gone.
  (`app/src/main/res/mipmap-anydpi-v26/ic_launcher.xml`, new `ic_launcher_background.xml` / `ic_launcher_foreground.xml`; old `drawable-*/ic_launcher.png` removed)

### Better "What's Nearby" map
- Stop markers now show the stop name as a label right on the map, styled to stay readable over any tile background.
- Nearby stop markers are larger (44dp) with a dark outline ring and a bigger white center dot, so they stand out on light and dark map backgrounds alike.
- The map's search radius around you is wider — 800 ft instead of 500 ft — so more nearby transit appears.
  (`feature/vehicles/WhatsNearbyScreen.kt`)

## What's New in v4.6.1

### Smoother animations
- Press feedback on cards, tabs, buttons, and icon buttons is now softer — the shared `pressScale` spring uses a gentler stiffness, so press/release feel smoother everywhere.
- Screen navigation now springs in (velocity-matched slide + fade) instead of a linear tween, so arriving screens ease to rest naturally.
- The FAB menu rows (Scan QR code / Search stops) animate with the same standardized fade + slide timing as the FAB, bottom bar, and top bar.
- Home → Arrivals and Routes → Arrivals navigation is a hair shorter (300ms vs 350ms) with a snappier slide-in, so tapping a stop gets you to arrivals faster.
  (`common/ui/.../components/Animations.kt`; `app/.../activities/MainActivity.kt`)

### Zoom on tap
- Tapping a favorite or recent stop on Home, or a stop on the Routes screen, now zooms the card in slightly before the Arrivals screen slides in — a quick 200ms scale-up that makes the selection feel direct.
  (`common/ui/.../components/StopListItem.kt`, new `zoomOnTap` option; `feature/home/HomeStopListScreen.kt`; `feature/stops/StopsStopList.kt`)

### Animations where there were none
- The arrivals countdown ("5 min" → "4 min") now crossfades on each refresh instead of snapping.
- The Settings radio icons animate their highlight color when switching theme options (System / Light / Dark).
  (`feature/arrivals/ArrivalsScreen.kt`; `feature/settings/SettingsScreen.kt`)

## What's New in v4.5.0

### New "What's Nearby" map
- Rewrote the old Vehicles screen into a live interactive MapLibre map of nearby buses, MAX trains, and streetcars on OpenFreeMap vector tiles (no API key required). Shows each vehicle with a transit-type badge, nearby stops, and your location, auto-frames the vehicles, and refreshes when the app returns to the foreground. Requests location permission on first use and prefers a fresh GPS fix, falling back to the last known location.
  (`feature/vehicles/WhatsNearbyScreen.kt`, new; `VehiclePositionsScreen.kt` removed)

### Bottom navigation
- Replaced the hamburger navigation drawer with a Material 3 bottom navigation bar: Home, Routes, What's Nearby, Settings. The top bar (with back button) now appears only on Search, Nearby Stops, and Arrivals screens and animates in with fade + slide transitions, along with the FAB.
  (`app/.../activities/MainActivity.kt`; `DrawerContent.kt` removed)

### Search & Nearby Stops
- Stop search and nearby-stops states (loading / error / empty / content) now crossfade instead of popping.
- "Nearby stops" requests a fresh high-accuracy location fix with a 10-second timeout before falling back to the last known location.
  (`feature/search/SearchStopsScreen.kt`; `feature/stops/NearbyStopsScreen.kt`; new `TransitApi.fetchSearchStops`)

### QR scanning
- Scanning now shows a clear "Could not start camera" message when the camera can't start, and invalid stop IDs are rejected before any network call.
- Stop details loaded after a scan now include route and transit-type info.
  (`feature/qr/QRScannerCameraScreen.kt`; `feature/qr/QRLoadingScreen.kt`; `TransitApi.fetchStopById`)

### Theme & appearance
- Changing the theme (System / Light / Dark) in Settings now applies immediately — no app restart needed.
- Corrected error-container colors in the light and dark color schemes.
  (`app/.../activities/MainActivity.kt` theme pref listener; `common/ui/.../theme/Color.kt`)

### Scrolling & polish
- Smoother fling scrolling that hands leftover velocity to pull-to-refresh instead of swallowing the gesture.
- Home favorites/recent lists now show an error state if loading fails, instead of silently appearing empty.
- Arrivals detours button and loading states animate smoothly.
  (`common/ui/.../components/SmoothFlingBehavior.kt`; `feature/home/HomeScreen.kt`; `feature/arrivals/ArrivalsScreen.kt`)

### Security & stability
- HTTPS is re-verified after any redirect so a redirect to `http://` can never silently downgrade API data in transit.
- Added QR-security unit tests; arrivals/vehicle/detour models cleaned up (`isQueryError` removed, mutable collections, `heading` renamed `bearing`).
  (`component/transit/.../JSONParser.kt`; `feature/qr/src/test/.../SecurityUtilsTest.java`)
