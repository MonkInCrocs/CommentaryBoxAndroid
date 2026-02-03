package com.example.commentarybox.data.repository

import com.example.commentarybox.data.supabase.SupabaseClient
import com.example.commentarybox.data.supabase.SupabaseMatch
import com.example.commentarybox.domain.models.Match
import com.example.commentarybox.domain.repository.MatchRepository
import javax.inject.Inject
import android.util.Log

class MatchRepositoryImpl @Inject constructor(
    private val supabaseClient: SupabaseClient
) : MatchRepository {

    override suspend fun getLiveMatches(): List<Match> {
        val matches: List<SupabaseMatch> = supabaseClient.getMatches() // Add filters if needed
        Log.d("DB_REPO", "Live matches fetched: ${matches.size}")
        return matches.map { it.toDomain(isLive = true) }
    }

    override suspend fun getUpcomingMatches(): List<Match> {
        val matches: List<SupabaseMatch> = supabaseClient.getMatches() // Filter by future startTime if needed
        return matches.map { it.toDomain(isUpcoming = true) }
    }

    override suspend fun getPreviousMatches(): List<Match> {
        val matches: List<SupabaseMatch> = supabaseClient.getMatches() // Filter by past startTime if needed
        return matches.map { it.toDomain() }
    }

    override suspend fun getMatchDetails(matchId: String): Match? {
        val match: SupabaseMatch? = supabaseClient.getMatchById(matchId)
        return match?.toDomain()
    }
}

// Extension function to map SupabaseMatch -> domain.Match
private fun SupabaseMatch.toDomain(
    isLive: Boolean = false,
    isUpcoming: Boolean = false
): Match {
    return Match(
        matchId = this.id,
        teamAId = this.team1Id,
        teamBId = this.team2Id,
        matchName = this.matchName,
        series = this.series,
        venueName = this.venue,
        toss = this.toss,
        umpires = this.umpires,
        referees = this.referees,
        matchType = this.matchType,
        startTime = this.startTime,
        isLive = isLive,
        isUpcoming = isUpcoming
    )
}