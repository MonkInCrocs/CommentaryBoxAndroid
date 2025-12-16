package com.example.commentarybox.presentation.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Tournaments : Screen("tournaments")
    object Rankings : Screen("rankings")
    object Favourites : Screen("favourites")
    object Profile : Screen("profile")
    object Premium : Screen("premium")
}
