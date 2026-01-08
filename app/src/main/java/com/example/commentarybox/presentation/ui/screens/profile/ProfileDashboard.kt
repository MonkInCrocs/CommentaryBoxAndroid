//package com.example.commentarybox.presentation.ui.screens.profile
//
//import androidx.compose.foundation.background
//import androidx.compose.foundation.layout.*
//import androidx.compose.foundation.*
//import androidx.compose.foundation.shape.CircleShape
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.Delete
//import androidx.compose.material.icons.filled.Edit
//import androidx.compose.material.icons.filled.Favorite
//import androidx.compose.material.icons.filled.Info
//import androidx.compose.material.icons.filled.Notifications
//import androidx.compose.material.icons.filled.Person
//import androidx.compose.material.icons.filled.Policy
//import androidx.compose.material.icons.filled.Settings
//import androidx.compose.material3.*
//import androidx.compose.runtime.*
//import androidx.compose.ui.*
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.graphics.vector.ImageVector
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.tooling.preview.Preview
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import androidx.lifecycle.viewmodel.compose.viewModel
//
//@Composable
//fun ProfileDashboard(
//    viewModel: ProfileViewModel = viewModel()) {
//    val state by viewModel.uiState.collectAsState()
//
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .background(Color(0xFF15181F))
//    ) {
//        // App Bar Space
//        Spacer(
//            modifier = Modifier
//                .fillMaxWidth()
//                .height(56.dp)
//                .background(Color(0xFF1A1D26))
//        )
//
//        Column(
//            modifier = Modifier
//                .fillMaxSize()
//                .verticalScroll(rememberScrollState())
//                .padding(16.dp),
//            horizontalAlignment = Alignment.CenterHorizontally
//        ) {
//            // User Avatar
//            Icon(
//                imageVector = Icons.Default.Person,
//                contentDescription = null,
//                modifier = Modifier
//                    .size(80.dp)
//                    .background(Color(0xFF2A9D61), shape = CircleShape)
//                    .padding(16.dp),
//                tint = Color.White
//            )
//
//            Spacer(modifier = Modifier.height(8.dp))
//            Text(
//                state.userName,
//                color = Color.White,
//                fontSize = 20.sp,
//                fontWeight = FontWeight.Bold
//            )
//            Text(state.userHandle, color = Color.LightGray)
//
//            Spacer(modifier = Modifier.height(24.dp))
//
//            // Sections
//            ProfileSection(title = "SETTINGS", options = state.settingsOptions)
//            ProfileSection(title = "PREFERENCES", options = state.preferencesOptions)
//            ProfileSection(title = "SUPPORT & LEGAL", options = state.supportOptions)
//        }
//    }
//}
//
//@Composable
//fun ProfileSection(title: String, icon: ImageVector? = null, options: List<ProfileOption>) {
//    Column(modifier = Modifier.fillMaxWidth()) {
//        Row(verticalAlignment = Alignment.CenterVertically) {
//            icon?.let {
//                Icon(it, contentDescription = null, tint = Color(0xFF2A9D61), modifier = Modifier.size(20.dp))
//                Spacer(modifier = Modifier.width(8.dp))
//            }
//            Text(title, color = Color.Gray, fontWeight = FontWeight.Bold, modifier = Modifier.padding(vertical = 8.dp))
//        }
//
//        options.forEach { option ->
//            Row(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .clickable { option.onClick() }
//                    .padding(vertical = 12.dp),
//                verticalAlignment = Alignment.CenterVertically
//            ) {
//                option.icon?.let {
//                    Icon(it, contentDescription = null, tint = option.iconColor, modifier = Modifier.size(24.dp))
//                    Spacer(modifier = Modifier.width(16.dp))
//                }
//                Text(option.title, color = option.textColor, fontSize = 16.sp)
//            }
//        }
//        Divider(color = Color.Gray, thickness = 0.5.dp, modifier = Modifier.padding(vertical = 8.dp))
//    }
//}
//
//@Composable
//@Preview(showBackground = true, showSystemUi = true)
//fun ProfileDashboardPreview() {
//    val fakeState = ProfileUiState(
//        userName = "Aaliya Hussain",
//        userHandle = "@aaliya_dev",
//        settingsOptions = listOf(
//            ProfileOption(
//                title = "Edit Profile",
//                icon = Icons.Default.Edit,
//                onClick = {}
//            ),
//            ProfileOption(
//                title = "Account",
//                icon = Icons.Default.Person,
//                onClick = {}
//            ),
//            ProfileOption(
//                title = "Notifications",
//                icon = Icons.Default.Notifications,
//                onClick = {}
//            ),
//            ProfileOption(
//                title = "Subscription",
//                onClick = {}
//            )
//        ),
//        preferencesOptions = listOf(
//            ProfileOption(
//                title = "Favourite Team",
//                onClick = {}
//            )
//        ),
//        supportOptions = listOf(
//            ProfileOption(
//                title = "Privacy Policy",
//                icon = Icons.Default.Policy,
//                onClick = {}
//            ),
//            ProfileOption(
//                title = "Terms of Service",
//                onClick = {}
//            ),
//            ProfileOption(
//                title = "About",
//                icon = Icons.Default.Info,
//                onClick = {}
//            ),
//            ProfileOption(
//                title = "Delete Account",
//                icon = Icons.Default.Delete,
//                textColor = Color.Red,
//                iconColor = Color.Red,
//                onClick = {}
//            )
//        )
//    )
//
//    ProfileDashboardPreviewContent(fakeState)
//}
//
//@Composable
//fun ProfileDashboardPreviewContent(state: ProfileUiState) {
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .background(Color(0xFF15181F))
//    ) {
//        // App Bar Space
//        Spacer(
//            modifier = Modifier
//                .fillMaxWidth()
//                .height(56.dp)
//        )
//
//        Column(
//            modifier = Modifier
//                .fillMaxSize()
//                .verticalScroll(rememberScrollState())
//                .padding(16.dp),
//            horizontalAlignment = Alignment.CenterHorizontally
//        ) {
//            // User Avatar
//            Icon(
//                imageVector = Icons.Default.Person,
//                contentDescription = null,
//                modifier = Modifier
//                    .size(80.dp)
//                    .background(Color(0xFF2A9D61), shape = CircleShape)
//                    .padding(16.dp),
//                tint = Color.White
//            )
//
//            Spacer(modifier = Modifier.height(8.dp))
//            Text(state.userName, color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
//            Text(state.userHandle, color = Color.LightGray)
//
//            Spacer(modifier = Modifier.height(24.dp))
//
//            // Sections
//            ProfileSection(title = "SETTINGS", options = state.settingsOptions)
//            ProfileSection(title = "PREFERENCES", options = state.preferencesOptions)
//            ProfileSection(title = "SUPPORT & LEGAL", options = state.supportOptions)
//        }
//    }
//}