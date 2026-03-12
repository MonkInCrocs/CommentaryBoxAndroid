package com.example.commentarybox.data.repository

import com.example.commentarybox.data.mapper.toDomain
import com.example.commentarybox.data.supabase.SupabaseClient
import com.example.commentarybox.domain.models.MiniChallenge
import com.example.commentarybox.domain.models.UserChallengeScore
import com.example.commentarybox.domain.models.UserProfile
import com.example.commentarybox.domain.repository.ChallengesRepository
import javax.inject.Inject

class ChallengesRepositoryImpl @Inject constructor() : ChallengesRepository {
    
    override suspend fun getChallengesByCategory(category: String): List<MiniChallenge> {
        return SupabaseClient.getMiniChallengesByCategory(category).map { it.toDomain() }
    }

    override suspend fun getUserScores(userId: String): List<UserChallengeScore> {
        return SupabaseClient.getUserChallengeScores(userId).map { it.toDomain() }
    }

    override suspend fun updateScore(userId: String, category: String, score: Int) {
        SupabaseClient.updateUserChallengeScore(userId, category, score)
    }

    override suspend fun getUserProfile(userId: String): UserProfile? {
        return SupabaseClient.getUserProfile(userId)?.toDomain()
    }

    override suspend fun updateTotalScore(userId: String, score: Int) {
        SupabaseClient.updateUserProfileScore(userId, score)
    }
}
