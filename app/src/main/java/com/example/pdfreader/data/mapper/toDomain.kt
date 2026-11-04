package com.example.pdfreader.data.mapper

import com.example.pdfreader.data.local.database.PdfEntity
import com.example.pdfreader.domain.model.PdfBook

fun PdfEntity.toDomain(): PdfBook {
    return PdfBook(
        id = id,
        name = name,
        filePath = filePath,
        fileSize = fileSize,
        dateAdded = dateAdded
    )
}

fun PdfBook.toEntity(): PdfEntity {
    return PdfEntity(
        id = id,
        name = name,
        filePath = filePath,
        fileSize = fileSize,
        dateAdded = dateAdded
    )
}