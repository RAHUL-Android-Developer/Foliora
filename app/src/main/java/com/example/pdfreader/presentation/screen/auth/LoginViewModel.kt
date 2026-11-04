package com.example.pdfreader.presentation.screen.auth

import android.app.Activity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pdfreader.domain.repository.AppRepository
import com.example.pdfreader.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val appRepository: AppRepository
) : ViewModel() {

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    private val _events = Channel<LoginEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    fun signInWithGoogle(activity: Activity) {
        if (_isLoading.value) return

        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                authRepository.signInWithGoogle(activity)

                // Save login state in DataStore
                appRepository.updateLoginState(true)

                _events.send(LoginEvent.NavigateToDashboard)

            } catch (e: Exception) {
                _error.value = when {
                    e.message?.contains("cancel", ignoreCase = true) == true ->
                        null

                    else -> e.localizedMessage
                        ?: "Google sign-in failed. Please try again."
                }
            } finally {
                _isLoading.value = false
            }
        }
    }
}

