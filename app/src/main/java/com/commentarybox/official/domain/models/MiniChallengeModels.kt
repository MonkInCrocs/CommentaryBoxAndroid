package com.commentarybox.official.domain.models

import kotlinx.serialization.Serializable

@Serializable
data class MiniChallenge(
    val id: String,
    val questionId: String,
    val question: String,
    val correctAnswer: String,
    val optionB: String,
    val optionC: String,
    val optionD: String,
    val category: String? = null
) {
    /**
     * Returns all options in a randomized list for the UI
     */
    fun getAllOptionsRandomized(): List<String> {
        return listOf(correctAnswer, optionB, optionC, optionD).shuffled()
    }
}

@Serializable
data class UserChallengeScore(
    val userId: String,
    val category: String,
    val score: Int
)

@Serializable
data class UserProfile(
    val id: String,
    val fullName: String?,
    val miniChallengeScore: Int = 0,
    val isPremium: Boolean = false
)
