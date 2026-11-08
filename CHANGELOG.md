# Changelog

All notable changes to this project are documented here.
Format based on [Keep a Changelog](https://keepachangelog.com/).

## [Unreleased]
- Project is now fully open source under the MIT License.
- Rewrote README, CONTRIBUTING, CODE_OF_CONDUCT; added SECURITY, PRIVACY, LICENSE, docs index, issue and PR templates.

## [1.6.3]
- Compile fixes: `SafeLogger` import in `QrScannerScreen`, `getWorkInfoByIdFlow` import in `DocumentDetailViewModel`, `work-runtime-ktx` dependency.

## [1.6.0] — Security, UX, CI, and Export Upgrade
- Debug-only `SafeLogger`; removed direct release log output paths.
- `FLAG_SECURE` on vault/settings screens.
- Versioned binary AES-256-GCM vault envelope (legacy vault read support kept); StrongBox attempt with Keystore fallback.
- Settings security audit card.
- WorkManager OCR worker foundation.
- ZIP `manifest.json` generation.
- Material You dynamic color and design tokens.
- Repository/use-case layer scaffolding.
- LeakCanary (debug), Jacoco, JUnit5/MockK/Turbine, ktlint.

## [1.0.0] — Production Readiness Baseline
- Play Store readiness docs and release workflow structure.
- Target/compile SDK 35, FileProvider sharing, adaptive icon, SplashScreen theme.
- CI: lint, tests, builds, signature verification, artifacts.
