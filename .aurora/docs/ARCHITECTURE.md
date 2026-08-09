# Project Architecture / Arquitectura del Proyecto

## [EN] English Version

### 🏗 Principles
- **Clean Architecture:** Strict separation between Domain, Data, and Feature.
- **Domain Purity:** No Android dependencies in `domain/`. KMP safe.
- **Data Mappers:** Entity <-> Domain conversion happens in the Data layer.
- **Navigation 3:** State-driven navigation with persistent back stack.

### 📁 Package Map
- **`core/common/`**: `AppLogger.kt`, `Resource.kt` (Sealed result handler).
- **`core/di/`**: `AppModule.kt`, `DatabaseModule.kt`, `RepositoryModule.kt`, `EpubModule.kt`.
- **`core/navigation/`**: `AuroraNavHost.kt`, `AuroraNavKey.kt`.
- **`domain/model/`**: `Book`, `Chapter`, `Character`, `ReadingProgress`, `VoiceProfile`.
- **`domain/repository/`**: Interfaces defining data contracts.
- **`domain/usecase/`**: Individual business operations.
- **`data/database/`**: Room 3.0.1 implementation (Entities, DAOs).
- **`data/repository/`**: Repository implementations + Mappers.
- **`data/epub/`**: `EpubParserImpl` based on `epub4kmp`.
- **`feature/library/`**: **FUNCTIONAL** — Real data, covers, FAB import.
- **`feature/reader/`**: Mocked (Phase 3 target).
- **`feature/settings/`**: Mocked.

### 💡 Inspirations by Component
- **Library/Import:** Myne, Episteme.
- **Reader Engine:** Episteme, Myne.
- **TTS Pipeline:** Auris (Full pipeline reference).
- **Character Detection:** Auris, TTS-Story.
- **Sync:** Calliope (SMIL + Zero Drift).

---

## [ES] Versión Español

### 🏗 Principios
- **Arquitectura Limpia:** Separación estricta entre Dominio, Datos e Interfaz.
- **Pureza de Dominio:** Sin dependencias de Android en la lógica de negocio.
- **Mapeadores:** Los detalles de la DB mueren en la capa de Datos.
