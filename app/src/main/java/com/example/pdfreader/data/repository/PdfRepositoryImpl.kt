
package com.example.pdfreader.data.repository

import com.example.pdfreader.data.local.database.PdfDao
import com.example.pdfreader.data.mapper.toDomain
import com.example.pdfreader.data.mapper.toEntity
import com.example.pdfreader.domain.model.PdfBook
import com.example.pdfreader.domain.repository.PdfRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class PdfRepositoryImpl @Inject constructor(
    private val pdfDao: PdfDao
) : PdfRepository {

    override suspend fun insertPdf(pdf: PdfBook): Long {
        return pdfDao.insertPdf(pdf.toEntity())
    }

    override fun getAllPdfs(): Flow<List<PdfBook>> {
        return pdfDao.getAllPdfs().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun getRecentPdfs(): Flow<List<PdfBook>> {
        return pdfDao.getRecentPdfs().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun getPdfById(id: Long): PdfBook? {
        return pdfDao.getPdfById(id)?.toDomain()
    }

    override fun searchPdfs(query: String): Flow<List<PdfBook>> {
        return pdfDao.searchPdfs(query).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun deletePdf(id: Long) {
        pdfDao.deletePdf(id)
    }
}
