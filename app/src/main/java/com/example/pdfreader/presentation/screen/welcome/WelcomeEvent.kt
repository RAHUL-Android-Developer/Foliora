package com.example.pdfreader.presentation.screen.welcome

sealed interface WelcomeEvent {
    data object NavigateToLogin : WelcomeEvent
    data class ShowError(val message: String) : WelcomeEvent
}