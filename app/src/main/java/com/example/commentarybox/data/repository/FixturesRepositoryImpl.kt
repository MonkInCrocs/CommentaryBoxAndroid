package com.example.commentarybox.data.repository

import com.example.commentarybox.data.supabase.SupabaseClient
import com.example.commentarybox.domain.models.*
import com.example.commentarybox.domain.repository.FixturesRepository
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