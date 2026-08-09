package com.crowns.app.aurorareader.feature.library

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.crowns.app.aurorareader.core.common.Resource
import com.crowns.app.aurorareader.domain.model.Book
import com.crowns.app.aurorareader.domain.parser.EpubParser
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
    private val repository: BookRepository,
    private val epubParser: EpubParser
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
     * Importación real usando el EPUB Parser.
     */
    fun importBook(uri: Uri) {
        viewModelScope.launch {
            // Extraemos los metadatos reales del archivo
            val metadata = epubParser.parseMetadata(uri)
            
            val newBook = Book(
                id = UUID.randomUUID().toString(),
                title = metadata?.title ?: "Libro Desconocido",
                author = metadata?.author ?: "Autor Desconocido",
                coverPath = null, // Se guardará dentro del repositorio
                filePath = uri.toString(),
                addedDate = System.currentTimeMillis()
            )
            
            repository.insertBook(newBook, metadata?.coverImage)
        }
    }
}


