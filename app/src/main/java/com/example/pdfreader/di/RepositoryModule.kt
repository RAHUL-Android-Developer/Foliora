package com.example.pdfreader.di

import com.example.pdfreader.data.repository.PdfRepositoryImpl
import com.example.pdfreader.domain.repository.PdfRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindPdfRepository(
        implementation: PdfRepositoryImpl
    ): PdfRepository
}