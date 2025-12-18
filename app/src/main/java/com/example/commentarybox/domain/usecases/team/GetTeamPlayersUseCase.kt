package com.example.commentarybox.domain.usecases.team

import com.example.commentarybox.domain.models.Player
import com.example.commentarybox.domain.repository.TeamRepository
import javax.inject.Inject

class GetTeamPlayersUseCase @Inject constructor(
    private val repository: TeamRepository
) {
    suspend operator fun invoke(teamId: String): List<Player> {
        return repository.getTeamPlayers(teamId)
    }
}