package com.rahul.pdfreader.domain.repository

import android.app.Activity
import com.rahul.pdfreader.domain.model.AuthUser

interface AuthRepository {

    suspend fun signInWithGoogle(activity: Activity): AuthUser

    fun getCurrentUser(): AuthUser?

    suspend fun signOut()
}