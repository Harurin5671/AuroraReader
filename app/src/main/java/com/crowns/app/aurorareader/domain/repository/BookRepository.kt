package com.crowns.app.aurorareader.domain.repository

import com.crowns.app.aurorareader.domain.model.Book
import com.crowns.app.aurorareader.domain.model.Chapter
import com.crowns.app.aurorareader.domain.model.ReadingProgress
import kotlinx.coroutines.flow.Flow

/**
 * Interfaz de repositorio para la gestión de libros y progreso.
 * Sigue el principio de Inversión de Dependencia de Clean Architecture.
 */
interface BookRepository {
    fun getBooks(): Flow<List<Book>>
    fun getBookById(id: String): Flow<Book?>
    suspend fun insertBook(book: Book, coverImage: ByteArray? = null)
    suspend fun deleteBook(id: String)
    
    fun getChapters(bookId: String): Flow<List<Chapter>>
    fun getReadingProgress(bookId: String): Flow<ReadingProgress?>
    suspend fun updateProgress(progress: ReadingProgress)
}
