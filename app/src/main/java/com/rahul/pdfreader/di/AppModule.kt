package com.rahul.pdfreader.di

import com.rahul.pdfreader.data.repository.AppRepositoryImpl
import com.rahul.pdfreader.domain.repository.AppRepository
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