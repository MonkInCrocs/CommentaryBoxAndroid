package com.commentarybox.official.presentation.ui.screens.team.favorite

import com.commentarybox.official.domain.models.DBUpcomingMatch
import com.commentarybox.official.domain.models.PreviousMatch
import com.commentarybox.official.domain.models.Player
import com.commentarybox.official.domain.models.Team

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