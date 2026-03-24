package com.commentarybox.official.data.repository

import com.commentarybox.official.data.supabase.SupabaseClient
import com.commentarybox.official.domain.models.*
import com.commentarybox.official.domain.repository.MatchRepository
import javax.inject.Inject
import android.util.Log

class MatchRepositoryImpl @Inject constructor() : MatchRepository {

    override suspend fun getLiveMatches(): List<DBLiveMatch> {
        val matches = SupabaseClient.getLiveMatches()
        Log.d("DB_REPO", "Live matches fetched: ${matches.size}")
        return matches
    }

    override suspend fun getUpcomingMatches(): List<DBUpcomingMatch> {
        val matches = SupabaseClient.getUpcomingMatches()
        Log.d("DB_REPO", "Upcoming matches fetched: ${matches.size}")
        return matches
    }

    override suspend fun getPreviousMatches(): List<PreviousMatch> {
        val matches = SupabaseClient.getPreviousMatches()
        Log.d("DB_REPO", "Previous matches fetched: ${matches.size}")
        return matches
    }

    override suspend fun getLeagueStandings(): List<DBLeagueStanding> {
        val standings = SupabaseClient.getLeagueStandings()
        Log.d("DB_REPO", "League standings fetched: ${standings.size}")
        return standings
    }
}