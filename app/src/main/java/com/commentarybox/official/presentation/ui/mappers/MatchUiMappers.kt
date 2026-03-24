package com.commentarybox.official.presentation.ui.mappers

import com.commentarybox.official.domain.models.*
import com.commentarybox.official.presentation.ui.screens.home.LiveMatchUi
import com.commentarybox.official.presentation.ui.screens.home.LiveSectionItemType
import com.commentarybox.official.presentation.ui.screens.home.UpcomingMatchUi
import com.commentarybox.official.presentation.ui.screens.matchdetails.TeamUi
import com.commentarybox.official.presentation.ui.theme.TeamThemeProvider
import com.commentarybox.official.domain.utils.formatMatchDate
import com.commentarybox.official.domain.utils.formatMatchTime
import com.commentarybox.official.BuildConfig

private fun String?.toSupabaseUrl(): String {
    if (this == null || this.isEmpty()) return ""
    if (this.startsWith("http")) return this
    return "${BuildConfig.SUPABASE_URL}/storage/v1/object/public/logos/$this"
}

fun DBLiveMatch.toLiveMatchUi(
    sectionType: LiveSectionItemType = LiveSectionItemType.LIVE
): LiveMatchUi {
    return LiveMatchUi(
        matchId = this.matchId,
        matchType = this.matchType ?: "",
        teamAName = team1Name ?: "Team 1",
        teamAShort = team1?.teamCode ?: "",
        teamALogoKey = team1?.teamFlag.toSupabaseUrl(),
        teamAColor = TeamThemeProvider.teamColor(team1?.teamCode ?: ""),
        teamBName = team2Name ?: "Team 2",
        teamBShort = team2?.teamCode ?: "",
        teamBLogoKey = team2?.teamFlag.toSupabaseUrl(),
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
        teamALogoKey = team1?.teamFlag.toSupabaseUrl(),
        teamAColor = TeamThemeProvider.teamColor(team1?.teamCode ?: ""),
        teamBName = team2Name ?: "Team 2",
        teamBShort = team2?.teamCode ?: "",
        teamBLogoKey = team2?.teamFlag.toSupabaseUrl(),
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
        teamALogoKey = team1?.teamFlag.toSupabaseUrl(),
        teamAColor = TeamThemeProvider.teamColor(team1?.teamCode ?: ""),
        teamBName = team2Name ?: "Team 2",
        teamBShortName = team2?.teamCode ?: "",
        teamBLogoKey = team2?.teamFlag.toSupabaseUrl(),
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