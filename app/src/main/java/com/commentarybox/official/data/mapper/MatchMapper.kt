package com.commentarybox.official.data.mapper

import com.commentarybox.official.data.supabase.SupabaseMatch
import com.commentarybox.official.domain.models.Match
import com.commentarybox.official.domain.models.Venue

fun SupabaseMatch.toDomain(
    venue: Venue?,
    isLive: Boolean = false,
    isUpcoming: Boolean = false
): Match {
    val safeTeamAId = team1Id ?: -1
    val safeTeamBId = team2Id ?: -1
    return Match(
        matchId = id,
        teamAId = safeTeamAId,
        teamBId = safeTeamBId,
        teamA = null,
        teamB = null,
        matchName = "Match $id",
        series = null,
        venueName = venue?.name,
        toss = toss,
        umpires = null,
        referees = null,
        matchType = matchType,
        startTime = startTime ?: "",
        isLive = isLive,
        isUpcoming = isUpcoming
    )
}
