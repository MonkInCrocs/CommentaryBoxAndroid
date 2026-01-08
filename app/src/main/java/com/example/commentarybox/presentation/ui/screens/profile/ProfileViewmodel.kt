//package com.example.commentarybox.presentation.ui.screens.profile
//
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.*
//import androidx.lifecycle.ViewModel
//import kotlinx.coroutines.flow.MutableStateFlow
//import kotlinx.coroutines.flow.StateFlow
//
//class ProfileViewModel: ViewModel() {
//
//    private val _uiState = MutableStateFlow(ProfileUiState(
//        settingsOptions = listOf(
//            ProfileOption("Edit Profile", Icons.Default.Edit) { /* handle click */ },
//            ProfileOption("Account", Icons.Default.Person) { /* handle click */ },
//            ProfileOption("Notifications", Icons.Default.Notifications) { },
//            ProfileOption("Subscription") { }
//        ),
//        preferencesOptions = listOf(
//            ProfileOption("Favourite Team") { }
//        ),
//        supportOptions = listOf(
//            ProfileOption("Privacy Policy") { },
//            ProfileOption("Terms of Service") { },
//            ProfileOption("About") { },
//            ProfileOption("Delete Account") { }
//        )
//    ))
//    val uiState: StateFlow<ProfileUiState> = _uiState
//}
