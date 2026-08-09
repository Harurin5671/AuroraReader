# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Manifesto — read this first

`AURORA_MANIFEST.md` is the project's own single source of truth and is written as direct instructions to any AI agent working here. It links out to segmented docs in `.aurora/docs/`:

- `.aurora/docs/TECH_STACK.md` — dependency versions and the budget rule (see below).
- `.aurora/docs/ARCHITECTURE.md` — package map and per-component inspirations.
- `.aurora/docs/PROGRESS.md` — current phase and roadmap (Phases 0–10).
- `.aurora/docs/VOICE_RESEARCH.md` — cross-lingual (JP→ES) TTS research for later phases.
- `.aurora/docs/DECISION_LOG.md` — why each major dependency/pattern was chosen.

Golden rules from the manifest that apply to every change:
- **Zero budget:** only open-source or permanently-free tooling (e.g. Android TTS, Piper, Kokoro, Chatterbox, XTTS-v2). Never introduce a paid API (ElevenLabs paid tier, Google Cloud TTS paid, AWS Polly, Azure TTS).
- **Respect the current phase:** don't implement future-phase features (see PROGRESS.md) unless explicitly asked.
- **Integrate, don't invent:** follow the existing Clean Architecture layering and patterns rather than introducing new ones.
- **KMP-ready:** the `domain/` package must stay pure Kotlin with zero Android dependencies, since the architecture is meant to support a future iOS/Desktop migration via Kotlin Multiplatform.
- **Don't mark roadmap items as completed** in `.aurora/docs/PROGRESS.md` without explicit user confirmation.
- Code/comments in the codebase are written in Spanish by convention (see existing KDoc); communicate with the user in the language they use.

## Build, run, test

Standard Gradle wrapper commands from the repo root (single module: `:app`):

```bash
./gradlew assembleDebug          # build debug APK
./gradlew installDebug           # build and install on connected device/emulator
./gradlew test                   # run all JVM unit tests (app/src/test)
./gradlew testDebugUnitTest      # unit tests for the debug variant
./gradlew connectedAndroidTest   # instrumented tests (app/src/androidTest), needs a device/emulator
./gradlew lint                   # Android Lint
./gradlew clean
```

To run a single JVM test class/method:

```bash
./gradlew test --tests "com.crowns.app.aurorareader.ExampleUnitTest"
./gradlew test --tests "com.crowns.app.aurorareader.ExampleUnitTest.methodName"
```

There is no detekt/ktlint config in the repo — Android Lint is the only static check wired up.

Build uses KSP (not KAPT) for both Hilt and Room annotation processing — if adding new DI/Room codegen, wire it through `ksp(...)`, not `kapt(...)`.

## Architecture

Single-module Android app (`:app`), package root `com.crowns.app.aurorareader`, following Clean Architecture with three layers plus a `feature/` UI layer:

```
core/common/     AppLogger, Resource (sealed success/error/loading wrapper used across layers)
core/di/         Hilt modules: AppModule, DatabaseModule, RepositoryModule, EpubModule
core/navigation/ AuroraNavHost (Navigation 3 NavDisplay), AuroraNavKey (sealed NavKey routes)
domain/model/    Book, Chapter, Character, ReadingProgress, VoiceProfile — pure Kotlin, no Android imports
domain/repository/  Repository interfaces (contracts only)
domain/usecase/  One class per business operation (GetBooksUseCase, OpenBookUseCase, SaveProgressUseCase)
domain/parser/   EpubParser interface (domain-side contract for EPUB parsing)
data/database/   Room 3 (androidx.room3, KMP-flavored) entities + DAOs; schemas exported to app/schemas/
data/repository/ Repository implementations + mapper/ (Entity <-> Domain conversion lives here only)
data/epub/       EpubParserImpl, wraps epub4kmp's EpubReader over an Android Uri via Okio
feature/library/ FUNCTIONAL — real Room-backed data, cover storage, FAB-driven EPUB import
feature/reader/  Mocked placeholder (Phase 3 target — chapter extraction/pagination not implemented yet)
feature/settings/ Mocked placeholder
```

Key conventions to preserve when extending this code:

- **Domain purity:** nothing under `domain/` may import `android.*`. `EpubParser` is defined in `domain/parser/` as an interface returning a domain-level `ParsedMetadata`; the Android/Uri-aware implementation lives in `data/epub/EpubParserImpl.kt` and is bound via Hilt (`core/di/EpubModule.kt`).
- **Mapping happens only in `data/`:** entity↔domain conversion is centralized in `data/repository/mapper/` (e.g. `BookMapper.kt`); repositories consume mappers, ViewModels/use cases never see entities.
- **Navigation 3, not Navigation-Compose:** routes are the sealed `AuroraNavKey` (`Library`, `Reader(bookId)`, `Settings`), pushed/popped via a `NavBackStack` (`backStack.add(...)` / `backStack.removeAt(...)`) inside `AuroraNavHost`, not via string routes or a `NavController`.
- **DI is Hilt with KSP**, one `@Module` per concern in `core/di/` (`@InstallIn(SingletonComponent::class)`), using `@Binds` for interface→impl bindings (see `EpubModule`) and `@Provides` for framework types (see `DatabaseModule`/`AppModule`).
- **ViewModels expose a single `StateFlow<XState>`** built from an immutable state data class in `feature/<name>/state/` (see `LibraryState` + `LibraryViewModel`), fed by use cases via `.onEach { }.launchIn(viewModelScope)`, wrapped in `Resource` for loading/success/error.
- **Room is `androidx.room3`** (the KMP-ready fork), configured via the `room3 { schemaDirectory(...) }` DSL in `app/build.gradle.kts`; exported schemas live in `app/schemas/` and are checked in — bump the entity version and keep the old schema JSON when changing table shape.
- Cover images extracted during EPUB import are written to app-internal storage (`filesDir/covers/<bookId>.jpg`) by `BookRepositoryImpl`, not persisted as a blob in Room.

When picking an implementation approach for a new feature (reader engine, TTS, character detection, sync), check `.aurora/docs/ARCHITECTURE.md`'s "Inspirations by Component" table first — the manifesto expects prior art (Myne, Episteme, Auris, Calliope, TTS-Story) to be reviewed before writing new logic from scratch.
