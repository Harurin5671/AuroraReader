package com.crowns.app.aurorareader.domain.usecase

import com.crowns.app.aurorareader.domain.model.Book
import com.crowns.app.aurorareader.domain.repository.BookRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Caso de uso para obtener la lista de libros de la biblioteca.
 * Puede incluir lógica de filtrado o de ordenamiento en el futuro.
 */
class GetBooksUseCase @Inject constructor(
    private val repository: BookRepository
) {
    operator fun invoke(): Flow<List<Book>> {
        return repository.getBooks()
    }
}
