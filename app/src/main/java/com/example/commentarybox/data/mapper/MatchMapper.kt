package com.example.commentarybox.data.mapper

import com.example.commentarybox.data.supabase.SupabaseMatch
import com.example.commentarybox.domain.models.Match

fun SupabaseMatch.toDomain(
    isLive: Boolean = false,
    isUpcoming: Boolean = false
): Match {
    return Match(
        matchId = id,
        teamAId = team1Id ?: -1,
        teamBId = team2Id ?: -1,
        teamA = null,
        teamB = null,
        matchName = matchName,
        series = series,
        venueName = venue,
        toss = toss,
        umpires = umpires,
        referees = referees,
        matchType = matchType,
        startTime = startTime,
        isLive = isLive,
        isUpcoming = isUpcoming
    )
}