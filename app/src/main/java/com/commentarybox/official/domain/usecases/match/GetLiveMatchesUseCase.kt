package com.commentarybox.official.domain.usecases.match

import com.commentarybox.official.domain.models.DBLiveMatch
import com.commentarybox.official.domain.repository.MatchRepository
import javax.inject.Inject

class GetLiveMatchesUseCase @Inject constructor(
    private val repository: MatchRepository
) {
    suspend operator fun invoke(): List<DBLiveMatch> {
        return repository.getLiveMatches()
    }
}
