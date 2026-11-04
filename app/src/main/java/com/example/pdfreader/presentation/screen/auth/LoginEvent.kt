package com.example.pdfreader.presentation.screen.auth

sealed interface LoginEvent {
    data object NavigateToDashboard : LoginEvent
}