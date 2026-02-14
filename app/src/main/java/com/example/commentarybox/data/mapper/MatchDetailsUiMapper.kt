package com.example.commentarybox.data.mapper

import com.example.commentarybox.domain.models.Match
import com.example.commentarybox.presentation.ui.screens.matchdetails.*
import com.example.commentarybox.presentation.ui.theme.TeamColors

/*
 DB-focused mapper
 Only uses fields that actually exist in Supabase Match table
 Everything else is safely nullable / placeholder
*/
fun Match.toMatchDetailsUi(): MatchDetailsUiState {

    val title = when {
        teamA != null && teamB != null ->
            "${teamA.name} vs ${teamB.name}"
        matchName != null ->
            matchName
        else ->
            "Match Details"
    }

    return MatchDetailsUiState(
        isLoading = false,
        matchId = matchId,

        // ---------- HEADER ----------
        header = MatchHeaderUi(
            title = title,
            isLive = isLive
        ),

        // ---------- HERO (NO SCORE YET) ----------
        hero = ScoreHeroUi(
            battingTeam = TeamUi(
                id = teamA?.id ?: 0,
                name = teamA?.name ?: "",
                logoUrl = teamA?.logoUrl,
                teamType = if (teamA?.isNationalTeam == true) "NATIONAL" else "CLUB"
            ),
            score = null,
            overs = null,
            runRate = null,
            requiredRate = null,
            statusText = matchType ?: "",
            heroColor = TeamColors.get(teamA?.shortName ?: "")
        ),

                // ---------- TABS ----------
        tabs = listOf(
            MatchTab.INFO
        ),
        selectedTab = MatchTab.INFO,

        // ---------- INFO ----------
        info = MatchInfoUi(
            venueName = venueName,
            venueCity = null,
            dateTime = startTime ?: "TBD",
            umpires = emptyList(),
            squads = emptyList(),
            toss = toss
        ),

        // ---------- EMPTY (DB DOESN’T HAVE THESE YET) ----------
        scorecard = null,
        commentary = emptyList(),
        live = null
    )
}