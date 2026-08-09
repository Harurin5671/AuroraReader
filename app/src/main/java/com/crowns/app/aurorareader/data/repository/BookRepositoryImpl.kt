package com.crowns.app.aurorareader.data.repository

import com.crowns.app.aurorareader.data.database.dao.BookDao
import com.crowns.app.aurorareader.data.repository.mapper.toDomain
import com.crowns.app.aurorareader.data.repository.mapper.toEntity
import com.crowns.app.aurorareader.domain.model.Book
import com.crowns.app.aurorareader.domain.model.Chapter
import com.crowns.app.aurorareader.domain.model.ReadingProgress
import com.crowns.app.aurorareader.domain.repository.BookRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

/**
 * Implementación concreta del repositorio de libros.
 * Esta clase es el "puente" que usa Room para cumplir con el contrato del Dominio.
 */
class BookRepositoryImpl @Inject constructor(
    private val bookDao: BookDao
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

    override suspend fun insertBook(book: Book) {
        // Convertimos el libro de negocio a una entidad que Room entienda
        bookDao.insertBook(book.toEntity())
    }

    override suspend fun deleteBook(id: String) {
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
