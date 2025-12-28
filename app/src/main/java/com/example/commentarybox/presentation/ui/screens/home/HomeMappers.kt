package com.example.commentarybox.presentation.ui.screens.home

import com.example.commentarybox.domain.models.Match

fun Match.toUiModel(): MatchSummary {
    return MatchSummary(
        id = id,
        teamA = TeamMini(
            name = teamA,
            shortName = teamA.take(3)
        ),
        teamB = TeamMini(
            name = teamB,
            shortName = teamB.take(3)
        ),
        scoreA = scoreA,
        oversA = oversA,
        scoreB = scoreB,
        oversB = oversB,
        requiredRuns = null,
        striker = null,
        bowler = null,
        startTime = startTime,
        venue = venue,
        isLive = isLive
    )
}
