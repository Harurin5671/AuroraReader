package com.crowns.app.aurorareader.domain.model

/**
 * Rastrea el progreso de lectura del usuario.
 */
data class ReadingProgress(
    val bookId: String,
    val chapterIndex: Int,
    val characterOffset: Int,
    val lastReadTime: Long = System.currentTimeMillis()
)
