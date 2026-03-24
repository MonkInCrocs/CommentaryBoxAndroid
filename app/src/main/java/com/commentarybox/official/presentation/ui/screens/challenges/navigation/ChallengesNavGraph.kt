//package com.commentarybox.official.presentation.ui.screens.challenges.navigation
//
//import androidx.compose.runtime.Composable
//import androidx.navigation.NavGraphBuilder
//import androidx.navigation.NavHostController
//import androidx.navigation.NavType
//import androidx.navigation.compose.NavHost
//import androidx.navigation.compose.composable
//import androidx.navigation.navArgument
//import com.commentarybox.official.presentation.ui.screens.challenges.daily.DailyChallengeScreen
//import com.commentarybox.official.presentation.ui.screens.challenges.history.ChallengeHistoryScreen
//import com.commentarybox.official.presentation.ui.screens.challenges.home.MiniChallengesScreen
//import com.commentarybox.official.presentation.ui.screens.quiz.QuizScreen
//
///**
// * Internal Navigation Graph for Challenges Module
// * This is separate from main app navigation
// */
//@Composable
//fun ChallengesNavGraph(
//    navController: NavHostController,
//    onExitChallenges: () -> Unit = {}  // Callback to exit challenges module
//) {
//    NavHost(
//        navController = navController,
//        startDestination = ChallengesRoute.MiniChallengesList.route
//    ) {
//        // Mini Challenges List
//        composable(route = ChallengesRoute.MiniChallengesList.route) {
//            MiniChallengesScreen(
//                onNavigateBack = onExitChallenges,  // Exit challenges module
//                onChallengeClick = { challengeId ->
//                    navController.navigate(
//                        ChallengesRoute.Quiz.createRoute(challengeId)
//                    )
//                },
//                onNavigateToHistory = {
//                    navController.navigate(ChallengesRoute.ChallengeHistory.route)
//                }
//            )
//        }
//
//        // Daily Challenge
//        composable(route = ChallengesRoute.DailyChallenge.route) {
//            DailyChallengeScreen(
//                onNavigateBack = { navController.navigateUp() }
//            )
//        }
//
//        // Quiz Screen
//        composable(
//            route = ChallengesRoute.Quiz.route,
//            arguments = listOf(
//                navArgument(ChallengesRoute.Quiz.ARG_CHALLENGE_ID) {
//                    type = NavType.StringType
//                }
//            )
//        ) { backStackEntry ->
//            val challengeId = backStackEntry.arguments?.getString(
//                ChallengesRoute.Quiz.ARG_CHALLENGE_ID
//            ) ?: ""
//
//            QuizScreen(
//                challengeId = challengeId,
//                onNavigateBack = { navController.navigateUp() },
//                onQuizComplete = { score ->
//                    // Go back to mini challenges list
//                    navController.popBackStack(
//                        route = ChallengesRoute.MiniChallengesList.route,
//                        inclusive = false
//                    )
//                }
//            )
//        }
//
//        // Challenge History
//        composable(route = ChallengesRoute.ChallengeHistory.route) {
//            ChallengeHistoryScreen(
//                onNavigateBack = { navController.navigateUp() },
//                onChallengeClick = { challengeId ->
//                    // Optional: navigate to challenge detail or replay
//                }
//            )
//        }
//    }
//}