# Decision Log / Registro de Decisiones

## [EN] Architectural & Technical Decisions

| ID | Decision | Reason | Phase |
|:---|:---|:---|:---|
| 1 | Android First | Primary target platform for MVP. | 0 |
| 2 | Kotlin 2.4.10 + Compose | Modern native stack, KMP ready. | 0 |
| 3 | Clean Architecture | Modularity for complex AI/TTS systems. | 0 |
| 4 | Hilt 2.60.1 | Standard DI, integrated with Compose. | 0 |
| 5 | Room 3.0.1 KMP | Multiplatform future without rewrite. | 0 |
| 6 | Navigation 3 (1.1.5) | Persistent backstack, type-safe keys. | 0 |
| 7 | epub4kmp | Modern KMP parser using Okio. | 1 |
| 8 | Coil 3 | Native Compose async image loading. | 2 |
| 9 | KSP over KAPT | Modern build performance for Hilt/Room. | 0 |
| 10 | 100% Free | Zero budget constraint confirmed. | Global |
| 11 | Auris Inspiration | Best character-aware TTS pipeline ref. | 0 |
| 12 | Calliope Sync | Reference for zero-drift highlighting. | 0 |

---

## [ES] Registro de Decisiones
Este archivo documenta el "porqué" de las piezas clave del proyecto para evitar regresiones arquitectónicas.
