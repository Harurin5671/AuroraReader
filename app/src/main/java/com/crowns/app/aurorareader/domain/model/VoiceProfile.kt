package com.crowns.app.aurorareader.domain.model

/**
 * Define cómo debe sonar un personaje específico.
 */
data class VoiceProfile(
    val id: String,
    val name: String,
    val pitch: Float = 1.0f,
    val speechRate: Float = 1.0f,
    val voiceEngineId: String? = null,
    val emotionProfiles: Map<String, EmotionConfig> = emptyMap()
)

data class EmotionConfig(
    val pitchMultiplier: Float = 1.0f,
    val rateMultiplier: Float = 1.0f
)
