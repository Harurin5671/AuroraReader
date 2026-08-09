package com.crowns.app.aurorareader.data.database.test

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "test_table")
data class TestEntity(
    @PrimaryKey val id: Int,
    val value: String
)
