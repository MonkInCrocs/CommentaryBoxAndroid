package com.example.commentarybox.data.mapper

import com.example.commentarybox.data.supabase.SupabaseMiniChallenge
import com.example.commentarybox.data.supabase.SupabaseUser
import com.example.commentarybox.data.supabase.SupabaseUserChallengeScore
import com.example.commentarybox.domain.models.MiniChallenge
import com.example.commentarybox.domain.models.UserChallengeScore
import com.example.commentarybox.domain.models.UserProfile

fun SupabaseMiniChallenge.toDomain(): MiniChallenge {
    return MiniChallenge(
        id = id,
        questionId = questionId,
        question = question,
        correctAnswer = correctAnswer,
        optionB = optionB,
        optionC = optionC,
        optionD = optionD,
        category = category
    )
}

fun SupabaseUserChallengeScore.toDomain(): UserChallengeScore {
    return UserChallengeScore(
        userId = userId,
        category = category,
        score = score
    )
}

fun SupabaseUser.toDomain(): UserProfile {
    return UserProfile(
        id = id,
        fullName = fullName,
        miniChallengeScore = miniChallengeScore,
        isPremium = isPremium
    )
}
