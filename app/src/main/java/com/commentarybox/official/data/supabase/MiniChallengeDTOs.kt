@file:OptIn(ExperimentalSerializationApi::class)
package com.commentarybox.official.data.supabase

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.EncodeDefault
import kotlinx.serialization.ExperimentalSerializationApi

@Serializable
data class SupabaseMiniChallenge(
    val id: String,
    @SerialName("question_id") val questionId: String,
    val question: String,
    @SerialName("correct_answer") val correctAnswer: String,
    @SerialName("option_b") val optionB: String,
    @SerialName("option_c") val optionC: String,
    @SerialName("option_d") val optionD: String,
    val category: String? = null
)


@Serializable
data class SupabaseUserChallengeScore @OptIn(ExperimentalSerializationApi::class) constructor (
    @EncodeDefault(EncodeDefault.Mode.NEVER)
    val id: String? = null,
    @SerialName("user_id") val userId: String,
    val category: String,
    val score: Int = 0
)

@Serializable
data class SupabaseUser(
    val id: String,
    @SerialName("full_name") val fullName: String? = null,
    @SerialName("mini_challenge_score") val miniChallengeScore: Int = 0,
    @SerialName("is_premium") val isPremium: Boolean = false
)
