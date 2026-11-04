package com.example.pdfreader.domain.model

data class LastRead(
    val path: String,
    val page: Int,       // 0-based
    val pageCount: Int
)