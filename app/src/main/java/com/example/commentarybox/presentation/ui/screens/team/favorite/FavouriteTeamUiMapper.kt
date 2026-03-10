package com.example.commentarybox.presentation.ui.screens.team.favorite

import com.example.commentarybox.domain.models.DBUpcomingMatch
import com.example.commentarybox.domain.models.PreviousMatch
import com.example.commentarybox.domain.models.Player
import com.example.commentarybox.domain.models.Team

fun Team.toTeamUi(
    players: List<Player>,
    upcomingMatches: List<DBUpcomingMatch>,
    previousMatches: List<PreviousMatch>
): TeamUi {
    return TeamUi(
        id = id,
        name = name,
        shortCode = shortName.orEmpty(),
        logoUrl = logoUrl ?: "",
        players = players,
        upcomingMatches = upcomingMatches,
        previousMatches = previousMatches
    )
}