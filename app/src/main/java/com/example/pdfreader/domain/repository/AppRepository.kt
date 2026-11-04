package com.example.pdfreader.domain.repository

import kotlinx.coroutines.flow.Flow

interface AppRepository {

    // Read onboarding status
    fun isOnboardingCompleted(): Flow<Boolean>

    // Read login status
    fun isLoggedIn(): Flow<Boolean>

    // Save onboarding completion
    suspend fun completeOnboarding()

    // Update login status
    suspend fun updateLoginState(isLoggedIn: Boolean)

    // Logout user
    suspend fun logout()
}