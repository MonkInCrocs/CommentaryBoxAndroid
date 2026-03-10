package com.example.commentarybox.domain.repository

import com.example.commentarybox.domain.models.Player
import com.example.commentarybox.domain.models.Team

interface TeamRepository {
    suspend fun getAllTeams(): List<Team>
    suspend fun getTeamsByLeague(leagueId: Int): List<Team>
    suspend fun getNationalTeams(): List<Team>
    suspend fun getTeamById(teamId: Int): Team?
    suspend fun getTeamPlayers(teamId: Int): List<Player>
}