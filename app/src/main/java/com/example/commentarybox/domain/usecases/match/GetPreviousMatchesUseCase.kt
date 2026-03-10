package com.example.commentarybox.domain.usecases.match

import com.example.commentarybox.domain.models.PreviousMatch
import com.example.commentarybox.domain.repository.MatchRepository
import javax.inject.Inject

class GetPreviousMatchesUseCase @Inject constructor(
    private val repository: MatchRepository
) {
    suspend operator fun invoke(): List<PreviousMatch> {
        return repository.getPreviousMatches()
    }
}