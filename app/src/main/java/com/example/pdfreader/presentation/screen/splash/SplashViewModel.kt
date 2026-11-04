
package com.example.pdfreader.presentation.screen.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pdfreader.domain.usecase.GetAppStartDestinationUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val getAppStartDestination: GetAppStartDestinationUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<SplashUiState>(SplashUiState.Loading)

    val uiState = _uiState.asStateFlow()

    init {
        checkUserSession()
    }

    private fun checkUserSession() {
        viewModelScope.launch {
            try {
                delay(1500)
                val destination = getAppStartDestination()
                _uiState.value = when (destination) {
                    "welcome" -> SplashUiState.NavigateToWelcome
                    "login" -> SplashUiState.NavigateToLogin
                    "dashboard" -> SplashUiState.NavigateToHome
                    else -> SplashUiState.NavigateToWelcome
                }
            } catch (e: Exception) {
                _uiState.value = SplashUiState.Error(
                    message = e.message ?: "Something went wrong"
                )
            }
        }
    }
}
