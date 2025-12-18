package com.example.commentarybox.data.remote

import com.example.commentarybox.domain.models.Match

interface MatchApi {
    suspend fun getLiveMatch(matchId: String): Match?
    suspend fun getUpcomingMatch(matchId: String): Match?
}
