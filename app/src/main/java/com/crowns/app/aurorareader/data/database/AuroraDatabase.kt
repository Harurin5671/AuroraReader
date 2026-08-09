package com.crowns.app.aurorareader.data.database

import androidx.room3.Database
import androidx.room3.RoomDatabase
import com.crowns.app.aurorareader.data.database.dao.BookDao
import com.crowns.app.aurorareader.data.database.entity.BookEntity

@Database(
    entities = [BookEntity::class],
    version = 1
)
abstract class AuroraDatabase : RoomDatabase() {
    abstract fun bookDao(): BookDao
}
