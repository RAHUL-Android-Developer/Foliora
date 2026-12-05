package com.rahul.pdfreader.data.mapper

import com.rahul.pdfreader.data.local.database.PdfEntity
import com.rahul.pdfreader.domain.model.PdfBook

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