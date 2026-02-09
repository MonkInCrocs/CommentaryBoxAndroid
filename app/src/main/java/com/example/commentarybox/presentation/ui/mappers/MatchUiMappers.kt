package com.example.commentarybox.presentation.ui.mappers

import com.example.commentarybox.domain.models.Match
import com.example.commentarybox.domain.models.Team
import com.example.commentarybox.presentation.ui.screens.home.LiveMatchUi
import com.example.commentarybox.presentation.ui.screens.home.LiveSectionItemType
import com.example.commentarybox.presentation.ui.screens.home.UpcomingMatchUi
import com.example.commentarybox.presentation.ui.screens.matchdetails.TeamUi
import com.example.commentarybox.presentation.ui.theme.TeamThemeProvider

fun Match.toLiveMatchUi(
    sectionType: LiveSectionItemType
): LiveMatchUi {
    return LiveMatchUi(
        matchId = this.matchId,

        teamAName = teamA?.name ?: "Team A",
        teamAShort = teamA?.shortName ?: "",
        teamALogoKey = teamA?.logoUrl ?: "",
        teamAColor = TeamThemeProvider.teamColor(teamA?.shortName ?: ""),

        teamBName = teamB?.name ?: "Team B",
        teamBShort = teamB?.shortName ?: "",
        teamBLogoKey = teamB?.logoUrl ?: "",
        teamBColor = TeamThemeProvider.teamColor(teamB?.shortName ?: ""),

        scoreA = "",
        oversA = "",
        scoreB = "",
        oversB = "",

        requiredRuns = if (isLive) "Live" else "",
        striker = "",
        bowler = "",
        statusNote = matchName,

        startTime = startTime,
        venueName = venueName,
        venueCity = "",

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
        matchId = this.matchId,

        teamAName = teamA?.name ?: "Team A",
        teamAShortName = teamA?.shortName ?: "",
        teamALogoKey = teamA?.logoUrl ?: "",
        teamAColor = TeamThemeProvider.teamColor(teamA?.shortName ?: ""),

        teamBName = teamB?.name ?: "Team B",
        teamBShortName = teamB?.shortName ?: "",
        teamBLogoKey = teamB?.logoUrl ?: "",
        teamBColor = TeamThemeProvider.teamColor(teamB?.shortName ?: ""),

        matchDate = startTime.substringBefore("T"),
        matchTime = startTime.substringAfter("T").substringBeforeLast(":"),

        venueName = venueName,
        venueCity = ""
    )
}

fun Team.toUi(): TeamUi =
    TeamUi(
        id = id,
        name = name,
        logoUrl = logoUrl,
        teamType = if (isNationalTeam) "INTERNATIONAL" else "IPL"
    )