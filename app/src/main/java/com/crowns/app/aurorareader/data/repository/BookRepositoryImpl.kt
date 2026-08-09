package com.crowns.app.aurorareader.data.repository

import android.content.Context
import com.crowns.app.aurorareader.data.database.dao.BookDao
import com.crowns.app.aurorareader.data.repository.mapper.toDomain
import com.crowns.app.aurorareader.data.repository.mapper.toEntity
import com.crowns.app.aurorareader.domain.model.Book
import com.crowns.app.aurorareader.domain.model.Chapter
import com.crowns.app.aurorareader.domain.model.ReadingProgress
import com.crowns.app.aurorareader.domain.repository.BookRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.io.File
import javax.inject.Inject

/**
 * Implementación concreta del repositorio de libros.
 * Esta clase es el "puente" que usa Room para cumplir con el contrato del Dominio.
 */
class BookRepositoryImpl @Inject constructor(
    private val bookDao: BookDao,
    @ApplicationContext private val context: Context
) : BookRepository {

    override fun getBooks(): Flow<List<Book>> {
        // Obtenemos los BookEntity de Room y los "mapeamos" a modelos de dominio Book
        return bookDao.getAllBooks().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun getBookById(id: String): Flow<Book?> {
        return bookDao.getBookById(id).map { it?.toDomain() }
    }

    override suspend fun insertBook(book: Book, coverImage: ByteArray?) {
        var finalBook = book
        
        // Si hay una imagen de portada, la guardamos en el almacenamiento interno
        if (coverImage != null) {
            val coverFile = saveCoverImage(book.id, coverImage)
            if (coverFile != null) {
                finalBook = book.copy(coverPath = coverFile.absolutePath)
            }
        }
        
        // Convertimos el libro de negocio a una entidad que Room entienda
        bookDao.insertBook(finalBook.toEntity())
    }

    private fun saveCoverImage(bookId: String, bytes: ByteArray): File? {
        return try {
            val coversDir = File(context.filesDir, "covers")
            if (!coversDir.exists()) coversDir.mkdirs()
            
            val file = File(coversDir, "$bookId.jpg")
            file.writeBytes(bytes)
            file
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun deleteBook(id: String) {
        // También borramos la portada si existe
        val coverFile = File(File(context.filesDir, "covers"), "$id.jpg")
        if (coverFile.exists()) coverFile.delete()
        
        bookDao.deleteBook(id)
    }

    // --- MÉTODOS PENDIENTES (Se implementarán al configurar EPUB y tablas de progreso) ---

    override fun getChapters(bookId: String): Flow<List<Chapter>> {
        // Por ahora devolvemos una lista vacía hasta integrar el EPUB Parser
        return kotlinx.coroutines.flow.flowOf(emptyList())
    }

    override fun getReadingProgress(bookId: String): Flow<ReadingProgress?> {
        // TODO: Implementar ProgressDao y tabla de progreso
        return kotlinx.coroutines.flow.flowOf(null)
    }

    override suspend fun updateProgress(progress: ReadingProgress) {
        // TODO: Implementar lógica de guardado de progreso en Room
    }
}
