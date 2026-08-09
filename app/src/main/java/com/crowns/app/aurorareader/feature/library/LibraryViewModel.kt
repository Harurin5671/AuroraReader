package com.crowns.app.aurorareader.feature.library

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.crowns.app.aurorareader.core.common.Resource
import com.crowns.app.aurorareader.domain.model.Book
import com.crowns.app.aurorareader.domain.repository.BookRepository
import com.crowns.app.aurorareader.domain.usecase.GetBooksUseCase
import com.crowns.app.aurorareader.feature.library.state.LibraryState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

/**
 * ViewModel para la pantalla de la Biblioteca.
 * Se encarga de pedir los libros al dominio y actualizar el estado de la UI.
 */
@HiltViewModel
class LibraryViewModel @Inject constructor(
    private val getBooksUseCase: GetBooksUseCase,
    private val repository: BookRepository
) : ViewModel() {

    // Estado interno mutable
    private val _state = MutableStateFlow(LibraryState())
    // Estado público inmutable que la UI observará
    val state: StateFlow<LibraryState> = _state.asStateFlow()

    init {
        loadBooks()
    }

    private fun loadBooks() {
        // Observamos el flujo de libros del caso de uso
        getBooksUseCase().onEach { booksList ->
            _state.value = _state.value.copy(
                books = Resource.Success(booksList)
            )
        }.launchIn(viewModelScope)
    }

    /**
     * Importación básica para pruebas.
     * En el futuro, aquí usaremos el EPUB Parser para extraer metadatos reales.
     */
    fun importBook(uri: Uri) {
        viewModelScope.launch {
            val newBook = Book(
                id = UUID.randomUUID().toString(),
                title = "Libro Importado: ${uri.lastPathSegment}",
                author = "Desconocido",
                coverPath = null,
                filePath = uri.toString(),
                addedDate = System.currentTimeMillis()
            )
            repository.insertBook(newBook)
        }
    }
}

