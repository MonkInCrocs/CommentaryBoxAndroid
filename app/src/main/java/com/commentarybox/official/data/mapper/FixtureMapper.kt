package com.commentarybox.official.data.mapper

import com.commentarybox.official.data.supabase.FixtureSupabaseDto
import com.commentarybox.official.domain.models.Match

fun FixtureSupabaseDto.toDomain(
    isLive: Boolean = false,
    isUpcoming: Boolean = false
): Match {

    val safeMatchId = matchId ?: -1
    val safeTeamAId = team1Id ?: -1
    val safeTeamBId = team2Id ?: -1

    return Match(
        matchId = safeMatchId,

        teamAId = safeTeamAId,
        teamBId = safeTeamBId,

        teamA = null,
        teamB = null,

        matchName = "Match $safeMatchId",

        series = null,
        venueName = null,
        toss = null,
        umpires = null,
        referees = null,

        matchType = matchType,

        startTime = startTime ?: "",

        isLive = isLive,
        isUpcoming = isUpcoming
    )
}
