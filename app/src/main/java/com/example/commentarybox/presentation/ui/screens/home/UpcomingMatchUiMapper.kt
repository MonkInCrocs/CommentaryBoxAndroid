package com.example.commentarybox.presentation.ui.screens.home

import com.example.commentarybox.domain.models.Match
import com.example.commentarybox.presentation.ui.screens.home.UpcomingMatchUi
import com.example.commentarybox.presentation.ui.theme.TeamThemeProvider

fun Match.toUpcomingMatchUi(): UpcomingMatchUi {
    val teamAShort = teamA?.shortName.orEmpty()
    val teamBShort = teamB?.shortName.orEmpty()

    return UpcomingMatchUi(
        matchId = matchId,

        teamAName = teamA?.name.orEmpty(),
        teamAShortName = teamAShort,
        teamALogoKey = teamA?.logoUrl,
        teamAColor = TeamThemeProvider.teamColor(teamAShort),

        teamBName = teamB?.name.orEmpty(),
        teamBShortName = teamBShort,
        teamBLogoKey = teamB?.logoUrl,
        teamBColor = TeamThemeProvider.teamColor(teamBShort),

        // since startTime is single field in domain
        matchDate = startTime,
        matchTime = startTime,

        venueName = venueName
    )
}

