# Security Policy

## Supported versions

PDX Bus Tracker is an Android app distributed through Google Play.

| Version | Supported |
|---|---|
| Latest Google Play release | Yes |
| `master` branch | Yes |
| Older releases | No — update to the current release |

## Reporting a vulnerability

Do not open a public issue, pull request, or discussion for a security problem.

Report it privately through GitHub's private vulnerability reporting:

1. Open the repository's **Security** tab.
2. Choose **Report a vulnerability**.
3. Describe the problem, the affected version, and the steps to reproduce it.

Direct link: <https://github.com/GeneralKaos666/pdx-bus-tracker/security/advisories/new>

If GitHub reporting is unavailable, email **xkiller1177@gmail.com** with the same
details and put `PDX Bus Tracker security` in the subject.

Please include:

- Affected version or commit, Android version, and device model
- Steps to reproduce, or a proof of concept
- Impact you believe the issue has
- Any suggested fix, if you have one

Never include a live TriMet API key, signing key, or Play service-account
credential in a report. If you found a credential exposed in the repository, say
where it is and do not copy it into the report.

## Scope

In scope:

- The Android app: `app`, `feature/*`, `component/*`, `common/*`
- The TriMet API client, its JSON and XML parsing, and the trip planner URL builder
- Deep link handling (`pdxbus://arrivals/{stopId}`) and intent handling
- Local storage of favorites and recent stops
- The GitHub Actions workflows and dependency configuration in this repository

Out of scope:

- Vulnerabilities in TriMet's own services and data, and in the public TriMet API
  (report those to TriMet)
- Vulnerabilities in Android, Jetpack, MapLibre, OkHttp, or other upstream
  dependencies — report them upstream; tell us only if this app misuses them in a
  way that creates a new issue
- Findings that need a rooted device, a modified app build, or a malicious app with
  device-administrator privileges, unless they expose data that the app itself
  should have protected
- Reports produced only by an automated scanner without a demonstrated impact

## What we do

- We acknowledge a report as soon as we can, usually within a week. This is a
  volunteer project, so there is no service-level guarantee.
- We confirm or reject the issue, agree a fix and a disclosure date with you, and
  credit you in the release notes if you want credit.
- We ask for 90 days before public disclosure, or less if a fix and a release are
  ready sooner.
- There is no bug bounty and no payment for reports.

## Handling of secrets

The app needs a TriMet API key at build time. That key is supplied through a Gradle
property or environment variable and is never committed. Release signing keys and
Play credentials are likewise kept off the repository. Secret scanning runs in CI
as a backstop, and a report that a credential was committed is treated as a
vulnerability.
