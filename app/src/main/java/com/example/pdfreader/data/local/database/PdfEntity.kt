package com.example.pdfreader.data.local.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pdf_books")
data class PdfEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val filePath: String,
    val fileSize: Long,
    val dateAdded: Long = System.currentTimeMillis()
)