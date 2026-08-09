package com.crowns.app.aurorareader.data.repository.mapper

import com.crowns.app.aurorareader.data.database.entity.BookEntity
import com.crowns.app.aurorareader.domain.model.Book

/**
 * Mappers para convertir datos entre la capa de Data (Base de datos)
 * y la capa de Domain (Lógica de Negocio).
 * 
 * EJEMPLO DE USO:
 * val domainBook = bookEntity.toDomain()
 * val databaseEntity = domainBook.toEntity()
 */

/**
 * Convierte una entidad de Room (BookEntity) a un modelo de dominio puro (Book).
 * Se usa cuando LEEMOS de la base de datos.
 */
fun BookEntity.toDomain(): Book {
    return Book(
        id = this.id,
        title = this.title,
        author = this.author,
        coverPath = this.coverPath,
        filePath = this.filePath,
        format = this.format,
        addedDate = this.addedDate,
        lastReadDate = this.lastReadDate,
        totalChapters = this.totalChapters
    )
}

/**
 * Convierte un modelo de dominio (Book) a una entidad de Room (BookEntity).
 * Se usa cuando ESCRIBIMOS en la base de datos.
 */
fun Book.toEntity(): BookEntity {
    return BookEntity(
        id = this.id,
        title = this.title,
        author = this.author,
        coverPath = this.coverPath,
        filePath = this.filePath,
        format = this.format,
        addedDate = this.addedDate,
        lastReadDate = this.lastReadDate,
        totalChapters = this.totalChapters
    )
}
