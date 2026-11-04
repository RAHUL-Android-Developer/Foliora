package com.example.pdfreader.domain.repository

import com.example.pdfreader.domain.model.PdfBook
import kotlinx.coroutines.flow.Flow

interface PdfRepository {

    // Import and save PDF
    suspend fun insertPdf(pdf: PdfBook): Long

    // Get all imported PDFs
    fun getAllPdfs(): Flow<List<PdfBook>>

    // Get recently added PDFs
    fun getRecentPdfs(): Flow<List<PdfBook>>

    // Get PDF by ID
    suspend fun getPdfById(id: Long): PdfBook?

    // Search PDFs by name
    fun searchPdfs(query: String): Flow<List<PdfBook>>

    // Delete PDF
    suspend fun deletePdf(id: Long)
}