package com.example.commentarybox.domain.usecases.player

import com.example.commentarybox.domain.models.Player
import com.example.commentarybox.domain.repository.PlayerRepository
import javax.inject.Inject

class GetPlayerDetailsUseCase @Inject constructor(
    private val playerRepository: PlayerRepository
) {
    suspend operator fun invoke(playerId: String): Player {
        return playerRepository.getPlayerById(playerId)
    }
}