package com.crowns.app.aurorareader.domain.usecase

import com.crowns.app.aurorareader.domain.model.ReadingProgress
import com.crowns.app.aurorareader.domain.repository.BookRepository
import javax.inject.Inject

/**
 * Caso de uso para guardar el progreso de lectura actual.
 */
class SaveProgressUseCase @Inject constructor(
    private val repository: BookRepository
) {
    suspend operator fun invoke(progress: ReadingProgress) {
        repository.updateProgress(progress)
    }
}
