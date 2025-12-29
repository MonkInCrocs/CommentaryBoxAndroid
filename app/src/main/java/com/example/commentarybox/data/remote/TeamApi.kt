package com.example.commentarybox.data.remote

import com.example.commentarybox.domain.models.Player
import com.example.commentarybox.domain.models.Team

interface TeamApi {
    suspend fun getTeamById(teamId: String): Team
    suspend fun getTeamPlayers(teamId: String): List<Player>
}