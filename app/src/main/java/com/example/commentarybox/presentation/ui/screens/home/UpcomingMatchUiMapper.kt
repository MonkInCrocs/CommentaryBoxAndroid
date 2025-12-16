package com.example.commentarybox.presentation.ui.screens.home

import com.example.commentarybox.domain.models.Match
import com.example.commentarybox.presentation.ui.screens.home.UpcomingMatchUi

fun Match.toUpcomingMatchUi(): UpcomingMatchUi {
    return UpcomingMatchUi(
        teamAName = teamA,
        teamAShortName = teamA.take(3),
        teamALogoKey = teamA.take(3),

        teamBName = teamB,
        teamBShortName = teamB.take(3),
        teamBLogoKey = teamB.take(3),

        matchDate = startTime ?: "",
        matchTime = startTime ?: "",
        venue = venue ?: ""
    )
}
