# Technical Stack & Budget Rules / Stack Técnico y Reglas de Presupuesto

## [EN] English Version

### 🛡 Budget Rules (Zero Investment)
- **Status:** Mandatory.
- **Allowed:** Android TTS, Piper TTS (local), Kokoro (local), Chatterbox (MIT), XTTS-v2 (Coqui), OmniVoice (offline).
- **Forbidden:** ElevenLabs Paid, Google Cloud TTS (Paid API), AWS Polly, Azure TTS (Paid).

### 🛠 Core Stack
- **AGP:** 9.3.1
- **Kotlin:** 2.4.10 (KMP Ready)
- **Target SDK:** 37 | **Compile SDK:** 36 | **Min SDK:** 26
- **UI:** Jetpack Compose (BOM 2026.06.01)
- **DI:** Hilt 2.60.1 + KSP 2.3.8 (KAPT is NOT used)
- **Navigation:** AndroidX Navigation 3 (1.1.5) — Uses `NavKey` sealed classes.
- **Database:** Room 3.0.1 (androidx.room3 KMP) + BundledSQLiteDriver 2.7.0
- **EPUB Engine:** epub4kmp 0.3.0
- **Image Loading:** Coil 3.5.0
- **Serialization:** kotlinx.serialization 1.11.0

---

## [ES] Versión Español

### 🛡 Reglas de Presupuesto (Inversión Cero)
- **Permitido:** Android TTS (gratis), Piper, Kokoro, Chatterbox, XTTS-v2, modelos offline.
- **Prohibido:** Cualquier API de pago (ElevenLabs, Google Cloud Paid tier, etc.).

### 🛠 Stack Principal
- **Versiones:** Kotlin 2.4.10, Hilt 2.60.1, Room 3.0.1 (KMP).
- **Navegación:** Navigation 3 (Sin strings de rutas, usa clases selladas).
- **Compilador:** KSP reemplaza a KAPT para mayor velocidad.
