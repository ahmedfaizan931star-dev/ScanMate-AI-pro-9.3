# ScanMate AI Pro

[![Android CI](https://github.com/ahmedfaizan931star-dev/ScanMate-AI-pro-9.3/actions/workflows/android-build.yml/badge.svg)](https://github.com/ahmedfaizan931star-dev/ScanMate-AI-pro-9.3/actions/workflows/android-build.yml)
[![License: MIT](https://img.shields.io/badge/License-MIT-green.svg)](LICENSE)
![Platform: Android 8.0+](https://img.shields.io/badge/Android-8.0%2B-3DDC84)
![Kotlin](https://img.shields.io/badge/Kotlin-Jetpack%20Compose-7F52FF)

**ScanMate AI Pro** is a free and open-source, offline-first Android document scanner.
Scan, clean up, OCR, sign, encrypt and export documents. Everything works on-device with no
account and no backend. AI features are optional and use *your own* Gemini API key.

> Built with Kotlin, Jetpack Compose, Material 3, CameraX, Room, ML Kit, and an
> Android Keystore (AES-256-GCM) encrypted vault.

## Features

**Scanning and editing**
- Multi-page scanning with CameraX: manual capture, auto-edge capture, flash, gallery import, batch sessions
- Live edge overlay with animated guide brackets
- Page editor: crop, perspective correction, rotate, filters, watermark, signature, duplicate, delete, reorder

**OCR and export**
- English OCR (ML Kit) with post-processing, reading-order cleanup and searchable text storage
- PDF export: A4 / Letter / Auto size, compression options, searchable text layer, password protection
- DOCX and TXT export of OCR text
- ZIP backup with a `manifest.json` describing the files

**Tools**
- QR / barcode scanner and QR generator (text, URL, Wi-Fi, contact, email, SMS, phone)
- Signature tool, PDF tools, file manager, OCR translate screen
- Home-screen widgets: quick scan, recent document, AI action

**Security and privacy**
- Encrypted local vault: BiometricPrompt + AES-256-GCM with Android Keystore (StrongBox attempted, with fallback)
- `FLAG_SECURE` on sensitive screens (vault, settings)
- Release logging disabled: all logging goes through a debug-only `SafeLogger`
- Settings security audit card (biometric, encryption, vault count, last unlock)

**Optional AI**
- Gemini workspace that only runs if *you* add an API key and press a button
- Without a key, AI features show friendly fallbacks; the core app is fully offline

## Screenshots

Screenshots are not yet in the repo. Contributions welcome. Place them in `docs/screenshots/`
(`home.png`, `scanner.png`, `editor.png`, `export.png`, `vault.png`) and list them here.

## Tech stack

| Area | Library |
| --- | --- |
| UI | Jetpack Compose, Material 3 (dynamic color), Navigation Compose |
| DI / data | Hilt, Room, DataStore Preferences |
| Camera / ML | CameraX, ML Kit Text Recognition and Barcode Scanning, ZXing |
| PDF | PdfBox-Android |
| Background | WorkManager (OCR jobs) |
| Network (optional AI) | Retrofit, OkHttp, Moshi (certificate pinning field in `BuildConfig`) |
| Security | Android Keystore, AndroidX Biometric, security-crypto |
| Quality | ktlint, Jacoco, JUnit 4/5, MockK, Turbine, Robolectric, LeakCanary (debug) |
| CI | GitHub Actions |

Exact versions live in [`gradle/libs.versions.toml`](gradle/libs.versions.toml).
Target: `minSdk 26`, `compileSdk`/`targetSdk 35`.

## Project structure

```
app/src/main/java/com/synthbyte/scanmate/
├── core/        SafeLogger, result types
├── data/        Room database, DAOs, settings, repository impl
├── di/          Hilt modules
├── domain/      Gemini API service/models, repository interfaces, use cases
├── security/    Security audit
├── ui/          Screens, components, navigation, theme, view models
├── utils/       OCR, PDF/DOCX export, image processing, vault crypto, QR parsing
├── widgets/     Home-screen widgets
└── workers/     Background OCR workers
docs/            Build guide, QA checklists, release notes
scripts/         Helper scripts (doctor, Colab build, release verification)
```

## Getting started

### Requirements
- JDK 21
- Android SDK 35 (Android Studio Ladybug or newer recommended)

### Build a debug APK

```bash
git clone https://github.com/ahmedfaizan931star-dev/ScanMate-AI-pro-9.3.git
cd ScanMate-AI-pro-9.3
chmod +x ./gradlew
./gradlew :app:assembleDebug
```

Output: `app/build/outputs/apk/debug/`

### Run checks (same as CI expects before a PR)

```bash
./gradlew ktlintCheck :app:lintDebug :app:testDebugUnitTest :app:assembleDebug
```

Low-RAM machine? Push to GitHub and let **GitHub Actions** build it, or use
[`colab-build.ipynb`](colab-build.ipynb). See the [build guide](docs/BUILD.md).

### Signed release build

Create `keystore.properties` in the repo root (never commit it; it is git-ignored):

```properties
storeFile=keystore/scanmate-release.jks
storePassword=YOUR_STORE_PASSWORD
keyAlias=scanmate-key
keyPassword=YOUR_KEY_PASSWORD
```

```bash
./gradlew :app:assembleRelease :app:bundleRelease
```

Fork users: generate **your own** keystore. The project's signing key is not, and will
never be, part of this repository.

### GitHub Actions signing (optional)

Add repository secrets: `ANDROID_KEYSTORE_BASE64` (or legacy `SIGNING_KEY`),
`KEY_STORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`. Without them, the workflow still builds
the debug APK and unsigned release artifacts.

## Privacy

Scans, OCR text, exports, QR history and vault files stay on your device unless you share
them. No login, no analytics, no custom backend. See [PRIVACY.md](PRIVACY.md) and
[SECURITY.md](SECURITY.md).

## Contributing

Contributions of all sizes are welcome: bug reports, docs, translations, tests, features.
Start with [CONTRIBUTING.md](CONTRIBUTING.md) and look for issues labelled
`good first issue`. Please follow the [Code of Conduct](CODE_OF_CONDUCT.md).

## Roadmap ideas

- Screenshots and a Play Store / F-Droid listing
- More OCR languages
- More unit and UI tests (coverage report via Jacoco)
- Localized UI strings

Open an issue to discuss or pick any of these up.

## License

[MIT](LICENSE). You may use, modify and redistribute this code, including commercially,
as long as the license notice is kept. Third-party libraries keep their own licenses.
