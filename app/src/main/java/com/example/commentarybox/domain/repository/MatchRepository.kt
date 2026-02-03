package com.example.commentarybox.domain.repository

import com.example.commentarybox.domain.models.Match

interface MatchRepository {
    suspend fun getLiveMatches(): List<Match>
    suspend fun getUpcomingMatches(): List<Match>
    suspend fun getPreviousMatches(): List<Match>
    suspend fun getMatchDetails(matchId: String): Match?
}
