package com.example.commentarybox.data.mapper

import com.example.commentarybox.data.supabase.FixtureSupabaseDto
import com.example.commentarybox.domain.models.Match

fun FixtureSupabaseDto.toDomain(
    isLive: Boolean = false,
    isUpcoming: Boolean = false
): Match {
    return Match(
        matchId = id.toString(),

        teamAId = localteam_id?.toInt() ?: -1,
        teamBId = visitorteam_id?.toInt() ?: -1,

        teamA = null,
        teamB = null,

        matchName = note ?: "Match",
        series = null,
        venueName = null,
        toss = null,
        umpires = null,
        referees = null,

        matchType = match_type,

        // String? -> String
        startTime = starting_at ?: "",

        isLive = isLive,
        isUpcoming = isUpcoming
    )
}