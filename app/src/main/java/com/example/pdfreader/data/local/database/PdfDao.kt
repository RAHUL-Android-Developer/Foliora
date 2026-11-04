package com.example.pdfreader.data.local.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PdfDao {

    // Insert PDF
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPdf(pdf: PdfEntity): Long

    // Get all PDFs
    @Query("SELECT * FROM pdf_books ORDER BY dateAdded DESC")
    fun getAllPdfs(): Flow<List<PdfEntity>>

    // Get recent PDFs
    @Query("""
        SELECT * FROM pdf_books
        ORDER BY dateAdded DESC
        LIMIT 5
    """)
    fun getRecentPdfs(): Flow<List<PdfEntity>>

    // Get PDF by ID
    @Query("SELECT * FROM pdf_books WHERE id = :pdfId")
    suspend fun getPdfById(pdfId: Long): PdfEntity?

    // Delete PDF
    @Query("DELETE FROM pdf_books WHERE id = :pdfId")
    suspend fun deletePdf(pdfId: Long)

    // Search PDF
    @Query("""
        SELECT * FROM pdf_books
        WHERE name LIKE '%' || :query || '%'
        ORDER BY dateAdded DESC
    """)
    fun searchPdfs(query: String): Flow<List<PdfEntity>>
}