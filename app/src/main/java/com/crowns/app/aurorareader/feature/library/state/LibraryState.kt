package com.crowns.app.aurorareader.feature.library.state

import com.crowns.app.aurorareader.core.common.Resource
import com.crowns.app.aurorareader.domain.model.Book

/**
 * Representa el estado de la pantalla de la Biblioteca.
 * 
 * EJEMPLO:
 * - isLoading = true: Mostramos un círculo de carga.
 * - books = Success(list): Mostramos la lista de libros.
 * - books = Error(msg): Mostramos un mensaje de error al usuario.
 */
data class LibraryState(
    val books: Resource<List<Book>> = Resource.Loading()
)
