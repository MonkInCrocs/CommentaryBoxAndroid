package com.example.commentarybox.presentation.ui.screens.home

import com.example.commentarybox.domain.models.Match

fun Match.toUiModel(): MatchSummary {
    return MatchSummary(
        id = matchId.toString(),
        teamA = TeamMini(
            name = teamAShort,
            shortName = teamAShort
        ),
        teamB = TeamMini(
            name = teamBShort,
            shortName = teamBShort
        ),
        scoreA = scoreA,
        oversA = oversA,
        scoreB = scoreB,
        oversB = oversB,
        requiredRuns = null,
        striker = null,
        bowler = null,
        startTime = startTime,
        venueName = venueName,
        venueCity = venueCity,
        isLive = isLive
    )
}
