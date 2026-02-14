package com.example.commentarybox.presentation.navigation

sealed class Screen(val route: String) {
    // BOTTOM NAVIGATION SCREENS
    object Home : Screen("home")
    object Tournaments : Screen("tournaments")
    object Rankings : Screen("rankings")
    object Favourites : Screen("favourites")
    object Profile : Screen("profile")

    // MAIN FEATURE SCREENS
    object PlayerComparison : Screen("player_comparison")
    object TopPerformers : Screen("top_performers")
    object InsightCentre : Screen("insight")
    object InterestingFacts : Screen("interesting_facts")

    object Teams : Screen("teams")

    // DETAIL SCREENS WITH PARAMETERS
    object TournamentDetails : Screen("tournament/{tournamentId}") {
        fun createRoute(tournamentId: String) = "tournament/$tournamentId"
    }

    object MatchDetails : Screen("match/{matchId}") {
        fun createRoute(matchId: Int) = "match/$matchId"
    }

    object PlayerDetails : Screen("player/{playerId}") {
        fun createRoute(playerId: String) = "player/$playerId"
    }

    object PlayerList : Screen("players/{teamId}") {
        fun createRoute(teamId: String) = "players/$teamId"
    }

    // TEAM SCREENS
    object TeamList : Screen("team_list")
}
