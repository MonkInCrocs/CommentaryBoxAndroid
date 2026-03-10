package com.example.commentarybox.domain.usecases.match

import com.example.commentarybox.domain.models.DBLiveMatch
import com.example.commentarybox.domain.repository.MatchRepository
import javax.inject.Inject

class GetLiveMatchesUseCase @Inject constructor(
    private val repository: MatchRepository
) {
    suspend operator fun invoke(): List<DBLiveMatch> {
        return repository.getLiveMatches()
    }
}
