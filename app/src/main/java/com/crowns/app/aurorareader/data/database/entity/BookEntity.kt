package com.crowns.app.aurorareader.data.database.entity

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "books")
data class BookEntity(
    @PrimaryKey val id: String,
    val title: String,
    val author: String?,
    val coverPath: String?,
    val filePath: String,
    val format: String,
    val addedDate: Long,
    val lastReadDate: Long?,
    val totalChapters: Int
)
