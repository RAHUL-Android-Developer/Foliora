package com.example.pdfreader.presentation.screen.reader

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pdfreader.data.local.datastore.UserPreferences
import com.example.pdfreader.presentation.screen.reader.model.PageTurnEffect
import com.example.pdfreader.presentation.screen.reader.model.ReaderTheme
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.NonCancellable
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@HiltViewModel
class PdfReaderViewModel @Inject constructor(
    private val userPreferences: UserPreferences
) : ViewModel() {

    private val _uiState = MutableStateFlow(PdfReaderUiState())
    val uiState: StateFlow<PdfReaderUiState> = _uiState.asStateFlow()

    private var pdfPath: String? = null

    /** Screen khulte hi: is PDF ka saved page uthao */
    fun openDocument(path: String) {
        if (pdfPath == path) return
        pdfPath = path
        viewModelScope.launch {
            val saved = userPreferences.getSavedPage(path)
            _uiState.update { it.copy(currentPage = saved) }
        }
    }

    fun setDocumentLoaded(count: Int) {
        _uiState.update {
            it.copy(
                pageCount = count,
                currentPage = it.currentPage.coerceIn(0, (count - 1).coerceAtLeast(0)),
                isLoading = false,
                error = if (count == 0) "This PDF has no pages." else null
            )
        }
    }

    fun setLoadingError(message: String) {
        _uiState.update { it.copy(isLoading = false, error = message) }
    }

    fun setCurrentPage(page: Int) {
        val state = _uiState.value
        if (state.pageCount == 0) return

        val safePage = page.coerceIn(0, state.pageCount - 1)
        _uiState.update { it.copy(currentPage = safePage) }

        pdfPath?.let { path ->
            viewModelScope.launch {
                userPreferences.saveReadingProgress(path, safePage, state.pageCount)
            }
        }
    }

    fun setTheme(theme: ReaderTheme) {
        _uiState.update { it.copy(selectedTheme = theme) }
    }

    fun setPageTurnEffect(effect: PageTurnEffect) {
        _uiState.update { it.copy(selectedEffect = effect) }
    }

    fun setZoomScale(value: Float) {
        _uiState.update { it.copy(zoomScale = value.coerceIn(1f, 4f)) }
    }

    fun setShowPageNumber(show: Boolean) {
        _uiState.update { it.copy(showPageNumber = show) }
    }

    fun setKeepScreenAwake(enabled: Boolean) {
        _uiState.update { it.copy(keepScreenAwake = enabled) }
    }

    fun toggleControls() {
        _uiState.update { it.copy(showControls = !it.showControls) }
    }

    fun addReadingSeconds(seconds: Int) {
        if (seconds <= 0) return
        viewModelScope.launch {
            withContext(NonCancellable) {
                userPreferences.addReadingSeconds(seconds)
            }
        }
    }

    fun resetReadingSettings() {
        _uiState.update {
            it.copy(
                zoomScale = 1f,
                selectedTheme = ReaderTheme.LIGHT,
                selectedEffect = PageTurnEffect.CURL,
                showPageNumber = true,
                keepScreenAwake = true
            )
        }
    }
}