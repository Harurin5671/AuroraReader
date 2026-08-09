package com.crowns.app.aurorareader.data.database.test

import androidx.room3.Database
import androidx.room3.RoomDatabase

@Database(entities = [TestEntity::class], version = 1)
abstract class TestDatabase : RoomDatabase() {
    abstract fun testDao(): TestDao
}
