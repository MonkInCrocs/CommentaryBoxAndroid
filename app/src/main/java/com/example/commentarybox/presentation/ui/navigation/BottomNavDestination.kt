package com.example.commentarybox.presentation.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.ui.graphics.vector.ImageVector

enum class BottomNavDestination(
    val route: String,
    val label: String,
    val icon: ImageVector
) {
    HOME("home", "Home", Icons.Default.Home),
    TOURNAMENTS("tournaments", "Tournaments", Icons.AutoMirrored.Filled.List),
    FAVOURITE("favourites", "Favourite", Icons.Default.Favorite),
    RANKINGS("rankings", "Rankings", Icons.Default.Star),
    PROFILE("profile", "Profile", Icons.Default.Person)
}
