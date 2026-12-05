package com.rahul.pdfreader.presentation.screen.welcome

sealed interface WelcomeEvent {
    data object NavigateToLogin : WelcomeEvent
    data class ShowError(val message: String) : WelcomeEvent
}