package com.example.commentarybox.presentation.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.commentarybox.presentation.ui.components.navigation.CustomBottomNavBar
import com.example.commentarybox.presentation.ui.screens.home.HomeScreen

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()

    val currentRoute = navController
        .currentBackStackEntryAsState().value
        ?.destination?.route

    Scaffold(
        bottomBar = {
            CustomBottomNavBar(
                currentRoute = currentRoute,
                onItemSelected = { route ->
                    if (route != currentRoute) {
                        navController.navigate(route) {
                            popUpTo(Screen.Home.route) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                }
            )
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(padding)
        ) {
            composable(Screen.Home.route) {
                HomeScreen(
                    onNavigate = { route ->
                        navController.navigate(route)
                    }
                )
            }
            composable(Screen.Premium.route) {
                PremiumScreen() // stub for now
            }
            composable(Screen.Tournaments.route) {
                TournamentsScreen()
            }
            composable(Screen.Rankings.route) {
                RankingsScreen()
            }
            composable(Screen.Favourites.route) {
                FavouriteTeamScreen()
            }
            composable(Screen.Profile.route) {
                ProfileScreen()
            }
        }
    }
}

@Composable
fun ProfileScreen() {
    TODO("Not yet implemented")
}

@Composable
fun FavouriteTeamScreen() {
    TODO("Not yet implemented")
}

@Composable
fun RankingsScreen() {
    TODO("Not yet implemented")
}

@Composable
fun TournamentsScreen() {
    TODO("Not yet implemented")
}

@Composable
fun PremiumScreen() {
    TODO("Not yet implemented")
}
