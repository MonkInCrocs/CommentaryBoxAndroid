package com.example.commentarybox.domain.repository

import com.example.commentarybox.domain.models.Match

interface FixturesRepository {
    suspend fun getRecentMatches(): List<Match>
    suspend fun getUpcomingMatches(): List<Match>
    suspend fun getLiveMatches(): List<Match>
}