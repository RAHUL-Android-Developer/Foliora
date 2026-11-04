
package com.example.pdfreader.presentation.screen.welcome

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pdfreader.domain.usecase.CompleteOnboardingUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

@HiltViewModel
class WelcomeViewModel @Inject constructor(
    private val completeOnboarding: CompleteOnboardingUseCase
) : ViewModel() {

    private val _events = Channel<WelcomeEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    fun onGetStarted() {
        viewModelScope.launch {
            try {
                completeOnboarding()
                _events.send(WelcomeEvent.NavigateToLogin)
            } catch (e: Exception) {
                _events.send(
                    WelcomeEvent.ShowError(
                        e.message ?: "Unable to save onboarding progress"
                    )
                )
            }
        }
    }
}


