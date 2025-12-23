package com.example.commentarybox.data.mapper

import androidx.compose.ui.graphics.Color
import com.example.commentarybox.domain.models.Match
import com.example.commentarybox.presentation.ui.screens.matchdetails.*

fun Match.toMatchDetailsUi(): MatchDetailsUiState {
    val isLiveMatch = isLive
    return MatchDetailsUiState(
        matchId = id,
        header = MatchHeaderUi(
            title = "${teamA} vs ${teamB}",
            isLive = isLiveMatch
        ),
        hero = ScoreHeroUi(
            battingTeam = TeamUi(
                name = teamA,
                shortName = teamA.take(3),
                logoKey = teamA.take(3)
            ),
            score = scoreA,
            overs = oversA,
            runRate = null,
            requiredRate = null,
            statusText = if (isLiveMatch) "Match in progress" else "Match completed",
            heroColor = Color(0xFF0A3D91)
        ),
        tabs = when {
            isLiveMatch -> listOf(
                MatchTab.INFO,
                MatchTab.LIVE,
                MatchTab.SCORECARD,
                MatchTab.COMMENTARY
            )
            else -> listOf(
                MatchTab.INFO,
                MatchTab.SCORECARD
            )
        },
        selectedTab = if (isLiveMatch) MatchTab.LIVE else MatchTab.SCORECARD,
        info = MatchInfoUi(
            venue = venue,
            dateTime = startTime,
            umpires = emptyList(),
            squads = emptyList(),
            toss = null
        ),
        scorecard = null,
        commentary = emptyList(),
        isLoading = false,
        live = null
    )
}
