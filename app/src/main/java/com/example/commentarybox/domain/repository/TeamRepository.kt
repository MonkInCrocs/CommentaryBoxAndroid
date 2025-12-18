package com.example.commentarybox.domain.repository

import com.example.commentarybox.domain.models.Player
import com.example.commentarybox.domain.models.Team

interface TeamRepository {
    suspend fun getTeamById(teamId: String): Team
    suspend fun getTeamPlayers(teamId: String): List<Player>
    suspend fun getAllTeams(): List<Team>
}