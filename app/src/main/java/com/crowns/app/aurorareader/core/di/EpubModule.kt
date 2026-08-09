package com.crowns.app.aurorareader.core.di

import com.crowns.app.aurorareader.data.epub.EpubParserImpl
import com.crowns.app.aurorareader.domain.parser.EpubParser
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class EpubModule {

    @Binds
    @Singleton
    abstract fun bindEpubParser(
        epubParserImpl: EpubParserImpl
    ): EpubParser
}
