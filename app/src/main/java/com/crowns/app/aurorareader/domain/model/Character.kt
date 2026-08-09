package com.crowns.app.aurorareader.domain.model

/**
 * Representa un personaje identificado en el libro.
 * Inspirado en el sistema de Auris para narración inteligente.
 */
data class Character(
    val id: String,
    val bookId: String,
    val name: String,
    val aliases: List<String> = emptyList(),
    val voiceProfileId: String? = null
)
