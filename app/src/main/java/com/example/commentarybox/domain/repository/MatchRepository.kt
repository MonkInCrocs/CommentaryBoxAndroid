package com.example.commentarybox.domain.repository

import com.example.commentarybox.domain.models.Match

interface MatchRepository {
    suspend fun getLiveMatch(): Match?
    suspend fun getUpcomingMatches(): List<Match>
}
