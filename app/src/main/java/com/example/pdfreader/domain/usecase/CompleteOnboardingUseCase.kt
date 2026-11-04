package com.example.pdfreader.domain.usecase


import com.example.pdfreader.domain.repository.AppRepository
import javax.inject.Inject

class CompleteOnboardingUseCase @Inject constructor(
    private val repository: AppRepository
) {
    suspend operator fun invoke() {
        repository.completeOnboarding()
    }
}