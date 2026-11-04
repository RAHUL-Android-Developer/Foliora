package com.example.pdfreader.presentation.screen.dashboard

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pdfreader.data.local.PdfStorageManager
import com.example.pdfreader.data.local.datastore.UserPreferences
import com.example.pdfreader.domain.model.LastRead
import com.example.pdfreader.domain.model.PdfBook
import com.example.pdfreader.domain.repository.PdfRepository
import com.example.pdfreader.presentation.screen.addbook.PdfDownloader
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import javax.inject.Inject

@HiltViewModel
class PdfViewModel @Inject constructor(
    private val pdfRepository: PdfRepository,
    private val pdfStorageManager: PdfStorageManager,
    private val pdfDownloader: PdfDownloader,
    userPreferences: UserPreferences
) : ViewModel() {

    private val _pdfs = MutableStateFlow<List<PdfBook>>(emptyList())
    val pdfs = _pdfs.asStateFlow()

    private val _recentPdfs = MutableStateFlow<List<PdfBook>>(emptyList())
    val recentPdfs = _recentPdfs.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    private val _isImporting = MutableStateFlow(false)
    val isImporting = _isImporting.asStateFlow()

    private val _downloadProgress = MutableStateFlow(-1f)
    val downloadProgress = _downloadProgress.asStateFlow()

    private val _successMessage = MutableStateFlow<String?>(null)
    val successMessage = _successMessage.asStateFlow()

    private var importJob: Job? = null

    val lastRead: StateFlow<LastRead?> = userPreferences.lastRead.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5_000), null
    )

    init {
        getAllPdfs()
        getRecentPdfs()
    }

    // Get all imported PDFs
    private fun getAllPdfs() {
        viewModelScope.launch {
            _isLoading.value = true

            pdfRepository.getAllPdfs().catch { exception ->
                _error.value = exception.message ?: "Unable to load PDFs"
            }.collectLatest { result ->
                _pdfs.value = result
                _isLoading.value = false
            }
        }
    }

    // Get recent PDFs
    private fun getRecentPdfs() {
        viewModelScope.launch {
            pdfRepository.getRecentPdfs().catch { exception ->
                _error.value = exception.message ?: "Unable to load recent PDFs"
            }.collectLatest { result ->
                _recentPdfs.value = result
            }
        }
    }

    // Search PDFs
    fun searchPdfs(query: String) {
        viewModelScope.launch {
            pdfRepository.searchPdfs(query).catch { exception ->
                _error.value = exception.message ?: "Search failed"
            }.collectLatest { result ->
                _pdfs.value = result
            }
        }
    }

    // Delete PDF: removes the DB row and the copied file from internal storage
    fun deletePdf(pdf: PdfBook) {
        viewModelScope.launch {
            try {
                pdfRepository.deletePdf(pdf.id)

                withContext(Dispatchers.IO) {
                    val file = File(pdf.filePath)
                    if (file.exists()) file.delete()
                }
            } catch (e: CancellationException) {
                throw e
            } catch (exception: Exception) {
                _error.value = exception.message ?: "Unable to delete PDF"
            }
        }
    }

    // Insert PDF metadata
    fun insertPdf(pdf: PdfBook) {
        viewModelScope.launch {
            try {
                pdfRepository.insertPdf(pdf)
            } catch (exception: Exception) {
                _error.value = exception.message ?: "Unable to save PDF"
            }
        }
    }

    // Import from the device (file picker)
    fun importPdf(uri: Uri) {
        if (_isImporting.value) return

        importJob = viewModelScope.launch {
            _isImporting.value = true
            _error.value = null
            _successMessage.value = null

            var copiedFile: File? = null

            try {
                val storedPdf = pdfStorageManager.copyPdf(uri)
                copiedFile = storedPdf.file

                val pdfBook = PdfBook(
                    name = storedPdf.name,
                    filePath = storedPdf.file.absolutePath,
                    fileSize = storedPdf.file.length()
                )

                pdfRepository.insertPdf(pdfBook)
                _successMessage.value = "PDF added successfully!"

            } catch (e: CancellationException) {
                copiedFile?.delete()
                throw e

            } catch (e: Exception) {
                copiedFile?.delete()
                _error.value = e.message ?: "Unable to import PDF"

            } finally {
                _isImporting.value = false
            }
        }
    }

    // Import from a URL: download first, then add to the library
    fun importPdfFromUrl(url: String) {
        if (_isImporting.value) return

        importJob = viewModelScope.launch {
            _isImporting.value = true
            _downloadProgress.value = -1f
            _error.value = null
            _successMessage.value = null

            var downloadedFile: File? = null

            try {
                val downloaded = pdfDownloader.download(url) { progress ->
                    _downloadProgress.value = progress
                }
                downloadedFile = downloaded.file

                val pdfBook = PdfBook(
                    name = downloaded.name,
                    filePath = downloaded.file.absolutePath,
                    fileSize = downloaded.file.length()
                )

                pdfRepository.insertPdf(pdfBook)
                _successMessage.value = "PDF downloaded and added!"

            } catch (e: CancellationException) {
                downloadedFile?.delete()
                throw e

            } catch (e: Exception) {
                downloadedFile?.delete()
                _error.value = e.message ?: "Unable to download PDF"

            } finally {
                _isImporting.value = false
                _downloadProgress.value = -1f
            }
        }
    }


    // Cancel a running import / download
    fun cancelImport() {
        importJob?.cancel()
        importJob = null
    }

    fun clearSuccessMessage() {
        _successMessage.value = null
    }

    fun clearError() {
        _error.value = null
    }
}