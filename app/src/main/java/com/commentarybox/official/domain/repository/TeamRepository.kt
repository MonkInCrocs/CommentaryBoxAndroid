package com.commentarybox.official.domain.repository

import com.commentarybox.official.domain.models.Player
import com.commentarybox.official.domain.models.Team

interface TeamRepository {
    suspend fun getAllTeams(): List<Team>
    suspend fun getTeamsByLeague(leagueId: Int): List<Team>
    suspend fun getNationalTeams(): List<Team>
    suspend fun getTeamById(teamId: Int): Team?
    suspend fun getTeamPlayers(teamId: Int): List<Player>
}