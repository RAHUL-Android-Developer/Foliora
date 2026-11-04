package com.example.pdfreader.domain.usecase

import com.example.pdfreader.data.local.datastore.UserPreferences
import javax.inject.Inject
import kotlinx.coroutines.flow.first

class GetAppStartDestinationUseCase @Inject constructor(
    private val preferences: UserPreferences
) {
    suspend operator fun invoke(): String {

        val onboardingCompleted = preferences.onboardingCompleted.first()
        val isLoggedIn = preferences.isLoggedIn.first()

        return when {
            !onboardingCompleted -> "welcome"
            !isLoggedIn -> "login"
            else -> "dashboard"
        }
    }
}
