# Contributing to PDX Bus Tracker

Thanks for helping. This project is an unofficial, community-built Android app for
TriMet real-time transit data. It is not affiliated with, sponsored by, or endorsed
by TriMet. Please keep that framing intact in code, screenshots, and store text:
TriMet's name is used only to describe the data source, and TriMet's logos and
artwork are never used.

## Before you start

- **Bugs and requests:** open an issue with the bug report or feature request
  template. Include the app version, Android version, and device model.
- **Security problems:** do not open a public issue. Follow
  [SECURITY.md](SECURITY.md).
- **Accessibility barriers:** open an issue with the accessibility template. State
  what you used (TalkBack, large font size, reduced motion, a specific color theme)
  and what you expected to hear or see.
- **Translations:** Spanish (`values-es`) is the only non-English locale today. New
  user-facing strings need an entry in `strings.xml` under both `values/` and
  `values-es/`.

Small fixes can go straight to a pull request. Larger changes, new features, and
anything that touches the module layout should start as an issue so the approach
can be agreed before code is written.

## Development setup

- JDK 21 and Android SDK platform 37.2, plus `minSdk` 31 for running the app.
- Build with the repository wrapper, not a system Gradle.
- The TriMet API key is optional for compiling. Real-time data needs a free key
  from [developer.trimet.org](https://developer.trimet.org/appid/registration/).
  Pass it as `-PTRIMET_API_KEY=...` or export `TRIMET_API_KEY`.
- Never commit a key, keystore, signing password, or `local.properties`. Machine
  specific values belong in your own Gradle properties file or environment.

## Build and checks

```sh
# Debug APK
./gradlew assembleDebug

# Canonical gate: unit tests, lint, debug build
./gradlew clean test lint assembleDebug --stacktrace
```

Run the full gate before you open a pull request. A change that only builds is not
ready.

## Code conventions

- **Module layers are one-way:** `app` → `feature/*` → `component/*` → `common/*`.
  No `feature` depends on another `feature`, and no module depends on `app`.
- **No ViewModels, no DI framework, no Room.** Screens hold state with
  `remember`/`mutableStateOf` and call suspend repository functions directly.
- **Keep API and database access behind the repository interfaces** in
  `common/model`. UI code does not call the TriMet client or the SQLite helper.
- **Versions are hardcoded** in each module's `build.gradle.kts`; there is no
  version catalog. Reuse the versions already in use instead of introducing new
  ones.
- **Lint must pass.** Every module sets `abortOnError = true` with a module-local
  `lint-baseline.xml`. Add baseline entries only with a reason in the pull request.
- **Third-party licenses:** a new dependency needs an entry in
  `THIRD-PARTY-NOTICES.md` and in the in-app licenses list (Settings → About).
- **Changelog:** user-visible changes get a plain-language line in `CHANGELOG.md`.
  Describe the change; do not list file paths.
- **Original artwork only.** Do not add TriMet logos, TriMet-derived vector paths,
  or TriMet's system maps. New icons and maps must be original or clearly licensed.

## Pull requests

- Keep the change focused. One topic per pull request.
- Use Conventional Commits for the title and the commits (`fix:`, `feat:`,
  `build(deps):`, `ci:`, `docs:` …).
- Say what you changed and why, link the issue it closes, and note anything you
  could not test.
- Include a screenshot or a short screen recording for UI changes, and say what
  device or emulator you used.
- Expect review comments on accessibility, the module boundaries, and string
  localization; those are the areas where regressions are cheapest to prevent.

By contributing, you agree that your contribution is licensed under the MIT
License in [LICENSE](LICENSE).
