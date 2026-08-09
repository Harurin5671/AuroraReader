# Cross-Lingual Voice Research (v3.0) / Investigación de Voz Cross-Lingual

## [EN] English Version

### 🎯 The Goal
Preserve vocal character identity when switching from Japanese sources to Spanish output (JP→ES).

### 💡 Key Findings
- **"Multilingual" != Identity Preservation:** Engines often lose the character's "soul" or timbre when changing languages.
- **Fish Audio Test:** Demonstrated natural JP→JP but unnatural JP→ES prosody.

### 🏗 Architectures to Evaluate (Phase 8)
- **A:** Direct Multilingual TTS with Cloned Voice.
- **B:** Dedicated Cross-lingual Voice Cloning.
- **C:** Spanish TTS + Voice Conversion (VC).
- **D:** Custom Fine-tuned Voice Model.

### 🧪 10 Quality Dimensions
speaker_identity | timbre | naturalness | pronunciation | prosody | emotion | personality | consistency | language_switching | artifacts.

### 🔋 Approved Free Engines Catalog
| Engine | Type | Quality | Repo/Details |
|:---|:---|:---|:---|
| Android TTS | Built-in | Basic | Offline, Device dependent. |
| Piper TTS | Local | Good | github.com/rhasspy/piper |
| Kokoro | Local | High | github.com/hexgrad/kokoro |
| Chatterbox | Local | High | Voice cloning support. |
| XTTS-v2 | Local | High | Coqui Public License. |

---

## [ES] Versión Español

### 🎯 El Objetivo
Preservar la identidad de los personajes en la narración al pasar de Japonés a Español.

### 🏗 Arquitecturas
Evaluaremos desde TTS multilingüe hasta Conversión de Voz (VC) para que la voz en español "suene" como el personaje original japonés.
