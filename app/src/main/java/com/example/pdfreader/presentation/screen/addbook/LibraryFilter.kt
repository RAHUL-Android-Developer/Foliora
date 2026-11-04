package com.example.pdfreader.presentation.screen.addbook

enum class LibraryFilter(
    val title: String,
    val description: String
) {
    ALL(
        title = "All Books",
        description = "Show all books in your library"
    ),

    RECENT_10(
        title = "Recently Added",
        description = "View your 10 most recently added books"
    ),

    NEWEST(
        title = "Newest First",
        description = "Sort books by latest added date"
    ),

    OLDEST(
        title = "Oldest First",
        description = "Sort books by oldest added date"
    )
}