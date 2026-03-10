package com.example.commentarybox.presentation.ui.screens.home

import com.example.commentarybox.domain.models.Match
import com.example.commentarybox.domain.utils.formatMatchDate

fun Match.toUiModel(): MatchSummary {
    return MatchSummary(
        id = matchId.toString(),
        matchName = matchName,
        series = series,
        teamA = teamA?.let {
            TeamMini(
                name = it.name ?: "",
                shortName = it.teamCode ?: ""
            )
        },
        teamB = teamB?.let {
            TeamMini(
                name = it.name ?: "",
                shortName = it.teamCode ?: ""
            )
        },
        venueName = venueName,
        umpires = umpires,
        referees = referees,
        startTime = startTime.formatMatchDate(),
        isLive = isLive,
        isUpcoming = isUpcoming
    )
}

