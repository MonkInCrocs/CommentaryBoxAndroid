package com.example.commentarybox.presentation.ui.screens.team.favorite

import com.example.commentarybox.domain.models.Match
import com.example.commentarybox.domain.models.Player
import com.example.commentarybox.domain.models.Team

fun Team.toTeamUi(
    players: List<Player>,
    upcomingMatches: List<Match>,
    previousMatches: List<Match>
): TeamUi {
    return TeamUi(
        id = id,
        name = name,
        shortCode = shortName,
        logoUrl = logoUrl ?: "",
        players = players,
        upcomingMatches = upcomingMatches,
        previousMatches = previousMatches
    )
}