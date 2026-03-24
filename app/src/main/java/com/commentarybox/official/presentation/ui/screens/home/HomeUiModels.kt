package com.commentarybox.official.presentation.ui.screens.home

import androidx.compose.ui.graphics.Color

enum class LiveSectionItemType {
    LIVE,
    RECENTLY_FINISHED
}

data class MatchSummary(
    val id: String,
    val matchName: String,
    val series: String?,
    val teamA: TeamMini?,
    val teamB: TeamMini?,
    val venueName: String?,
    val umpires: String?,
    val referees: String?,
    val startTime: String,
    val isLive: Boolean,
    val isUpcoming: Boolean
)


data class MatchUiModel(
    val matchTitle: String,
    val team1Short: String,
    val team1Logo: Int,
    val team1Score: String,
    val team1Overs: String,
    val team1Color: Color,
    val team2Short: String,
    val team2Logo: Int,
    val team2Score: String,
    val team2Overs: String,
    val team2Color: Color,
    val resultText: String
)

data class LiveMatchUi(
    val matchId: Int,
    val matchType: String,
    val teamAName: String,
    val teamAShort: String,
    val teamALogoKey: String,
    val teamAColor: Color,
    val teamBName: String,
    val teamBShort: String,
    val teamBLogoKey: String,
    val teamBColor: Color,
    val scoreA: String?,
    val oversA: String?,
    val scoreB: String?,
    val oversB: String?,
    val requiredRuns: String?,
    val statusNote: String?,
    val striker: String?,
    val bowler: String?,
    val startTime: String?,
    val venueName: String?,
    val venueCity: String?,
    val isLive: Boolean,
    val statusText: String,
    val sectionType: LiveSectionItemType
)

data class TeamMini(
    val name: String,
    val shortName: String
)

data class HomeFeature(
    val title: String,
    val route: String
)
