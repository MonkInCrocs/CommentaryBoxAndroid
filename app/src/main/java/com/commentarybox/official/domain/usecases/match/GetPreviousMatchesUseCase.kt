package com.commentarybox.official.domain.usecases.match

import com.commentarybox.official.domain.models.PreviousMatch
import com.commentarybox.official.domain.repository.MatchRepository
import javax.inject.Inject

class GetPreviousMatchesUseCase @Inject constructor(
    private val repository: MatchRepository
) {
    suspend operator fun invoke(): List<PreviousMatch> {
        return repository.getPreviousMatches()
    }
}