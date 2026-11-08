# Architecture

Single-module Android app (`:app`), package `com.synthbyte.scanmate`.

- **UI** (`ui/`): Compose screens, navigation (`Routes.kt`), Material 3 theme, view models exposing StateFlow.
- **Domain** (`domain/`): repository interfaces, small use cases (delete, rename, reorder, search), Gemini API models/service.
- **Data** (`data/`): Room (`AppDatabase`, `DocDao`, entities), DataStore settings, repository implementation.
- **Utils** (`utils/`): OCR (ML Kit + post-processing), image processing, PDF/DOCX exporters, vault encryption, QR parsing.
- **Workers** (`workers/`): WorkManager OCR jobs.
- **Security** (`security/`, `core/SafeLogger`): audit card data, debug-only logging.
- **DI** (`di/`): Hilt modules.

Principles: offline-first, no hidden network calls, file I/O off the main thread, files shared only via FileProvider.
