package com.example.commentarybox.presentation.ui.screens.home

import com.example.commentarybox.domain.models.Match
import com.example.commentarybox.presentation.ui.screens.home.UpcomingMatchUi
import com.example.commentarybox.presentation.ui.theme.TeamThemeProvider
import com.example.commentarybox.domain.utils.formatMatchDate
import com.example.commentarybox.domain.utils.formatMatchTime

fun Match.toUpcomingMatchUi(): UpcomingMatchUi {
    val teamAShort = teamA?.teamCode.orEmpty()
    val teamBShort = teamB?.teamCode.orEmpty()

    return UpcomingMatchUi(
        matchId = matchId,
        matchType = matchType ?: "T20I",

        teamAName = teamA?.name.orEmpty(),
        teamAShortName = teamA?.teamCode.orEmpty(),
        teamALogoKey = teamA?.imagePath,
        teamAColor = TeamThemeProvider.teamColor(teamA?.teamCode.orEmpty()),

        teamBName = teamB?.name.orEmpty(),
        teamBShortName = teamB?.teamCode.orEmpty(),
        teamBLogoKey = teamB?.imagePath,
        teamBColor = TeamThemeProvider.teamColor(teamB?.teamCode.orEmpty()),

        // since startTime is single field in domain
        matchDate = startTime.formatMatchDate(),
        matchTime = startTime.formatMatchTime(),

        venueName = venueName
    )
}

