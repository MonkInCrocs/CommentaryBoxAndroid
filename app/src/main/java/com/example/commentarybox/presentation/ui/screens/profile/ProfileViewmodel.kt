package com.example.commentarybox.presentation.ui.screens.profile

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class ProfileViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(
        ProfileUiState(
            settingsOptions = listOf(
                ProfileOption(
                    title = "Edit Profile",
                    icon = Icons.Default.Edit,
                    onClick = { /* handle click */ }
                ),
                ProfileOption(
                    title = "Account",
                    icon = Icons.Default.Person,
                    onClick = { /* handle click */ }
                ),
                ProfileOption(
                    title = "Notifications",
                    icon = Icons.Default.Notifications,
                    onClick = { }
                ),
                ProfileOption(
                    title = "Subscription",
                    onClick = { }
                )
            ),
            preferencesOptions = listOf(
                ProfileOption(
                    title = "Favourite Team",
                    onClick = { }
                )
            ),
            supportOptions = listOf(
                ProfileOption(
                    title = "Privacy Policy",
                    onClick = { }
                ),
                ProfileOption(
                    title = "Terms of Service",
                    onClick = { }
                ),
                ProfileOption(
                    title = "About",
                    onClick = { }
                ),
                ProfileOption(
                    title = "Delete Account",
                    icon = Icons.Default.Delete,
                    onClick = { }
                )
            )
        )
    )

    val uiState: StateFlow<ProfileUiState> = _uiState
}
