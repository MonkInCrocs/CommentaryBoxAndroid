package com.example.commentarybox.data.repository

import com.example.commentarybox.data.mapper.toDomain
import com.example.commentarybox.data.remote.dto.PlayerDto
import com.example.commentarybox.data.supabase.SupabaseClient
import com.example.commentarybox.data.supabase.SupabaseTeam
import com.example.commentarybox.domain.models.Player
import com.example.commentarybox.domain.models.Team
import com.example.commentarybox.domain.repository.TeamRepository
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

    override suspend fun getTeam(teamId: Int): Team {
        return SupabaseClient.client
            .from("teams")
            .select {
                filter { eq("teamid", teamId) }
            }
            .decodeSingle<SupabaseTeam>()
            .toDomain()
    }

    override suspend fun getTeamById(teamId: Int): Team {
        return SupabaseClient.client
            .from("teams")
            .select {
                filter { eq("teamid", teamId) }
            }
            .decodeSingle<SupabaseTeam>()
            .toDomain()
    }

    override suspend fun getTeamPlayers(teamId: Int): List<Player> {
        return SupabaseClient.client
            .from("players")
            .select {
                filter { eq("team_id", teamId) } // if exists
            }
            .decodeList<PlayerDto>()
            .map { it.toDomain() }
    }
}