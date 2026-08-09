package com.crowns.app.aurorareader.core.di

import android.content.Context
import androidx.room3.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.crowns.app.aurorareader.data.database.AuroraDatabase
import com.crowns.app.aurorareader.data.database.dao.BookDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AuroraDatabase {
        return Room.databaseBuilder(
            context,
            AuroraDatabase::class.java,
            "aurora_database.db"
        ).setDriver(BundledSQLiteDriver())
            .build()
    }

    @Provides
    @Singleton
    fun provideBookDao(database: AuroraDatabase): BookDao {
        return database.bookDao()
    }
}
