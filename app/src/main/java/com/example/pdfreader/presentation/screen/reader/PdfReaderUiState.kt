package com.example.pdfreader.presentation.screen.reader

import com.example.pdfreader.presentation.screen.reader.model.PageTurnEffect
import com.example.pdfreader.presentation.screen.reader.model.ReaderTheme

data class PdfReaderUiState(
    val pageCount: Int = 0,
    val currentPage: Int = 0,
    val isLoading: Boolean = true,
    val error: String? = null,

    val selectedTheme: ReaderTheme = ReaderTheme.LIGHT,
    val selectedEffect: PageTurnEffect = PageTurnEffect.CURL,

    val zoomScale: Float = 1f,
    val showPageNumber: Boolean = true,
    val keepScreenAwake: Boolean = true,
    val showControls: Boolean = true
)