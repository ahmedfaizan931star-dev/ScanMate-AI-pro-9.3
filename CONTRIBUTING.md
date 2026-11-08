# Contributing to ScanMate AI Pro

Thanks for helping! ScanMate AI Pro is open source (MIT) and welcomes contributions.

## Ways to help
- Report bugs or suggest features (use the issue templates)
- Improve docs, add screenshots, translate strings
- Add tests, fix lint warnings, improve performance
- Review pull requests

## Quick start
1. Fork the repo and create a branch: `git checkout -b feat/my-change`
2. Build: `./gradlew :app:assembleDebug` (JDK 21, Android SDK 35)
3. Make your change, keeping PRs small and focused
4. Run the checks:
   ```bash
   ./gradlew ktlintCheck :app:lintDebug :app:testDebugUnitTest :app:assembleDebug
   ```
   No local setup? Open the PR and let GitHub Actions run them.
5. Open a pull request using the template

## Project rules
- Keep the app **offline-first**; network features must be optional and opt-in.
- Do not remove existing scanner, OCR, QR, vault, export, widget or settings features without discussion.
- Keep public function names stable unless a migration is unavoidable.
- Use Kotlin coroutines, StateFlow/SharedFlow, Hilt, Room and DataStore.
- Do file I/O on `Dispatchers.IO`; share files only through `FileProvider`.
- Never log API keys, vault metadata, OCR text or user file paths. Use `SafeLogger` (debug-only).
- Room schema change? Bump the DB version and add an explicit migration.

## UI standards
- Material 3 components, 48dp minimum touch targets, content descriptions on interactive controls
- Check light/dark mode and portrait/landscape

## Security standards
- Vault code must use Android Keystore AES-256-GCM
- Sensitive screens apply `FLAG_SECURE`
- New network clients need an explicit TLS policy and no cleartext
- Found a vulnerability? Do **not** open a public issue; see [SECURITY.md](SECURITY.md)

## Commit style
Short, imperative subject lines (`Fix crash on empty OCR result`). Conventional prefixes
(`feat:`, `fix:`, `docs:`, `test:`, `chore:`) are welcome.

## Licensing of contributions
By submitting a contribution you agree it is licensed under the project's [MIT License](LICENSE).
Do not submit code you do not have the right to share.
