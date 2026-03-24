package com.commentarybox.official.domain.repository

import com.commentarybox.official.domain.models.MiniChallenge
import com.commentarybox.official.domain.models.UserChallengeScore
import com.commentarybox.official.domain.models.UserProfile

interface ChallengesRepository {
    suspend fun getChallengesByCategory(category: String): List<MiniChallenge>
    suspend fun getUserScores(userId: String): List<UserChallengeScore>
    suspend fun updateScore(userId: String, category: String, score: Int)
    suspend fun getUserProfile(userId: String): UserProfile?
    suspend fun updateTotalScore(userId: String, score: Int)
}
