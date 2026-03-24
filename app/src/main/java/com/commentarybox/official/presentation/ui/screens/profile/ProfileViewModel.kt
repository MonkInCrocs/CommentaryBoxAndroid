package com.commentarybox.official.presentation.ui.screens.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.commentarybox.official.data.supabase.SupabaseClient
import io.github.jan.supabase.auth.auth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ProfileViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    init {
        loadProfile()
    }

    private fun loadProfile() {
        val user = SupabaseClient.client.auth.currentUserOrNull()
        if (user != null) {
            _uiState.update {
                it.copy(
                    fullName = user.userMetadata?.get("full_name")?.toString()?.replace("\"", "") ?: "User",
                    email = user.email ?: "",
                    score = 0 // Scores would come from a separate 'users' table fetch in production
                )
            }
        }
    }

    fun signOut() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            try {
                SupabaseClient.client.auth.signOut()
                _uiState.update { it.copy(isSignedOut = true) }
            } finally {
                _uiState.update { it.copy(isLoading = false) }
            }
        }
    }

    fun deleteAccount() {
        viewModelScope.launch {
            // In a real app, you'd call a function or Edge Function to delete user data
            // For now, we'll just sign out as a placeholder for account deletion logic
            signOut()
        }
    }
}
