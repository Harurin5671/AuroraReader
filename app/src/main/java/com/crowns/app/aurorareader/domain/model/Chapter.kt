package com.crowns.app.aurorareader.domain.model

/**
 * Representa un capítulo o sección de un libro.
 */
data class Chapter(
    val id: String,
    val bookId: String,
    val title: String,
    val index: Int,
    val content: String // En el futuro esto podría ser una referencia a un archivo o stream
)
