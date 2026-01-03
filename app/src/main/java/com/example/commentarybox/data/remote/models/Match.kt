package com.example.commentarybox.data.remote.models

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName
import kotlinx.serialization.json.JsonObject

@Serializable
data class Match(
    @SerialName("matchid") val matchId: Int,
    @SerialName("tournamentid") val tournamentId: Int?,
    val datetime: String?,
    @SerialName("venueid") val venueId: Int?,
    @SerialName("matchtype") val matchType: String?,
    @SerialName("tosswinnerteamid") val tossWinnerTeamId: Int?,
    @SerialName("tossdecision") val tossDecision: String?,
    val result: String?,
    @SerialName("playerofmatchid") val playerOfMatchId: Int?,
    val officials: JsonObject?, // for jsonb type
    @SerialName("playing11team1") val playing11Team1: JsonObject?,
    @SerialName("playing11team2") val playing11Team2: JsonObject?,
    @SerialName("winnerteamid") val winnerTeamId: Int?
)
