package com.example.pdfreader.data.di

import android.content.Context
import androidx.room.Room
import com.example.pdfreader.data.local.database.PdfDao
import com.example.pdfreader.data.local.database.PdfDatabase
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
    fun providePdfDatabase(@ApplicationContext context: Context): PdfDatabase {
        return Room.databaseBuilder(context, PdfDatabase::class.java, PdfDatabase.DATABASE_NAME).build()
    }

    @Provides
    fun providePdfDao(database: PdfDatabase): PdfDao {
        return database.pdfDao()
    }
}