package com.crowns.app.aurorareader.core.di

import com.crowns.app.aurorareader.data.repository.BookRepositoryImpl
import com.crowns.app.aurorareader.domain.repository.BookRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Módulo de Hilt para gestionar la inyección de los Repositorios.
 */
@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    /**
     * Le dice a Hilt: "Cuando alguien pida la interfaz BookRepository, 
     * inyecta automáticamente la implementación BookRepositoryImpl".
     * 
     * Usamos @Binds porque es más eficiente que @Provides para interfaces.
     */
    @Binds
    @Singleton
    abstract fun bindBookRepository(
        bookRepositoryImpl: BookRepositoryImpl
    ): BookRepository
}
