package com.crowns.app.aurorareader.data.database.test

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface TestDao {
    @Query("SELECT * FROM test_table")
    fun getAll(): Flow<List<TestEntity>>

    @Insert
    suspend fun insert(entity: TestEntity)
}
