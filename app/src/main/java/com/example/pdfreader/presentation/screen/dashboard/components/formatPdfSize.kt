package com.example.pdfreader.presentation.screen.dashboard.components

fun formatPdfSize(size: Long): String {
    return when {
        size < 1024 -> "$size B"

        size < 1024 * 1024 ->
            "%.1f KB".format(size / 1024f)

        else ->
            "%.2f MB".format(size / (1024f * 1024f))
    }
}