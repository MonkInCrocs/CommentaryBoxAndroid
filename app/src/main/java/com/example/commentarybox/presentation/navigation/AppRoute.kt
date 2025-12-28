package com.example.commentarybox.presentation.navigation

sealed class AppRoute(val route: String) {

    // Bottom Nav
    data object Home : AppRoute("home")
    data object Tournaments : AppRoute("tournaments")
    data object Rankings : AppRoute("rankings")
    data object Profile : AppRoute("profile")

    // Tournament Flow
    data object TournamentDetails : AppRoute("tournament/{tournamentId}") {
        fun create(tournamentId: String) = "tournament/$tournamentId"
    }

    // Match Flow
    data object MatchDetails : AppRoute("match/{matchId}") {
        fun create(matchId: String) = "match/$matchId"
    }

    // Insight
    data object InsightCentre : AppRoute("insight")
    data object InterestingFacts : AppRoute("interesting_facts")

    // Player Flow
    data object PlayerList : AppRoute("players/{teamId}") {
        fun create(teamId: String) = "players/$teamId"
    }

    data object PlayerDetails : AppRoute("player/{playerId}") {
        fun create(playerId: String) = "player/$playerId"
    }

    data object PlayerComparison : AppRoute("player_comparison")
}
