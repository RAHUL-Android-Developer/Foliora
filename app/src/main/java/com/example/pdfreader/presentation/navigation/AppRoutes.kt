package com.example.pdfreader.presentation.navigation

sealed class AppRoutes(val route: String) {


    data object Splash : AppRoutes("splash")
    data object Welcome : AppRoutes("welcome")
    data object Login : AppRoutes("login")
    data object Dashboard : AppRoutes("dashboard")
    data object AddBook : AppRoutes("add_book")
    data object Profile : AppRoutes("profile")

    object PdfReader : AppRoutes("pdf_reader/{pdfPath}") {
        fun createRoute(pdfPath: String): String {
            return "pdf_reader/${android.net.Uri.encode(pdfPath)}"
        }
    }
}
