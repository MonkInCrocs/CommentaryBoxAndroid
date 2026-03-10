package com.example.commentarybox.domain.repository

import com.example.commentarybox.domain.models.*

interface FixturesRepository {
    suspend fun getRecentMatches(): List<PreviousMatch>
    suspend fun getUpcomingMatches(): List<DBUpcomingMatch>
    suspend fun getLiveMatches(): List<DBLiveMatch>
}