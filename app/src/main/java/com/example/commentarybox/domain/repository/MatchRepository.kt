package com.example.commentarybox.domain.repository

import com.example.commentarybox.domain.models.*

interface MatchRepository {
    suspend fun getLiveMatches(): List<DBLiveMatch>
    suspend fun getUpcomingMatches(): List<DBUpcomingMatch>
    suspend fun getPreviousMatches(): List<PreviousMatch>
}
