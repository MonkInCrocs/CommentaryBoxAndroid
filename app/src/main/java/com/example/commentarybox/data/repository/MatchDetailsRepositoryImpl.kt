package com.example.commentarybox.data.repository

import com.example.commentarybox.data.supabase.SupabaseClient
import com.example.commentarybox.domain.models.DetailedMatchData
import com.example.commentarybox.domain.repository.MatchDetailsRepository
import javax.inject.Inject

class MatchDetailsRepositoryImpl @Inject constructor() : MatchDetailsRepository {
    override suspend fun getLiveMatch(matchId: Int): DetailedMatchData? {
        return SupabaseClient.getDetailedMatchData(matchId)
    }

    override suspend fun getPastMatch(matchId: Int): DetailedMatchData? {
        return SupabaseClient.getDetailedMatchData(matchId)
    }

    override suspend fun getUpcomingMatch(matchId: Int): DetailedMatchData? {
        return SupabaseClient.getDetailedMatchData(matchId)
    }

    override suspend fun getMatchesByTeam(teamId: Int): List<DetailedMatchData> {
        // This is a placeholder as the specific logic for team matches depends on the table structure
        // In iOS, this might fetch from previous_matches or similar
        return emptyList() 
    }
}
