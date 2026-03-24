package com.commentarybox.official.domain.usecases.player

import com.commentarybox.official.domain.models.Player
import com.commentarybox.official.domain.repository.PlayerRepository
import javax.inject.Inject

class GetPlayerDetailsUseCase @Inject constructor(
    private val playerRepository: PlayerRepository
) {
    suspend operator fun invoke(playerId: Int): Player? {
        return playerRepository.getPlayerById(playerId)
    }
}