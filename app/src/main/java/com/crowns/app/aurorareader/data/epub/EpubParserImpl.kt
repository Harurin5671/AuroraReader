package com.crowns.app.aurorareader.data.epub

import android.content.Context
import android.net.Uri
import com.crowns.app.aurorareader.domain.parser.EpubParser
import com.crowns.app.aurorareader.domain.parser.ParsedMetadata
import dagger.hilt.android.qualifiers.ApplicationContext
import io.documentnode.epub4kmp.epub.EpubReader
import okio.source
import javax.inject.Inject

/**
 * Implementación de EpubParser usando la librería epub4kmp.
 * Maneja la lectura de archivos desde Uris de Android.
 */
class EpubParserImpl @Inject constructor(
    @ApplicationContext private val context: Context
) : EpubParser {

    override suspend fun parseMetadata(uri: Uri): ParsedMetadata? {
        return try {
            val inputStream = context.contentResolver.openInputStream(uri) ?: return null
            val source = inputStream.source()
            
            val epubReader = EpubReader()
            val book = epubReader.readEpub(source)
            
            val title = book.metadata.firstTitle.takeIf { it.isNotBlank() } ?: "Sin título"
            val author = book.metadata.getAuthors().firstOrNull()?.let { 
                "${it.firstname} ${it.lastname}".trim() 
            } ?: "Autor desconocido"
            
            // Obtenemos los bytes de la imagen de portada si existe
            val coverImage = book.coverImage?.data

            ParsedMetadata(
                title = title,
                author = author,
                coverImage = coverImage
            )
        } catch (e: Exception) {
            null
        }
    }
}
