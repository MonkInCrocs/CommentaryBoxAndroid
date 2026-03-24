package com.commentarybox.official.data.repository

import com.commentarybox.official.data.mapper.toDomain
import com.commentarybox.official.data.supabase.SupabaseClient
import com.commentarybox.official.domain.models.MiniChallenge
import com.commentarybox.official.domain.models.UserChallengeScore
import com.commentarybox.official.domain.models.UserProfile
import com.commentarybox.official.domain.repository.ChallengesRepository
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
