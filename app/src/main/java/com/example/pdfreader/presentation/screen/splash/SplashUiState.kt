
package com.example.pdfreader.presentation.screen.splash

sealed interface SplashUiState {

    data object Loading : SplashUiState

    data object NavigateToWelcome : SplashUiState

    data object NavigateToHome : SplashUiState

    data object NavigateToLogin : SplashUiState

    data class Error(
        val message: String
    ) : SplashUiState
}
