package com.commentarybox.official.presentation.navigation

sealed class Screen(val route: String) {
    // BOTTOM NAVIGATION SCREENS
    object Home : Screen("home")
    object Tournaments : Screen("tournaments")
    object Rankings : Screen("rankings")
    object Favourites : Screen("favourites")
    object Profile : Screen("profile")

    // AUTH SCREENS
    object Login : Screen("login")

    // MAIN FEATURE SCREENS
    object TopPerformers : Screen("top_performers")
    object InsightCentre : Screen("insight")
    object RulesTable : Screen("rules_table")
    object FactsTable : Screen("facts_table")
    object VenuesTable : Screen("venues_table")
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
    object TeamGrid : Screen("team_grid/{teamType}") {
        fun createRoute(teamType: String) = "team_grid/$teamType"
    }
    object TeamView : Screen("team_view/{teamId}") {
        fun createRoute(teamId: String) = "team_view/$teamId"
    }

    // MINI CHALLENGES
    object MiniChallenges : Screen("mini_challenges")
    object MiniChallengeGame : Screen("mini_challenge_game/{category}") {
        fun createRoute(category: String) = "mini_challenge_game/$category"
    }
}
