package com.example.commentarybox.data.repository

import com.example.commentarybox.data.mapper.toDomain
import com.example.commentarybox.data.supabase.FixturesSupabaseDataSource
import com.example.commentarybox.domain.models.Match
import com.example.commentarybox.domain.repository.FixturesRepository
import com.example.commentarybox.domain.repository.TeamRepository
import javax.inject.Inject

class FixturesRepositoryImpl @Inject constructor(
    private val supabaseDataSource: FixturesSupabaseDataSource,
    private val teamsRepository: TeamRepository
) : FixturesRepository {

    override suspend fun getRecentMatches(): List<Match> {
        return supabaseDataSource.getRecentFixtures().map { fixture ->
            val match = fixture.toDomain()

            val localTeam = fixture.localteam_id?.let {
                teamsRepository.getTeamById(it.toInt())
            }

            val visitorTeam = fixture.visitorteam_id?.let {
                teamsRepository.getTeamById(it.toInt())
            }

            match.copy(
                teamA = localTeam,
                teamB = visitorTeam,
                teamALogo = localTeam?.logoUrl ?: "",
                teamBLogo = visitorTeam?.logoUrl ?: "",
                teamAShort = localTeam?.shortCode ?: "",
                teamBShort = visitorTeam?.shortCode ?: ""
            )
        }
    }

    override suspend fun getLiveMatches(): List<Match> =
        supabaseDataSource.getLiveFixtures().map { it.toDomain() }

    override suspend fun getUpcomingMatches(): List<Match> =
        supabaseDataSource.getUpcomingFixtures().map { it.toDomain() }
}