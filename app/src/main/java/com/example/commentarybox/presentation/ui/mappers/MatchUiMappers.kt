package com.example.commentarybox.presentation.ui.mappers

import com.example.commentarybox.domain.models.Match
import com.example.commentarybox.presentation.ui.screens.home.LiveMatchUi
import com.example.commentarybox.presentation.ui.screens.home.TeamMini
import com.example.commentarybox.presentation.ui.screens.home.UpcomingMatchUi

fun Match.toLiveMatchUi(): LiveMatchUi {
    return LiveMatchUi(
        id = id,
        teamA = TeamMini(teamA, teamA.take(3)),
        teamAName = teamA,
        teamALogoKey = teamA.take(3),
        teamB = TeamMini(teamB, teamB.take(3)),
        teamBName = teamB,
        teamBLogoKey = teamB.take(3),
        scoreA = scoreA,
        oversA = oversA,
        scoreB = scoreB,
        oversB = oversB,
        requiredRuns = if (isLive) "Live" else "",
        striker = if (isLive) "—" else "",
        bowler = if (isLive) "—" else "",
        startTime = startTime,
        venue = venue,
        isLive = isLive
    )
}

fun Match.toUpcomingMatchUi(): UpcomingMatchUi {
    return UpcomingMatchUi(
        teamAName = teamA,
        teamAShortName = teamA.take(3),
        teamALogoKey = teamA.take(3),
        teamBName = teamB,
        teamBShortName = teamB.take(3),
        teamBLogoKey = teamB.take(3),
        matchDate = startTime,
        matchTime = startTime,
        venue = venue
    )
}
