package com.example.commentarybox.domain.repository

import com.example.commentarybox.domain.models.Match

interface MatchDetailsRepository {
    suspend fun getLiveMatch(matchId: String): Match?
    suspend fun getPastMatch(matchId: String): Match?
    suspend fun getUpcomingMatch(matchId: String): Match?
    suspend fun getMatchesByTeam(teamId: String): List<Match>
}
