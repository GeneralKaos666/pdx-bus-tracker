<!--
Keep the change focused: one topic per pull request.
Security fixes go through SECURITY.md, not a public pull request.
-->

## What changed

<!-- What the change does, in plain language. -->

## Why

<!-- The problem it solves. Link the issue: Closes #123 -->

## How it was checked

<!--
List the commands you ran and their result, for example:
- ./gradlew clean test lint assembleDebug --stacktrace — passed
- Manually verified arrivals on a Pixel 8, Android 15
-->

## Checklist

- [ ] The full gate passes: `./gradlew clean test lint assembleDebug --stacktrace`
- [ ] `CHANGELOG.md` has a plain-language entry (user-visible changes only)
- [ ] New user-facing strings are in `values/` and `values-es/`
- [ ] New dependencies are listed in `THIRD-PARTY-NOTICES.md` and the in-app licenses list
- [ ] No secrets, keys, keystores, or machine paths are included
- [ ] No TriMet logo, TriMet-derived artwork, or TriMet system map is included
- [ ] Module dependencies still point downward (`app` → `feature/*` → `component/*` → `common/*`)

## Screenshots

<!-- Before/after images or a short recording for UI changes. Delete this section if not applicable. -->
