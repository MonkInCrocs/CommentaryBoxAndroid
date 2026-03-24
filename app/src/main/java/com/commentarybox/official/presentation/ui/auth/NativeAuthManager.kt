package com.commentarybox.official.presentation.ui.auth

import android.content.Context
import android.util.Log
import androidx.credentials.ClearCredentialStateRequest
import androidx.credentials.CredentialManager
import androidx.credentials.GetCredentialRequest
import androidx.credentials.exceptions.GetCredentialCancellationException
import androidx.credentials.exceptions.GetCredentialException
import androidx.credentials.exceptions.NoCredentialException
import com.commentarybox.official.data.supabase.SupabaseClient
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.Google
import io.github.jan.supabase.auth.providers.builtin.IDToken
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class NativeAuthManager(private val context: Context) {

    private val credentialManager = CredentialManager.create(context)

    suspend fun signInWithGoogle(serverClientId: String): Result<Unit> = withContext(Dispatchers.IO) {
        try {
            val googleIdOption = GetGoogleIdOption.Builder()
                .setFilterByAuthorizedAccounts(false)
                .setServerClientId(serverClientId)
                .setAutoSelectEnabled(false)
                .build()

            val request = GetCredentialRequest.Builder()
                .addCredentialOption(googleIdOption)
                .build()

            val result = credentialManager.getCredential(
                context = context,
                request = request
            )

            val credential = result.credential
            if (credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL || credential is GoogleIdTokenCredential) {
                Log.d("AUTH", "Retrieved ID Token, signing into Supabase...")
                val googleIdTokenCredential = GoogleIdTokenCredential.createFrom(credential.data)
                
                Log.d("AUTH", "Retrieved ID Token: ${googleIdTokenCredential.idToken.take(10)}...")
                
                SupabaseClient.client.auth.signInWith(IDToken) {
                    idToken = googleIdTokenCredential.idToken
                    provider = Google
                }
                Log.d("AUTH", "Supabase Sign-In successful!")
                Result.success(Unit)
            } else {
                Result.failure(Exception("Unexpected credential type: ${credential.type}"))
            }
        } catch (e: NoCredentialException) {
            Log.e("AUTH", "No Google credentials available.", e)
            Result.failure(Exception("No Google credentials available."))
        } catch (e: GetCredentialCancellationException) {
            Log.e("AUTH", "Google Sign-In was cancelled.", e)
            Result.failure(Exception("Google Sign-In was cancelled."))
        } catch (e: GetCredentialException) {
            Log.e("AUTH", "Credential Manager error during Google Sign-In.", e)
            Result.failure(Exception("Credential Manager error: ${e.message}"))
        } catch (e: io.github.jan.supabase.exceptions.RestException) {
            Log.e("AUTH", "Supabase RestException: ${e.error} - ${e.description}", e)
            Result.failure(Exception("Supabase error: ${e.description ?: e.error}"))
        } catch (e: Exception) {
            Log.e("AUTH", "Google Sign-In failed unexpectedly. Type: ${e::class.simpleName}", e)
            Result.failure(Exception("Google Sign-In failed: ${e.message}"))
        }
    }

    suspend fun signOut() {
        try {
            SupabaseClient.client.auth.signOut()
            credentialManager.clearCredentialState(ClearCredentialStateRequest())
        } catch (e: Exception) {
            Log.e("AUTH", "Sign out failed", e)
        }
    }
}
