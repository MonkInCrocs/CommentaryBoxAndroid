package com.example.commentarybox.data.repository

import com.example.commentarybox.domain.models.Player
import com.example.commentarybox.domain.repository.PlayerRepository
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PlayerRepositoryImpl @Inject constructor(
    private val supabase: SupabaseClient
) : PlayerRepository {

    override suspend fun getPlayerById(playerId: Int): Player? {
        return supabase.from("players")
            .select {
                filter { eq("id", playerId) }
            }
            .decodeSingleOrNull<Player>()
    }

    override suspend fun getAllPlayers(): List<Player> {
        return supabase.from("players")
            .select()
            .decodeList<Player>()
    }

    override suspend fun getPlayersByTeam(teamId: Int): List<Player> {
        return supabase.from("players")
            .select {
                filter { eq("ipl_team_id", teamId) }
            }
            .decodeList<Player>()
    }

    override suspend fun searchPlayers(query: String): List<Player> {
        return supabase.from("players")
            .select {
                filter {
                    ilike("name", "%$query%")
                }
            }
            .decodeList<Player>()
    }
}