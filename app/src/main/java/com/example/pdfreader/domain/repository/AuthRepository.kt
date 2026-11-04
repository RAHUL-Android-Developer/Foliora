package com.example.pdfreader.domain.repository

import android.app.Activity
import com.example.pdfreader.domain.model.AuthUser

interface AuthRepository {

    suspend fun signInWithGoogle(activity: Activity): AuthUser

    fun getCurrentUser(): AuthUser?

    suspend fun signOut()
}