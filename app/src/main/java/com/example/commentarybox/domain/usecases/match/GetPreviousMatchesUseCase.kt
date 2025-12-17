package com.example.commentarybox.domain.usecases.match

import com.example.commentarybox.domain.models.Match
import com.example.commentarybox.domain.repository.MatchRepository
import javax.inject.Inject

class GetPreviousMatchesUseCase @Inject constructor(
    private val repository: MatchRepository
) {
    suspend operator fun invoke(): List<Match> {
        return repository.getPreviousMatches()
    }
}