//package com.commentarybox.official.presentation.ui.screens.challenges.navigation
//
///**
// * Internal navigation routes for Challenges module
// */
//sealed class ChallengesRoute(val route: String) {
//    // List screens
//    object MiniChallengesList : ChallengesRoute("mini_challenges_list")
//    object DailyChallenge : ChallengesRoute("daily_challenge")
//    object ChallengeHistory : ChallengesRoute("challenge_history")
//
//    // Quiz with parameter
//    data object Quiz : ChallengesRoute("quiz/{challengeId}") {
//        fun createRoute(challengeId: String) = "quiz/$challengeId"
//        const val ARG_CHALLENGE_ID = "challengeId"
//    }
//}