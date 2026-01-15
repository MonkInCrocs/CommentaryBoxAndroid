package com.example.commentarybox.presentation.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.commentarybox.presentation.ui.components.navigation.CustomBottomNavBar
import com.example.commentarybox.presentation.ui.screens.home.HomeScreen
import com.example.commentarybox.presentation.ui.screens.matchdetails.MatchDetailsScreen
import com.example.commentarybox.presentation.ui.screens.matchdetails.MatchDetailsUiState
import com.example.commentarybox.presentation.ui.screens.matchdetails.MatchDetailsViewModel
import com.example.commentarybox.presentation.ui.screens.matchdetails.MatchTab
import com.example.commentarybox.presentation.ui.screens.rankings.RankingFormat
import com.example.commentarybox.presentation.ui.screens.rankings.RankingsScreen
import com.example.commentarybox.presentation.ui.screens.rankings.RankingsViewModel
import com.example.commentarybox.presentation.ui.screens.tournaments.TournamentCategory
import com.example.commentarybox.presentation.ui.screens.tournaments.TournamentsScreen
import com.example.commentarybox.presentation.ui.screens.player.details.TeamsScreen

/**
 * COMPLETE APP NAVIGATION GRAPH
 *
 * Bottom Navigation + Feature Screens combined
 */
