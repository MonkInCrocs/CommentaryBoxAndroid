package com.example.commentarybox.presentation.ui.mappers

import com.example.commentarybox.domain.models.*
import com.example.commentarybox.presentation.ui.screens.home.LiveMatchUi
import com.example.commentarybox.presentation.ui.screens.home.LiveSectionItemType
import com.example.commentarybox.presentation.ui.screens.home.UpcomingMatchUi
import com.example.commentarybox.presentation.ui.screens.matchdetails.TeamUi
import com.example.commentarybox.presentation.ui.theme.TeamThemeProvider
import com.example.commentarybox.domain.utils.formatMatchDate
import com.example.commentarybox.domain.utils.formatMatchTime

fun DBLiveMatch.toLiveMatchUi(
    sectionType: LiveSectionItemType = LiveSectionItemType.LIVE
): LiveMatchUi {
    return LiveMatchUi(
        matchId = this.matchId,
        matchType = this.matchType ?: "",
        teamAName = team1Name ?: "Team 1",
        teamAShort = team1?.teamCode ?: "",
        teamALogoKey = team1?.imagePath ?: "",
        teamAColor = TeamThemeProvider.teamColor(team1?.teamCode ?: ""),
        teamBName = team2Name ?: "Team 2",
        teamBShort = team2?.teamCode ?: "",
        teamBLogoKey = team2?.imagePath ?: "",
        teamBColor = TeamThemeProvider.teamColor(team2?.teamCode ?: ""),
        scoreA = team1Runs?.toString() ?: "",
        oversA = team1Overs?.toString() ?: "",
        scoreB = team2Runs?.toString() ?: "",
        oversB = team2Overs?.toString() ?: "",
        requiredRuns = if (live == true) "Live" else "",
        striker = "",
        bowler = "",
        statusNote = status ?: "",
        startTime = startTimeString.formatMatchTime(),
        venueName = venueName ?: "",
        venueCity = "",
        isLive = live == true,
        sectionType = sectionType,
        statusText = if (live == true) "Match In Progress" else "Match Completed"
    )
}

fun PreviousMatch.toLiveMatchUi(
    sectionType: LiveSectionItemType = LiveSectionItemType.RECENTLY_FINISHED
): LiveMatchUi {
    return LiveMatchUi(
        matchId = this.matchId,
        matchType = this.matchType ?: "",
        teamAName = team1Name ?: "Team 1",
        teamAShort = team1?.teamCode ?: "",
        teamALogoKey = team1?.imagePath ?: "",
        teamAColor = TeamThemeProvider.teamColor(team1?.teamCode ?: ""),
        teamBName = team2Name ?: "Team 2",
        teamBShort = team2?.teamCode ?: "",
        teamBLogoKey = team2?.imagePath ?: "",
        teamBColor = TeamThemeProvider.teamColor(team2?.teamCode ?: ""),
        scoreA = team1Runs?.toString() ?: "",
        oversA = team1Overs?.toString() ?: "",
        scoreB = team2Runs?.toString() ?: "",
        oversB = team2Overs?.toString() ?: "",
        requiredRuns = note ?: "",
        striker = "",
        bowler = "",
        statusNote = status ?: "",
        startTime = startTimeString.formatMatchTime(),
        venueName = venueName ?: "",
        venueCity = "",
        isLive = false,
        sectionType = sectionType,
        statusText = "Match Completed"
    )
}

fun DBUpcomingMatch.toUpcomingMatchUi(): UpcomingMatchUi {
    return UpcomingMatchUi(
        matchId = this.matchId,
        matchType = this.matchType,
        teamAName = team1Name ?: "Team 1",
        teamAShortName = team1?.teamCode ?: "",
        teamALogoKey = team1?.imagePath ?: "",
        teamAColor = TeamThemeProvider.teamColor(team1?.teamCode ?: ""),
        teamBName = team2Name ?: "Team 2",
        teamBShortName = team2?.teamCode ?: "",
        teamBLogoKey = team2?.imagePath ?: "",
        teamBColor = TeamThemeProvider.teamColor(team2?.teamCode ?: ""),
        matchDate = startTimeString.formatMatchDate(),
        matchTime = startTimeString.formatMatchTime(),
        venueName = venueName ?: ""
    )
}

fun Team.toUi(): TeamUi =
    TeamUi(
        id = id,
        name = name,
        logoUrl = imagePath,
        teamType = "INTERNATIONAL"
    )