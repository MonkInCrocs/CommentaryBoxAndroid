package com.example.commentarybox.data.repository

import com.example.commentarybox.data.mapper.toDomain
import com.example.commentarybox.data.supabase.FixturesSupabaseDataSource
import com.example.commentarybox.domain.models.Match
import com.example.commentarybox.domain.repository.FixturesRepository
import javax.inject.Inject

class FixturesRepositoryImpl @Inject constructor(
    private val supabaseDataSource: FixturesSupabaseDataSource
) : FixturesRepository {

    override suspend fun getRecentMatches(): List<Match> {
        return supabaseDataSource
            .getRecentFixtures()
            .map { it.toDomain() }
    }

    override suspend fun getLiveMatches(): List<Match> {
        return supabaseDataSource
            .getLiveFixtures()
            .map { it.toDomain(isLive = true) }
    }

    override suspend fun getUpcomingMatches(): List<Match> {
        return supabaseDataSource
            .getUpcomingFixtures()
            .map { it.toDomain(isUpcoming = true) }
    }
}