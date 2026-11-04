package com.example.pdfreader.domain.model

data class PdfBook(
    val id: Long = 0,
    val name: String,
    val filePath: String,
    val fileSize: Long,
    val dateAdded: Long = System.currentTimeMillis()
)