package com.example.commentarybox.presentation.ui.screens.home

import com.example.commentarybox.domain.models.Match
import com.example.commentarybox.presentation.ui.screens.home.UpcomingMatchUi
import com.example.commentarybox.presentation.ui.theme.TeamThemeProvider

fun Match.toUpcomingMatchUi(): UpcomingMatchUi {
    return UpcomingMatchUi(
        teamAName = teamA,
        teamAShortName = teamA.take(3),
        teamALogoKey = teamA.take(3),
        teamAColor = TeamThemeProvider.teamColor(teamA),

        teamBName = teamB,
        teamBShortName = teamB.take(3),
        teamBLogoKey = teamB.take(3),
        teamBColor = TeamThemeProvider.teamColor(teamB),

        matchDate = startTime ?: "",
        matchTime = startTime ?: "",
        venue = venue ?: ""
    )
}
