package com.commentarybox.official.data.mapper

import com.commentarybox.official.data.supabase.SupabaseMiniChallenge
import com.commentarybox.official.data.supabase.SupabaseUser
import com.commentarybox.official.data.supabase.SupabaseUserChallengeScore
import com.commentarybox.official.domain.models.MiniChallenge
import com.commentarybox.official.domain.models.UserChallengeScore
import com.commentarybox.official.domain.models.UserProfile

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
