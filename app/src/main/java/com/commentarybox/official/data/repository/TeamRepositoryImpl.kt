package com.commentarybox.official.data.repository

import com.commentarybox.official.data.mapper.toDomain
import com.commentarybox.official.data.supabase.SupabaseClient
import com.commentarybox.official.data.supabase.SupabasePlayer
import com.commentarybox.official.data.supabase.SupabaseTeam
import com.commentarybox.official.domain.models.Player
import com.commentarybox.official.domain.models.Team
import com.commentarybox.official.domain.repository.TeamRepository
import io.github.jan.supabase.postgrest.from
import javax.inject.Inject

class TeamRepositoryImpl @Inject constructor() : TeamRepository {

    override suspend fun getAllTeams(): List<Team> {
        return SupabaseClient.client
            .from("teams")
            .select()
            .decodeList<SupabaseTeam>()
            .map { it.toDomain() }
    }

    override suspend fun getTeamsByLeague(leagueId: Int): List<Team> {
        return SupabaseClient.client
            .from("teams")
            .select {
                filter { eq("league_id", leagueId) }
            }
            .decodeList<SupabaseTeam>()
            .map { it.toDomain() }
    }

    override suspend fun getNationalTeams(): List<Team> {
        return SupabaseClient.client
            .from("teams")
            .select {
                filter {
                    or {
                        neq("league_id", 1)
                        exact("league_id", null)
                    }
                }
            }
            .decodeList<SupabaseTeam>()
            .map { it.toDomain() }
    }

    override suspend fun getTeamById(teamId: Int): Team {
        return SupabaseClient.client
            .from("teams")
            .select {
                filter { eq("id", teamId) }
            }
            .decodeSingle<SupabaseTeam>()
            .toDomain()
    }

    override suspend fun getTeamPlayers(teamId: Int): List<Player> {
        return SupabaseClient.client
            .from("players")
            .select {
                filter { eq("team_id", teamId) }
            }
            .decodeList<SupabasePlayer>()
            .map { it.toDomain() }
    }
}