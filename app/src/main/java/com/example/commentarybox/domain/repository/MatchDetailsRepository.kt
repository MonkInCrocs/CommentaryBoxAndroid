package com.example.commentarybox.domain.repository

import com.example.commentarybox.domain.models.DetailedMatchData

interface MatchDetailsRepository {
    suspend fun getLiveMatch(matchId: Int): DetailedMatchData?
    suspend fun getPastMatch(matchId: Int): DetailedMatchData?
    suspend fun getUpcomingMatch(matchId: Int): DetailedMatchData?
    suspend fun getMatchesByTeam(teamId: Int): List<DetailedMatchData>
}

