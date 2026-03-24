package com.commentarybox.official.domain.repository

import com.commentarybox.official.domain.models.*

interface FixturesRepository {
    suspend fun getRecentMatches(): List<PreviousMatch>
    suspend fun getUpcomingMatches(): List<DBUpcomingMatch>
    suspend fun getLiveMatches(): List<DBLiveMatch>
}