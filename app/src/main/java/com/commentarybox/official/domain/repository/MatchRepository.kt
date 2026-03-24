package com.commentarybox.official.domain.repository

import com.commentarybox.official.domain.models.*

interface MatchRepository {
    suspend fun getLiveMatches(): List<DBLiveMatch>
    suspend fun getUpcomingMatches(): List<DBUpcomingMatch>
    suspend fun getPreviousMatches(): List<PreviousMatch>
    suspend fun getLeagueStandings(): List<DBLeagueStanding>
}