@Composable
fun AppNavGraph() {
    val navController = rememberNavController()

    val currentRoute = navController
        .currentBackStackEntryAsState().value
        ?.destination?.route

    Scaffold(
        bottomBar = {
            if (shouldShowBottomBar(currentRoute)) {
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
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(padding)
        ) {

            // ==========================================
            // BOTTOM NAVIGATION SCREENS
            // ==========================================

            composable(Screen.Home.route) {
                HomeScreen(
                    onNavigateToTeams = {
                        navController.navigate(Screen.TeamList.route)
                    },
                    onNavigateToFavorites = {
                        navController.navigate(Screen.Favourites.route)
                    },
                    onNavigateToComparison = {
                        navController.navigate(Screen.PlayerComparison.route)
                    },
                    onNavigateToPerformers = {
                        navController.navigate(Screen.TopPerformers.route)
                    },
                    onNavigateToRankings = {
                        navController.navigate(Screen.Rankings.route)
                    },
                    onNavigateToInsights = {
                        navController.navigate(Screen.InsightCentre.route)
                    },
                    onNavigateToMatchDetails = { matchId ->
                        navController.navigate(Screen.MatchDetails.createRoute(matchId))
                    }
                )
            }

            composable(Screen.Tournaments.route) {
                var selectedCategory by rememberSaveable {
                    mutableStateOf(TournamentCategory.ALL)
                }
                TournamentsScreen(
                    sections = listOf(),
                    selectedCategory = selectedCategory,
                    onCategorySelected = {newCategory ->
                        selectedCategory = newCategory
                    }
                )
            }

            composable(Screen.Rankings.route) {
                val viewModel: RankingsViewModel = hiltViewModel()
                val ui by viewModel.uiState.collectAsState()
                LaunchedEffect(Unit) { viewModel.loadRankings(RankingFormat.TEST) }
                RankingsScreen(
                    teams = ui.teams,
                    players = ui.players,
                    selectedFormat = ui.selectedFormat,
                    onFormatChange = {format ->
                        viewModel.loadRankings(format)
                    }
                )
            }

            composable(Screen.Favourites.route) {
                FavouritesScreenPlaceholder(
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.Profile.route) {
                ProfileScreenPlaceholder(
                    onBack = { navController.popBackStack() }
                )
            }

            // ==========================================
            // FEATURE SCREENS
            // ==========================================

            composable(Screen.TeamList.route) {
                TeamsScreen(
                    onTeamClick = { team ->
                        navController.navigate(Screen.PlayerList.createRoute(team.id.toString()))
                    },
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.PlayerComparison.route) {
                PlayerComparisonScreenPlaceholder(
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.TopPerformers.route) {
                TopPerformersScreenPlaceholder(
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.InsightCentre.route) {
                InsightCentreScreenPlaceholder(
                    onBack = { navController.popBackStack() },
                    onInterestingFactsClick = {
                        navController.navigate(Screen.InterestingFacts.route)
                    }
                )
            }

            composable(Screen.InterestingFacts.route) {
                InterestingFactsScreenPlaceholder(
                    onBack = { navController.popBackStack() }
                )
            }

            // ==========================================
            // DETAIL SCREENS WITH PARAMETERS
            // ==========================================

            composable(
                route = Screen.TournamentDetails.route,
                arguments = listOf(navArgument("tournamentId") { type = NavType.StringType })
            ) { backStackEntry ->
                val tournamentId = backStackEntry.arguments?.getString("tournamentId") ?: ""
                TournamentDetailsScreenPlaceholder(
                    tournamentId = tournamentId,
                    onBack = { navController.popBackStack() }
                )
            }

            composable(
                route = Screen.MatchDetails.route,
                arguments = listOf(navArgument("matchId") { type = NavType.IntType })
            ) { backStackEntry ->
                val matchId = backStackEntry.arguments?.getInt("matchId") ?: 0
                val viewModel: MatchDetailsViewModel = hiltViewModel()
                LaunchedEffect(matchId) {
                    viewModel.loadMatch(matchId)
                }
                MatchDetailsScreen(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() }
                )
            }

            composable(
                route = Screen.PlayerDetails.route,
                arguments = listOf(navArgument("playerId") { type = NavType.StringType })
            ) { backStackEntry ->
                val playerId = backStackEntry.arguments?.getString("playerId") ?: ""
                PlayerDetailsScreenPlaceholder(
                    playerId = playerId,
                    onBack = { navController.popBackStack() }
                )
            }

            composable(
                route = Screen.PlayerList.route,
                arguments = listOf(navArgument("teamId") { type = NavType.StringType })
            ) { backStackEntry ->
                val teamId = backStackEntry.arguments?.getString("teamId") ?: ""
                PlayerListScreenPlaceholder(
                    teamId = teamId,
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}

private fun shouldShowBottomBar(currentRoute: String?): Boolean {
    return when (currentRoute) {
        Screen.Home.route,
        Screen.Tournaments.route,
        Screen.Rankings.route,
        Screen.Favourites.route,
        Screen.Profile.route -> true
        else -> false
    }
}

// ==========================================
// PLACEHOLDER SCREENS
// ==========================================

@Composable
fun RankingsScreenPlaceholder(onBack: () -> Unit) {
    PlaceholderScreenWithBack("Team Rankings", onBack)
}

@Composable
fun FavouritesScreenPlaceholder(onBack: () -> Unit) {
    PlaceholderScreenWithBack("Favourite Team", onBack)
}

@Composable
fun ProfileScreenPlaceholder(onBack: () -> Unit) {
    PlaceholderScreenWithBack("Profile", onBack)
}

@Composable
fun TeamListScreenPlaceholder(onBack: () -> Unit, onTeamClick: (String) -> Unit) {
    PlaceholderScreenWithBack("Team List", onBack)
}

@Composable
fun PlayerComparisonScreenPlaceholder(onBack: () -> Unit) {
    PlaceholderScreenWithBack("Player Comparison", onBack)
}

@Composable
fun TopPerformersScreenPlaceholder(onBack: () -> Unit) {
    PlaceholderScreenWithBack("Top Performers", onBack)
}

@Composable
fun ArchiveScreenPlaceholder(onBack: () -> Unit) {
    PlaceholderScreenWithBack("Archives", onBack)
}

@Composable
fun InsightCentreScreenPlaceholder(onBack: () -> Unit, onInterestingFactsClick: () -> Unit) {
    PlaceholderScreenWithBack("Insight Centre", onBack)
}

@Composable
fun InterestingFactsScreenPlaceholder(onBack: () -> Unit) {
    PlaceholderScreenWithBack("Interesting Facts", onBack)
}

@Composable
fun TournamentDetailsScreenPlaceholder(tournamentId: String, onBack: () -> Unit) {
    PlaceholderScreenWithBack("Tournament: $tournamentId", onBack)
}

@Composable
fun MatchDetailsScreenPlaceholder(matchId: String, onBack: () -> Unit) {
    PlaceholderScreenWithBack("Match: $matchId", onBack)
}

@Composable
fun PlayerDetailsScreenPlaceholder(playerId: String, onBack: () -> Unit) {
    PlaceholderScreenWithBack("Player: $playerId", onBack)
}

@Composable
fun PlayerListScreenPlaceholder(teamId: String, onBack: () -> Unit) {
    PlaceholderScreenWithBack("Players of: $teamId", onBack)
}

// Helper Composables
@Composable
private fun PlaceholderScreen(title: String) {
    androidx.compose.foundation.layout.Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = androidx.compose.ui.Alignment.Center
    ) {
        androidx.compose.material3.Text(
            text = title,
            color = androidx.compose.ui.graphics.Color.White,
            fontSize = 20.sp
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PlaceholderScreenWithBack(title: String, onBack: () -> Unit) {
    Scaffold(
        topBar = {
            androidx.compose.material3.TopAppBar(
                title = { androidx.compose.material3.Text(title) },
                navigationIcon = {
                    androidx.compose.material3.IconButton(onClick = onBack) {
                        androidx.compose.material3.Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                colors = androidx.compose.material3.TopAppBarDefaults.topAppBarColors(
                    containerColor = androidx.compose.ui.graphics.Color.Black,
                    titleContentColor = androidx.compose.ui.graphics.Color.White,
                    navigationIconContentColor = androidx.compose.ui.graphics.Color.White
                )
            )
        },
        containerColor = androidx.compose.ui.graphics.Color.Black
    ) { padding ->
        androidx.compose.foundation.layout.Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentAlignment = androidx.compose.ui.Alignment.Center
        ) {
            androidx.compose.material3.Text(
                text = "$title\n\nComing Soon!",
                color = androidx.compose.ui.graphics.Color.White,
                fontSize = 18.sp,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
        }
    }
}