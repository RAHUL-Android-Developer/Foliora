package com.example.pdfreader.di

import com.example.pdfreader.data.repository.AppRepositoryImpl
import com.example.pdfreader.domain.repository.AppRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    @Binds
    @Singleton
    abstract fun bindAppRepository(
        implementation: AppRepositoryImpl
    ): AppRepository
}