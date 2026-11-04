package com.example.pdfreader.data.repository

import android.app.Activity
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import com.example.pdfreader.R
import com.example.pdfreader.domain.model.AuthUser
import com.example.pdfreader.domain.repository.AuthRepository
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepositoryImpl @Inject constructor(
    private val firebaseAuth: FirebaseAuth
) : AuthRepository {

    override suspend fun signInWithGoogle(activity: Activity): AuthUser {

        val credentialManager = CredentialManager.create(activity)

        val googleIdOption =
            GetGoogleIdOption.Builder().setFilterByAuthorizedAccounts(false).setServerClientId(
                    activity.getString(R.string.default_web_client_id)
                ).setAutoSelectEnabled(false).build()

        val request = GetCredentialRequest.Builder().addCredentialOption(googleIdOption).build()

        val result = credentialManager.getCredential(
            context = activity, request = request
        )

        val credential = result.credential

        if (credential !is CustomCredential || credential.type != GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL) {
            throw IllegalStateException("Invalid Google credential")
        }

        val googleToken = GoogleIdTokenCredential.createFrom(
            credential.data
        )

        val firebaseCredential = GoogleAuthProvider.getCredential(
            googleToken.idToken, null
        )

        val authResult = firebaseAuth.signInWithCredential(firebaseCredential).await()

        val user = authResult.user ?: throw IllegalStateException("Firebase user not found")

        return AuthUser(
            uid = user.uid,
            name = user.displayName,
            email = user.email,
            photoUrl = user.photoUrl?.toString()
        )
    }

    override fun getCurrentUser(): AuthUser? {
        val user = firebaseAuth.currentUser ?: return null

        return AuthUser(
            uid = user.uid,
            name = user.displayName,
            email = user.email,
            photoUrl = user.photoUrl?.toString()
        )
    }

    override suspend fun signOut() {
        firebaseAuth.signOut()
    }
}