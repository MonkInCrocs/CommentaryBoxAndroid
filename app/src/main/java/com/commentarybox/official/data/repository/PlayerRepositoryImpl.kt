package com.commentarybox.official.data.repository

import com.commentarybox.official.domain.models.Player
import com.commentarybox.official.domain.repository.PlayerRepository
import com.commentarybox.official.data.mapper.toDomain
import com.commentarybox.official.data.supabase.SupabasePlayer
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Columns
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
            .decodeSingleOrNull<SupabasePlayer>()
            ?.toDomain()
    }

    override suspend fun getAllPlayers(): List<Player> {
        return supabase.from("players")
            .select()
            .decodeList<SupabasePlayer>()
            .map { it.toDomain() }
    }

    override suspend fun getPlayersByTeam(teamId: Int): List<Player> {
        return supabase.from("players")
            .select {
                filter {
                    or {
                        eq("ipl_team_id", teamId)
                        eq("national_team_id", teamId)
                    }
                }
            }
            .decodeList<SupabasePlayer>()
            .map { it.toDomain() }
    }

    override suspend fun searchPlayers(query: String): List<Player> {
        return supabase.from("players")
            .select {
                filter {
                    ilike("name", "%$query%")
                }
            }
            .decodeList<SupabasePlayer>()
            .map { it.toDomain() }
    }
}