package com.commentarybox.official.domain.repository

import com.commentarybox.official.domain.models.DetailedMatchData

interface MatchDetailsRepository {
    suspend fun getLiveMatch(matchId: Int): DetailedMatchData?
    suspend fun getPastMatch(matchId: Int): DetailedMatchData?
    suspend fun getUpcomingMatch(matchId: Int): DetailedMatchData?
    suspend fun getMatchesByTeam(teamId: Int): List<DetailedMatchData>
}

