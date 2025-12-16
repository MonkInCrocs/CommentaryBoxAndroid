package com.example.commentarybox.domain.usecases.match

import com.example.commentarybox.domain.repository.MatchRepository
import com.example.commentarybox.domain.models.Match
import javax.inject.Inject

class GetLiveMatchUseCase @Inject constructor(
    private val repository: MatchRepository
) {
    suspend operator fun invoke(): Match? {
        return repository.getLiveMatch()
    }
}
