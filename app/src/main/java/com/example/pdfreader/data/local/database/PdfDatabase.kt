package com.example.pdfreader.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [PdfEntity::class],
    version = 1,
    exportSchema = false
)
abstract class PdfDatabase : RoomDatabase() {

    abstract fun pdfDao(): PdfDao

    companion object {
        const val DATABASE_NAME = "book_reader_database"
    }
}