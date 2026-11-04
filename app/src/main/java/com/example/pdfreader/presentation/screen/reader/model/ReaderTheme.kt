package com.example.pdfreader.presentation.screen.reader.model

import androidx.compose.ui.graphics.Color

enum class ReaderTheme(
    val title: String,
    val background: Color,
    val textColor: Color
) {
    LIGHT("Light", Color(0xFFFFF8EC), Color(0xFF251B12)),
    SEPIA("Sepia", Color(0xFFF1E0C5), Color(0xFF493522)),
    DARK("Dark", Color(0xFF202326), Color(0xFFEAEAEA)),
    BLACK("Black", Color(0xFF000000), Color.White)
}
