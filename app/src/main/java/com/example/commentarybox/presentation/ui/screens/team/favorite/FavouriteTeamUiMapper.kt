package com.example.commentarybox.presentation.ui.screens.team.favorite

import com.example.commentarybox.domain.models.Match
import com.example.commentarybox.domain.models.Player
import com.example.commentarybox.domain.models.Team

fun Team.toTeamUi(): TeamUi {
    val upcomingMatches = emptyList<Match>()
    val previousMatches = emptyList<Match>()
    val players = emptyList<Player>()
    return TeamUi(
        id = id,
        name = name,
        shortCode = shortCode,
        logoUrl = logoUrl,
        players = players,
        upcomingMatches = upcomingMatches,
        previousMatches = previousMatches
    )
}