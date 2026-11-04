package com.example.pdfreader.data.repository

import com.example.pdfreader.data.local.datastore.UserPreferences
import com.example.pdfreader.domain.repository.AppRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AppRepositoryImpl @Inject constructor(
    private val userPreferences: UserPreferences
) : AppRepository {

    override fun isOnboardingCompleted(): Flow<Boolean> = userPreferences.onboardingCompleted

    override fun isLoggedIn(): Flow<Boolean> = userPreferences.isLoggedIn

    override suspend fun completeOnboarding() {
        userPreferences.setOnboardingCompleted()
    }

    override suspend fun updateLoginState(isLoggedIn: Boolean) {
        userPreferences.setLoginState(isLoggedIn)
    }

    override suspend fun logout() {
        userPreferences.setLoginState(false)
    }
}