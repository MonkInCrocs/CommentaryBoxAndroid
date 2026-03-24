package com.commentarybox.official.presentation.navigation

import com.commentarybox.official.presentation.navigation.Screen
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.statusBars
import androidx.compose.material3.CircularProgressIndicator
import io.github.jan.supabase.auth.status.SessionStatus
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.commentarybox.official.data.supabase.SupabaseClient
import io.github.jan.supabase.auth.auth
import com.commentarybox.official.presentation.ui.components.navigation.CustomBottomNavBar
import com.commentarybox.official.presentation.ui.screens.auth.LoginScreen
import com.commentarybox.official.presentation.ui.screens.home.HomeScreen
import com.commentarybox.official.presentation.ui.screens.matchdetails.MatchDetailsScreen
import com.commentarybox.official.presentation.ui.screens.matchdetails.MatchDetailsUiState
import com.commentarybox.official.presentation.ui.screens.matchdetails.MatchDetailsViewModel
import com.commentarybox.official.presentation.ui.screens.matchdetails.MatchTab
import com.commentarybox.official.domain.models.Player
import com.commentarybox.official.presentation.ui.screens.rankings.RankingFormat
import com.commentarybox.official.presentation.ui.screens.rankings.RankingsScreen
import com.commentarybox.official.presentation.ui.screens.rankings.RankingsViewModel
import com.commentarybox.official.presentation.ui.screens.tournaments.TournamentCategory
import com.commentarybox.official.presentation.ui.screens.tournaments.TournamentsScreen
import com.commentarybox.official.presentation.ui.screens.insight.rules.RulesTableScreen
import com.commentarybox.official.presentation.ui.screens.insight.facts.FactsTableScreen
import com.commentarybox.official.presentation.ui.screens.insight.venues.VenuesTableScreen
import com.commentarybox.official.presentation.ui.screens.tournaments.TournamentMatchListScreen
import com.commentarybox.official.presentation.ui.screens.insight.InsightCentreScreen
import com.commentarybox.official.presentation.ui.screens.insight.InsightDummyData
import com.commentarybox.official.presentation.ui.screens.insight.rules.RuleDetailScreen
import com.commentarybox.official.presentation.ui.screens.insight.facts.InterestingFactsScreen
import com.commentarybox.official.presentation.ui.screens.insight.facts.InterestingFactDisplay
import com.commentarybox.official.presentation.ui.screens.insight.facts.FactCategory
import com.commentarybox.official.presentation.ui.screens.insight.venues.VenueDetailScreen
import com.commentarybox.official.presentation.ui.screens.team.details.TeamHomeScreen
import com.commentarybox.official.presentation.ui.screens.team.details.TeamGridScreen
import com.commentarybox.official.presentation.ui.screens.team.details.TeamDetailsScreen
import com.commentarybox.official.presentation.ui.screens.player.details.PlayerDetailsScreen
import com.commentarybox.official.presentation.ui.screens.player.details.PlayerListScreen
import com.commentarybox.official.presentation.ui.screens.challenges.home.MiniChallengesScreen
import com.commentarybox.official.presentation.ui.screens.challenges.gameplay.MiniChallengeGameScreen


/**
 * COMPLETE APP NAVIGATION GRAPH
 *
 * Bottom Navigation + Feature Screens combined
 */
