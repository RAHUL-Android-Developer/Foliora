package com.example.pdfreader.presentation.screen.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pdfreader.data.local.datastore.UserPreferences
import com.example.pdfreader.domain.model.AuthUser
import com.example.pdfreader.domain.repository.AppRepository
import com.example.pdfreader.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val appRepository: AppRepository,
    userPreferences: UserPreferences
) : ViewModel() {

    private val _user = MutableStateFlow<AuthUser?>(
        authRepository.getCurrentUser()
    )
    val user = _user.asStateFlow()

    val stats: StateFlow<ReadingStats> = userPreferences.readingStats.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5_000),
            ReadingStats()
        )

    private val _isLoggingOut = MutableStateFlow(false)
    val isLoggingOut = _isLoggingOut.asStateFlow()

    private val _logoutCompleted = MutableStateFlow(false)
    val logoutCompleted = _logoutCompleted.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    fun logout() {
        if (_isLoggingOut.value) return

        viewModelScope.launch {
            _isLoggingOut.value = true
            _error.value = null

            try {
                authRepository.signOut()
                appRepository.updateLoginState(false)
                _user.value = null
                _logoutCompleted.value = true

            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _error.value = e.message ?: "Unable to logout"
            } finally {
                _isLoggingOut.value = false
            }
        }
    }
}