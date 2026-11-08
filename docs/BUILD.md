# Build Guide

## Requirements
JDK 21, Android SDK 35, Gradle wrapper included (`./gradlew`).

## Local
```bash
chmod +x ./gradlew
./gradlew :app:assembleDebug
./gradlew ktlintCheck :app:lintDebug :app:testDebugUnitTest
```
Outputs: `app/build/outputs/apk/debug/`, `.../release/`, `.../bundle/release/`.

## GitHub Actions (no local setup)
The workflow `.github/workflows/android-build.yml` runs on push/PR to `main` and manually
(`workflow_dispatch`). It builds the debug APK, then release APK and AAB, and uploads all as
artifacts. If signing secrets are present it signs and verifies the release APK; otherwise it
produces unsigned artifacts.

Secrets (optional): `ANDROID_KEYSTORE_BASE64` (or `SIGNING_KEY`), `KEY_STORE_PASSWORD`,
`KEY_ALIAS`, `KEY_PASSWORD`.

## Google Colab
Use `colab-build.ipynb` or `scripts/colab-build.sh`. Override SDK if needed:
`./gradlew assembleDebug -PSCANMATE_COMPILE_SDK=36 -PSCANMATE_TARGET_SDK=36`

## Troubleshooting
- `gradlew: Permission denied` → `chmod +x gradlew`
- Wrapper JAR problems → `scripts/doctor.sh`, or regenerate with `gradle wrapper --gradle-version 8.9`
- Kotlin compile error → open the exact file/line from the CI log and fix imports/APIs
- Room migration error → bump DB version and add an explicit migration
- Out of memory → `org.gradle.jvmargs` in `gradle.properties`; use CI on small machines
