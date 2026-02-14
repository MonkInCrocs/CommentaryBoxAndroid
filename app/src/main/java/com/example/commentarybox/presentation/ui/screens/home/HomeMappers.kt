package com.example.commentarybox.presentation.ui.screens.home

import com.example.commentarybox.domain.models.Match

fun Match.toUiModel(): MatchSummary {
    return MatchSummary(
        id = matchId.toString(),
        matchName = matchName,
        series = series,
        teamA = teamA?.let {
            TeamMini(
                name = it.name,
                shortName = it.shortName
            )
        },
        teamB = teamB?.let {
            TeamMini(
                name = it.name,
                shortName = it.shortName
            )
        },
        venueName = venueName,
        umpires = umpires,
        referees = referees,
        startTime = startTime,
        isLive = isLive,
        isUpcoming = isUpcoming
    )
}

