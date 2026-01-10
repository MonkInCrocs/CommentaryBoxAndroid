package com.example.commentarybox.presentation.ui.screens.home

import com.example.commentarybox.domain.models.Match
import com.example.commentarybox.presentation.ui.screens.home.UpcomingMatchUi
import com.example.commentarybox.presentation.ui.theme.TeamThemeProvider

fun Match.toUpcomingMatchUi(): UpcomingMatchUi {
    return UpcomingMatchUi(
        matchId = matchId,
        teamAName = teamAShort,
        teamAShortName = teamAShort,
        teamALogoKey = teamALogo,
        teamAColor = TeamThemeProvider.teamColor(teamAShort),

        teamBName = teamBShort,
        teamBShortName = teamBShort,
        teamBLogoKey = teamBLogo,
        teamBColor = TeamThemeProvider.teamColor(teamBShort),

        matchDate = startTime ?: "",
        matchTime = startTime ?: "",
        venueName = venueName,
        venueCity = venueCity
    )
}
