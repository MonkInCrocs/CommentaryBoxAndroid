package com.commentarybox.official.domain.repository

import com.commentarybox.official.domain.models.Player
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import javax.inject.Inject
import javax.inject.Singleton


interface PlayerRepository {

    suspend fun getPlayerById(playerId: Int): Player?

    suspend fun getAllPlayers(): List<Player>

    suspend fun getPlayersByTeam(teamId: Int): List<Player>

    suspend fun searchPlayers(query: String): List<Player>
}

/**
 * DTO for Supabase players table
 * IMPORTANT: Update fields according to your actual database schema
 */
//@Serializable
//private data class PositionDto(
//    val id: Int,
//    val name: String
//)
//@Serializable
//private data class PlayerDto(
//    val id: Int,  // DB me int4 hai
//    @SerialName("country_id")
//    val countryId: Int,
//    val firstname: String,
//    val lastname: String,
//    val fullname: String,
//    @SerialName("image_path")
//    val imagePath: String,
//    @SerialName("dateofbirth")
//    val dateOfBirth: String? = null,
//    val gender: String? = null,
//    @SerialName("battingstyle")
//    val battingStyle: String? = null,
//    @SerialName("bowlingstyle")
//    val bowlingStyle: String? = null,
//    val position: PositionDto? = null,  // ✅ ADD THIS LINE
//    @SerialName("updated_at")
//    val updatedAt: String? = null
//)

/**
 * Repository for Player data operations
 * Handles fetching player data from Supabase
 */
//@Singleton
//class PlayerRepository @Inject constructor(
//    private val supabase: SupabaseClient
//) {
//    suspend fun getPlayerById(playerId: String): Player {
//        val id = playerId.toIntOrNull()
//            ?: throw IllegalArgumentException("Invalid Player ID: $playerId")
//
//        val playerDto = supabase.from("players")
//            .select {
//                filter {
//                    eq("id", id)
//                }
//            }
//            .decodeSingle<PlayerDto>()
//
//        return playerDto.toDomain()
//    }
//
//    suspend fun getPlayersByTeam(teamId: String): List<Player> {
//        // NOTE: Database doesn't have team_id field yet
//        // This will return all players for now
//        val playersDto = supabase.from("players")
//            .select()
//            .decodeList<PlayerDto>()
//
//        return playersDto.map { it.toDomain() }
//    }
//
//    suspend fun getAllPlayers(): List<Player> {
//        val playersDto = supabase.from("players")
//            .select()
//            .decodeList<PlayerDto>()
//
//        return playersDto.map { it.toDomain() }
//    }
//
//    suspend fun searchPlayers(query: String): List<Player> {
//        val playersDto = supabase.from("players")
//            .select {
//                filter {
//                    ilike("fullname", "%$query%")
//                }
//            }
//            .decodeList<PlayerDto>()
//
//        return playersDto.map { it.toDomain() }
//    }
//
//    private fun PlayerDto.toDomain(): Player {
//        return Player(
//            id = id,
//            name = fullname,
//            role = position?.name ?: "Player",
//            imageUrl = imagePath,
//            battingStyle = battingStyle ?: "",
//            bowlingStyle = bowlingStyle ?: "",
//            isCaptain = false,                    // default for now
//            isWicketKeeper = false,               // default for now
//            countryId = countryId
//        )
//    }
//}