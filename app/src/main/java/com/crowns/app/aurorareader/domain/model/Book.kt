package com.crowns.app.aurorareader.domain.model

/**
 * Representa un libro en la biblioteca de Aurora.
 * Inspirado en la estructura de metadatos de ReadEra.
 */
data class Book(
    val id: String,
    val title: String,
    val author: String?,
    val coverPath: String?,
    val filePath: String,
    val format: String = "EPUB",
    val addedDate: Long,
    val lastReadDate: Long? = null,
    val totalChapters: Int = 0
)