@Composable
fun AppNavGraph() {
    val navController = rememberNavController()

    val currentBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStackEntry?.destination?.route

    // Auth State Check using sessionStatus flow for robust persistence
    val sessionStatus by SupabaseClient.client.auth.sessionStatus.collectAsState(SessionStatus.Initializing)
    
    // Determine session and loading state
    val session = (sessionStatus as? SessionStatus.Authenticated)?.session
    val isInitialized = sessionStatus !is SessionStatus.Initializing
    
    val startDestination = if (session == null) Screen.Login.route else Screen.Home.route

    if (!isInitialized) {
        // App-wide loading screen while verifying session
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(color = Color(0xFFF9EA32))
        }
        return
    }

    Scaffold(
        containerColor = Color.Black,
        bottomBar = {
            if (shouldShowBottomBar(currentRoute)) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding())
                ) {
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
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = startDestination,
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = padding.calculateBottomPadding())
        ) {
            
            // ==========================================
            // AUTH SCREENS
            // ==========================================
            
            composable(Screen.Login.route) {
                LoginScreen(
                    onSignInSuccess = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    }
                )
            }

            // ==========================================
            // BOTTOM NAVIGATION SCREENS
            // ==========================================

            composable(Screen.Home.route) {
                HomeScreen(
                    navController = navController,
                    onNavigateToTeams = {
                        navController.navigate(Screen.TeamList.route)
                    },
                    onNavigateToFavorites = {
                        navController.navigate(Screen.Favourites.route)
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
                    onNavigateToMiniChallenges = {
                        navController.navigate(Screen.MiniChallenges.route)
                    },
                    onNavigateToTournaments = {
                        navController.navigate(Screen.Tournaments.route)
                    },
                    onNavigateToMatchDetails = { matchId ->
                        navController.navigate(Screen.MatchDetails.createRoute(matchId))
                    }
                )
            }

            composable(Screen.Tournaments.route) {
                val viewModel: com.commentarybox.official.presentation.ui.screens.tournaments.TournamentsViewModel = hiltViewModel()
                val upcomingMatches by viewModel.upcomingMatches.collectAsStateWithLifecycle()
                val previousMatches by viewModel.previousMatches.collectAsStateWithLifecycle()
                val pointsTables by viewModel.pointsTables.collectAsStateWithLifecycle()
                val isLoading by viewModel.isLoading.collectAsStateWithLifecycle()
                val error by viewModel.error.collectAsStateWithLifecycle()
                
                TournamentsScreen(
                    upcomingMatches = upcomingMatches,
                    previousMatches = previousMatches,
                    pointsTables = pointsTables,
                    isLoading = isLoading,
                    error = error,
                    onMatchClick = { matchId ->
                        navController.navigate(Screen.MatchDetails.createRoute(matchId))
                    }
                )
            }

            composable(Screen.Rankings.route) {
                val viewModel: RankingsViewModel = hiltViewModel()
                val ui by viewModel.uiState.collectAsState()
                LaunchedEffect(Unit) { viewModel.loadRankings(RankingFormat.TEST) }
                RankingsScreen(
                    teams = ui.teams,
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
                val viewModel: com.commentarybox.official.presentation.ui.screens.profile.ProfileViewModel = hiltViewModel()
                com.commentarybox.official.presentation.ui.screens.profile.ProfileDashboard(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() }
                )
            }

            // ==========================================
            // FEATURE SCREENS
            // ==========================================

            composable(Screen.TeamList.route) {
                TeamHomeScreen(
                    onBack = { navController.popBackStack() },
                    onTeamTypeSelected = { teamType ->
                        navController.navigate(Screen.TeamGrid.createRoute(teamType))
                    }
                )
            }

            composable(
                route = Screen.TeamGrid.route,
                arguments = listOf(navArgument("teamType") { type = NavType.StringType })
            ) { backStackEntry ->
                val teamType = backStackEntry.arguments?.getString("teamType") ?: ""
                TeamGridScreen(
                    teamType = teamType,
                    onBack = { navController.popBackStack() },
                    onTeamClick = { team ->
                        navController.navigate(Screen.TeamView.createRoute(team.id.toString()))
                    }
                )
            }

            composable(
                route = Screen.TeamView.route,
                arguments = listOf(navArgument("teamId") { type = NavType.StringType })
            ) { backStackEntry ->
                val teamId = backStackEntry.arguments?.getString("teamId") ?: ""
                TeamDetailsScreen(
                    teamId = teamId,
                    onBack = { navController.popBackStack() },
                    onViewSquad = { id ->
                        navController.navigate(Screen.PlayerList.createRoute(id))
                    }
                )
            }

            composable(
                route = Screen.PlayerList.route,
                arguments = listOf(navArgument("teamId") { type = NavType.StringType })
            ) { backStackEntry ->
                val teamId = backStackEntry.arguments?.getString("teamId") ?: ""
                PlayerListScreen(
                    teamId = teamId,
                    onNavigateBack = { navController.popBackStack() },
                    onPlayerClick = { player ->
                        navController.navigate(Screen.PlayerDetails.createRoute(player.id.toString()))
                    }
                )
            }

            composable(
                route = Screen.PlayerDetails.route,
                arguments = listOf(navArgument("playerId") { type = NavType.StringType })
            ) { backStackEntry ->
                val playerId = backStackEntry.arguments?.getString("playerId") ?: ""
                PlayerDetailsScreen(
                    playerId = playerId,
                    onNavigateBack = { navController.popBackStack() }
                )
            }


            composable(Screen.TopPerformers.route) {
                TopPerformersScreenPlaceholder(
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.InsightCentre.route) {
                InsightCentreScreen(
                    onNavigateBack = { navController.popBackStack() },
                    onRulesClick = { navController.navigate(Screen.RulesTable.route) },
                    onFactsClick = { navController.navigate(Screen.InterestingFacts.route) },
                    onVenueClick = { navController.navigate(Screen.VenuesTable.route) }
                )
            }

            composable(Screen.RulesTable.route) {
                RulesTableScreen(
                    onBack = { navController.popBackStack() },
                    onRuleClick = { rule ->
                        navController.navigate("rule_detail/${rule.id}")
                    }
                )
            }

            composable(Screen.FactsTable.route) {
                FactsTableScreen(
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Screen.VenuesTable.route) {
                VenuesTableScreen(
                    onBack = { navController.popBackStack() },
                    onVenueClick = { venue ->
                        navController.navigate("venue_detail/${venue.id}")
                    }
                )
            }

            composable(
                route = "rule_detail/{ruleId}",
                arguments = listOf(navArgument("ruleId") { type = NavType.StringType })
            ) { backStackEntry ->
                val ruleId = backStackEntry.arguments?.getString("ruleId") ?: ""
                val viewModel: com.commentarybox.official.presentation.ui.screens.insight.rules.RulesViewModel = hiltViewModel()
                val uiState by viewModel.uiState.collectAsState()
                
                if (uiState is com.commentarybox.official.presentation.ui.screens.insight.rules.RulesUiState.Success) {
                    val rules = (uiState as com.commentarybox.official.presentation.ui.screens.insight.rules.RulesUiState.Success).rules
                    val rule = rules.find { it.id == ruleId }
                    if (rule != null) {
                        RuleDetailScreen(
                            rule = rule,
                            onNavigateBack = { navController.popBackStack() }
                        )
                    }
                }
            }

            composable(
                route = "venue_detail/{venueId}",
                arguments = listOf(navArgument("venueId") { type = NavType.StringType })
            ) { backStackEntry ->
                val venueId = backStackEntry.arguments?.getString("venueId")?.toIntOrNull() ?: return@composable
                
                val viewModel: com.commentarybox.official.presentation.ui.screens.insight.venues.VenuesViewModel = hiltViewModel()
                val uiState by viewModel.uiState.collectAsState()
                
                if (uiState is com.commentarybox.official.presentation.ui.screens.insight.venues.VenuesUiState.Success) {
                    val venues = (uiState as com.commentarybox.official.presentation.ui.screens.insight.venues.VenuesUiState.Success).venues
                    val venue = venues.find { it.id == venueId }
                    if (venue != null) {
                        VenueDetailScreen(venue = venue, onNavigateBack = { navController.popBackStack() })
                    }
                }
            }

            composable(Screen.InterestingFacts.route) {
                InterestingFactsScreen(
                    onNavigateBack = { navController.popBackStack() }
                )
            }

            composable(Screen.MiniChallenges.route) {
                MiniChallengesScreen(
                    onNavigateBack = { navController.popBackStack() },
                    onChallengeClick = { challenge ->
                        navController.navigate(Screen.MiniChallengeGame.createRoute(challenge.name))
                    }
                )
            }

            composable(
                route = Screen.MiniChallengeGame.route,
                arguments = listOf(navArgument("category") { type = NavType.StringType })
            ) {
                MiniChallengeGameScreen(
                    onNavigateBack = { navController.popBackStack() }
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
        }
    }
}

private fun shouldShowBottomBar(currentRoute: String?): Boolean {
    return when (currentRoute) {
        Screen.Home.route,
        Screen.Tournaments.route,
        Screen.Rankings.route,
        Screen.Profile.route,
        Screen.InterestingFacts.route -> true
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