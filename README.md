# NEXUS GAME BOOSTER
Native Android Kotlin + Jetpack Compose starter.

- Application ID: `com.nexus.gamebooster`
- Minimum Android: 10 (API 29)
- Compile/Target SDK: 35
- JDK: 17
- Root access: not required

## Build
Open the folder in Android Studio, install Android SDK Platform 35, sync Gradle, then run:
`./gradlew assembleDebug`

APK: `app/build/outputs/apk/debug/app-debug.apk`

## Included
Cute cyber dashboard, battery percentage and temperature snapshot, network type, launchable app list, basic floating overlay prototype.

## Important
This is a starter foundation and has not been compiled or device-tested in this environment. Ordinary non-root apps cannot force CPU/GPU clocks, bypass thermal controls, guarantee lower ping, or reliably read every game's FPS. The HUD is a prototype; production work should add a persistent foreground-service notification, draggable overlay, lifecycle-aware live monitoring, tests and device QA.


## Build APK automatically with GitHub Actions

1. Create a new GitHub repository (for example `NEXUS-GAME-BOOSTER`).
2. Upload all files and folders from this project ZIP to the repository root.
   Make sure `.github/workflows/android-apk.yml` is included.
3. Commit/push the files to `main` (or `master`).
4. Open the repository's **Actions** tab.
5. Select **Build NEXUS GAME BOOSTER APK** and open the latest run.
6. Wait for the build job to finish successfully.
7. In the run's **Artifacts** section, download `nexus-game-booster-debug-apk`.
8. Extract the downloaded artifact ZIP; it contains `app-debug.apk`.

The workflow also supports manual builds:
**Actions → Build NEXUS GAME BOOSTER APK → Run workflow**.

Every successful build uploads a debug APK artifact for 14 days. This is a debug/test APK, not a Play Store release-signed APK. Do not publish it as a production release. A later release workflow should use a protected signing key stored in GitHub Actions secrets.
