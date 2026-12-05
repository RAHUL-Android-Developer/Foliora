
package com.rahul.pdfreader.data.repository

import com.rahul.pdfreader.data.local.database.PdfDao
import com.rahul.pdfreader.data.mapper.toDomain
import com.rahul.pdfreader.data.mapper.toEntity
import com.rahul.pdfreader.domain.model.PdfBook
import com.rahul.pdfreader.domain.repository.PdfRepository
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
