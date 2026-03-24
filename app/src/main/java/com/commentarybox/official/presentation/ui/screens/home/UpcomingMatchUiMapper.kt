package com.commentarybox.official.presentation.ui.screens.home

import com.commentarybox.official.domain.models.Match
import com.commentarybox.official.presentation.ui.screens.home.UpcomingMatchUi
import com.commentarybox.official.presentation.ui.theme.TeamThemeProvider
import com.commentarybox.official.domain.utils.formatMatchDate
import com.commentarybox.official.domain.utils.formatMatchTime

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

