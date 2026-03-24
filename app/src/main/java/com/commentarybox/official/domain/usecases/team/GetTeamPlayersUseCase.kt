package com.commentarybox.official.domain.usecases.team

import com.commentarybox.official.domain.models.Player
import com.commentarybox.official.domain.repository.TeamRepository
import javax.inject.Inject

class GetTeamPlayersUseCase @Inject constructor(
    private val repository: TeamRepository
) {
    suspend operator fun invoke(teamId: Int): List<Player> {
        return repository.getTeamPlayers(teamId)
    }
}