package com.commentarybox.official.data.repository

import com.commentarybox.official.data.supabase.SupabaseClient
import com.commentarybox.official.domain.models.*
import com.commentarybox.official.domain.repository.FixturesRepository
import javax.inject.Inject

class FixturesRepositoryImpl @Inject constructor() : FixturesRepository {

    override suspend fun getRecentMatches(): List<PreviousMatch> {
        return SupabaseClient.getPreviousMatches()
    }

    override suspend fun getLiveMatches(): List<DBLiveMatch> {
        return SupabaseClient.getLiveMatches()
    }

    override suspend fun getUpcomingMatches(): List<DBUpcomingMatch> {
        return SupabaseClient.getUpcomingMatches()
    }
}