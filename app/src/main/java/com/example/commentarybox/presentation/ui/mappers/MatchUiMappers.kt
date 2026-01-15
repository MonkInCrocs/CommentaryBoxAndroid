package com.example.commentarybox.presentation.ui.mappers

import com.example.commentarybox.domain.models.Match
import com.example.commentarybox.domain.models.Team
import com.example.commentarybox.presentation.ui.screens.home.LiveMatchUi
import com.example.commentarybox.presentation.ui.screens.home.LiveSectionItemType
import com.example.commentarybox.presentation.ui.screens.home.UpcomingMatchUi
import com.example.commentarybox.presentation.ui.screens.matchdetails.TeamUi
import com.example.commentarybox.presentation.ui.theme.TeamThemeProvider

fun Match.toLiveMatchUi(sectionType: LiveSectionItemType): LiveMatchUi {
    return LiveMatchUi(
        matchId = matchId,
        teamAName = teamA?.name ?: "",
        teamAShort = teamAShort,
        teamALogoKey = teamALogo,
        teamAColor = TeamThemeProvider.teamColor(teamAShort),
        teamBName = teamB?.name ?: "",
        teamBShort = teamBShort,
        teamBLogoKey = teamBLogo,
        teamBColor = TeamThemeProvider.teamColor(teamBShort),
        scoreA = scoreA,
        oversA = oversA,
        scoreB = scoreB,
        oversB = oversB,
        requiredRuns = if (isLive) "Live" else "",
        striker = if (isLive) "—" else "",
        bowler = if (isLive) "—" else "",
        statusNote = note,
        startTime = startTime,
        venueName = venueName,
        venueCity = venueCity,
        isLive = isLive,
        sectionType = sectionType,
        statusText = when (sectionType) {
            LiveSectionItemType.LIVE -> "Match In Progress"
            LiveSectionItemType.RECENTLY_FINISHED -> "Match Completed"
        }
    )
}

fun Match.toUpcomingMatchUi(): UpcomingMatchUi {
    return UpcomingMatchUi(
        matchId = matchId,
        teamAName = teamA?.name ?: "",
        teamAShortName = teamAShort,
        teamALogoKey = teamALogo,
        teamAColor = TeamThemeProvider.teamColor(teamAShort),
        teamBName = teamB?.name ?: "",
        teamBShortName = teamBShort,
        teamBLogoKey = teamBLogo,
        teamBColor = TeamThemeProvider.teamColor(teamBShort),
        matchDate = startTime.substringBefore("T"),
        matchTime = startTime.substringAfter("T").substringBeforeLast(":"),
        venueName = venueName,
        venueCity = venueCity
    )
}

fun Team.toUi(): TeamUi =
    TeamUi(
        name = name,
        shortName = shortCode,
        logoKey = logoUrl
    )