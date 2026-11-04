package com.example.pdfreader.presentation.screen.profile


data class ReadingStats(
    val totalMinutes: Int = 0,
    val booksCompleted: Int = 0,
    val currentStreak: Int = 0,
    val pagesRead: Int = 0,
    val weeklyMinutes: List<Int> = List(7) { 0 }
)