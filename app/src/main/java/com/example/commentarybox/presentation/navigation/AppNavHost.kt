package com.example.commentarybox.presentation.navigation
//
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.Modifier
//import androidx.navigation.NavHostController
//import androidx.navigation.NavType
//import androidx.navigation.compose.NavHost
//import androidx.navigation.compose.composable
//import androidx.navigation.navArgument
//import com.example.commentarybox.presentation.ui.screens.home.HomeScreen
//import com.example.commentarybox.presentation.ui.screens.insight.InsightCentreScreen
//import com.example.commentarybox.presentation.ui.screens.insight.facts.InterestingFactsScreen
//import com.example.commentarybox.presentation.ui.screens.matchdetails.MatchDetailsScreen
//import com.example.commentarybox.presentation.ui.screens.player.comparison.PlayerComparisonScreen
//import com.example.commentarybox.presentation.ui.screens.player.details.PlayerDetailsScreen
//import com.example.commentarybox.presentation.ui.screens.tournaments.TournamentDetailsScreen
//
//@Composable
//fun AppNavHost(
//    navController: NavHostController,
//    modifier: Modifier = Modifier
//) {
//    NavHost(
//        navController = navController,
//        startDestination = AppRoute.Home.route,
//        modifier = modifier
//    ) {
//        composable(AppRoute.Home.route) {
//            HomeScreen(
//                onNavigate = { route -> navController.navigate(route) }
//            )
//        }
//        composable(AppRoute.InsightCentre.route) {
//            InsightCentreScreen(
//                onNavigateBack = { navController.popBackStack() },
//                onInterestingFactsClick = {
//                    navController.navigate(AppRoute.InterestingFacts.route)
//                }
//            )
//        }
//        composable(AppRoute.InterestingFacts.route) {
//            InterestingFactsScreen(
//                onNavigateBack = { navController.popBackStack() }
//            )
//        }
//        composable(
//            route = AppRoute.TournamentDetails.route,
//            arguments = listOf(navArgument("tournamentId") { type = NavType.StringType })
//        ) {
//            TournamentDetailsScreen(
//                uiState = it.sharedViewModel(), // or hiltViewModel()
//                onTabSelected = {},
//                onTeamClick = {},
//                onBackClick = { navController.popBackStack() }
//            )
//        }
//        composable(
//            route = AppRoute.MatchDetails.route,
//            arguments = listOf(navArgument("matchId") { type = NavType.StringType })
//        ) {
//            MatchDetailsScreen(
//                ui = it.sharedViewModel(), // or hiltViewModel()
//                onBack = { navController.popBackStack() },
//                onTabSelected = {}
//            )
//        }
//        composable(
//            route = AppRoute.PlayerDetails.route,
//            arguments = listOf(navArgument("playerId") { type = NavType.StringType })
//        ) {
////            PlayerDetailsScreen(
////                player = TODO(), // fetched via ViewModel
////                onNavigateBack = { navController.popBackStack() }
////            )
//        }
//        composable(AppRoute.PlayerComparison.route) {
//            PlayerComparisonScreen(
//                onNavigateBack = { navController.popBackStack() }
//            )
//        }
//    }
//}
