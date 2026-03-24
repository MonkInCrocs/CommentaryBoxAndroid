package com.commentarybox.official.data.mapper

import com.commentarybox.official.domain.models.DetailedMatchData
import com.commentarybox.official.presentation.ui.screens.matchdetails.*
import com.commentarybox.official.presentation.ui.theme.TeamColors

fun DetailedMatchData.toMatchDetailsUi(): MatchDetailsUiState {

    val title = when {
        team1Name != null && team2Name != null ->
            "$team1Name vs $team2Name"
        else ->
            "Match Details"
    }

    return MatchDetailsUiState(
        isLoading = false,
        matchId = matchId,

        // ---------- HEADER ----------
        header = MatchHeaderUi(
            title = title,
            isLive = status?.contains("Live", ignoreCase = true) == true
        ),

        // ---------- HERO (NO SCORE YET) ----------
        hero = ScoreHeroUi(
            battingTeam = TeamUi(
                id = team1Id ?: 0,
                name = team1Name ?: "",
                logoUrl = null,
                teamType = "NATIONAL"
            ),
            score = team1Runs?.toString(),
            overs = team1Overs?.toString(),
            runRate = null,
            requiredRate = null,
            statusText = matchType ?: "",
            heroColor = TeamColors.get(team1Code ?: "")
        ),

        // ---------- TABS ----------
        tabs = listOf(
            MatchTab.INFO
        ),
        selectedTab = MatchTab.INFO,

        // ---------- INFO ----------
        info = MatchInfoUi(
            venueName = venue,
            venueCity = null,
            dateTime = startTime ?: "TBD",
            umpires = emptyList(),
            squads = emptyList(),
            toss = null
        ),

        // ---------- EMPTY (DB DOESN’T HAVE THESE YET) ----------
        scorecard = null,
        commentary = emptyList(),
        live = null
    )
}