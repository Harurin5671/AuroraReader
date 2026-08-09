package com.crowns.app.aurorareader.domain.usecase

import com.crowns.app.aurorareader.domain.model.Book
import com.crowns.app.aurorareader.domain.repository.BookRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Caso de uso para obtener los detalles de un libro específico.
 */
class OpenBookUseCase @Inject constructor(
    private val repository: BookRepository
) {
    operator fun invoke(bookId: String): Flow<Book?> {
        return repository.getBookById(bookId)
    }
}
