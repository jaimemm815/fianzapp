# FianzApp — post-feedback verification report

Date: 2 December 2026. Scope: individual candidate changes for A8 and visual identity. This is supplementary documentation, not the signed release or an Android test certificate.

## Checks actually performed by the assistant

- Reviewed the teacher's three-page feedback and selected public source files from `main`. The current exact commit SHA was not recovered. The marked commit was `3704531`.
- Compared the 32 original prompt bodies against the rewritten log: all 32 match verbatim.
- Compiled the new pure Kotlin `CameraPermission.kt` with the available standalone Kotlin compiler and ran a separate executable smoke harness. Output: `PASS: 8 permission state combinations (standalone Kotlin, not Android)`. This checks the resolver only, not Android permission callbacks, recreation, CameraX or the six new JUnit tests under Gradle.
- Checked XML syntax, resource names and the proposed adaptive icon references. This is not Android resource compilation.
- Calculated contrast ratios for the selected explicit theme pairs (see below). This does not establish accessibility of the entire application.
- Checked the local edit script syntax and its replacement logic on synthetic source fragments. A complete checkout was not available, so integration was not run.

## Environment and limitations

The supplied ZIP contained documentation, not the repository. Public source was accessible through GitHub web pages, but Git clone and direct file download to the build environment failed. Java 21 and standalone Kotlin were available; Android SDK environment variables were absent, and no usable Gradle command or complete checkout was available. No Android APK, AAB, Gradle unit test run, instrumented test run, Firebase test or emulator run was performed. The teacher's 31 passing tests refer to the marked version only.

## Build and regression checks — run on Mac

From the repository root in Terminal, after applying the candidate and reviewing `git diff`:

```bash
./gradlew :app:assembleDebug :app:testDebugUnitTest
./gradlew :app:connectedDebugAndroidTest
./gradlew :app:bundleRelease
```

The second command requires a running compatible emulator or connected device; if no instrumentation tests are present, record that fact. The final command creates a release bundle but does not prove it has the required release signature. Use Android Studio's Build > Generate Signed App Bundle or APK > Android App Bundle with the group's existing release key held by its authorized owner. Do not copy the keystore or password into GitHub. Debug APK: `app/build/outputs/apk/debug/`; unit-test report: `app/build/reports/tests/testDebugUnitTest/index.html`; release bundle: `app/build/outputs/bundle/release/` (signed wizard output location can differ).

## Manual acceptance matrix — all pending

| Check | Procedure | Expected result |
|---|---|---|
| First request | Fresh app permission state; open a room's camera | System camera request appears, not at app startup |
| Denial and rotation | Deny; rotate portrait to landscape and back | Denial explanation or Settings action, never an indefinite spinner |
| Retry | Tap request-again action if offered | System prompt appears when Android permits it |
| Permanent denial | Deny until Android no longer offers the request; rotate | Settings action remains available |
| Grant from settings | Open application settings, grant camera, return | Preview appears; capture is possible |
| Granted rotation | Grant, rotate, take an item photo | Preview resumes and saved photo appears in original room and phase |
| Revocation | Revoke camera in system settings, return/reopen | App re-evaluates permission, no false GRANTED state |
| Location denied | Deny location only and take photo | Photo is saved without position |
| Damage photo | Add damage with note, choose phase, capture | Note/phase match original room; back navigation correct |
| Photo sharing | Share saved photo; exercise missing handler if possible | Content URI works or existing error message appears |
| A5 | Open checklist, storage and balcony item without hint | Empty and null cases handled; retry remains available |
| A7 | Test month end, missing key date and notification action | Date unchanged; reminders respect settings; notification icon legible |
| A6 | With authorized test accounts, open previously shared report | Tenant/landlord existing behavior unchanged; join limitation remains |
| Theme | Toggle light/dark and wallpaper colors; inspect Home, Room, Deadline, camera and report | Consistent navy/teal, readable badges, no wallpaper-derived palette |
| Signature | Draw, clear, sign, rotate and view a read-only report | Signature behavior unchanged; ink legible in both modes |
| Launcher | Reinstall or refresh launcher; inspect normal, round and themed icons | House/check fits masks; notification silhouette readable |

## Record actual results before committing

For each test record date/time, device/API, result, observed behavior and evidence (screenshot, Gradle output, or test report). Add actual commit hashes to MB-33 only after committing. Record any rejected or manually corrected changes. No tests above are marked passed until performed.

## Calculated contrast (selected explicit color pairs)

| Pair | Ratio |
|---|---:|
| Light primary | 13.17:1 |
| Light secondary | 6.42:1 |
| Light primary container | 11.46:1 |
| Light surface | 14.53:1 |
| Light surface variant | 6.49:1 |
| Light error | 6.46:1 |
| Light tertiary | 6.01:1 |
| Light inverse | 10.96:1 |
| Light home icon | 5.23:1 |
| Dark primary | 7.66:1 |
| Dark secondary | 7.79:1 |
| Dark primary container | 7.88:1 |
| Dark surface | 13.01:1 |
| Dark surface variant | 6.91:1 |
| Dark error | 7.72:1 |
| Dark tertiary | 7.32:1 |
| Dark inverse | 10.55:1 |
| Dark home icon | 5.57:1 |

## Supplementary development plan

`docs/development-prompts.md` contains 22 proposed development requests in Spanish. Acceptance targets are not executed tests. This documentation update does not alter the Kotlin candidates or their verification status.
