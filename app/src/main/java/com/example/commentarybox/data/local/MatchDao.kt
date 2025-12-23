package com.example.commentarybox.data.local

import com.example.commentarybox.domain.models.Match

interface MatchDao {
    suspend fun getMatchById(matchId: String): Match?
}
