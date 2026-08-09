package com.crowns.app.aurorareader.domain.parser

import android.net.Uri

/**
 * Interfaz para extraer información de archivos EPUB.
 * Definida en el Dominio para mantener la independencia tecnológica.
 */
interface EpubParser {
    /**
     * Extrae los metadatos básicos y la portada de un archivo EPUB.
     */
    suspend fun parseMetadata(uri: Uri): ParsedMetadata?
}

/**
 * Estructura de datos para los metadatos extraídos.
 */
data class ParsedMetadata(
    val title: String,
    val author: String?,
    val coverImage: ByteArray? = null
)
