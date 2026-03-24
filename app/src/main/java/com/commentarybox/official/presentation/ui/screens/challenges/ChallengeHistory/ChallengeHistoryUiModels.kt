package com.commentarybox.official.presentation.ui.screens.challenges.history

data class ChallengeHistoryItem(
    val id: String,
    val type: ChallengeType,
    val title: String,
    val dateText: String,
    val scorePercentage: Int,
    val correctAnswers: Int = 0,
    val totalQuestions: Int = 0
)

data class ChallengeHistoryUiState(
    val selectedTab: HistoryTab = HistoryTab.ALL,
    val challenges: List<ChallengeHistoryItem> = emptyList(),
    val totalChallengesCompleted: Int = 0,
    val currentStreak: Int = 0,
    val longestStreak: Int = 0,
    val averageScore: Int = 0,
    val isLoading: Boolean = false,
    val error: String? = null
)

object ChallengeHistoryDummyData {
    val challenges = listOf(
        ChallengeHistoryItem(
            id = "1",
            type = ChallengeType.DAILY,
            title = "Daily Challenge - Jan 10",
            dateText = "Today, 10:30 AM",
            scorePercentage = 100,
            correctAnswers = 1,
            totalQuestions = 1
        ),
        ChallengeHistoryItem(
            id = "2",
            type = ChallengeType.MINI,
            title = "Famous Records",
            dateText = "Today, 9:15 AM",
            scorePercentage = 80,
            correctAnswers = 8,
            totalQuestions = 10
        ),
        ChallengeHistoryItem(
            id = "3",
            type = ChallengeType.DAILY,
            title = "Daily Challenge - Jan 09",
            dateText = "Yesterday, 11:20 AM",
            scorePercentage = 100,
            correctAnswers = 1,
            totalQuestions = 1
        ),
        ChallengeHistoryItem(
            id = "4",
            type = ChallengeType.MINI,
            title = "Player Nicknames",
            dateText = "Yesterday, 3:45 PM",
            scorePercentage = 90,
            correctAnswers = 9,
            totalQuestions = 10
        ),
        ChallengeHistoryItem(
            id = "5",
            type = ChallengeType.MINI,
            title = "Cricket Rules",
            dateText = "Jan 08, 2:30 PM",
            scorePercentage = 60,
            correctAnswers = 6,
            totalQuestions = 10
        ),
        ChallengeHistoryItem(
            id = "6",
            type = ChallengeType.DAILY,
            title = "Daily Challenge - Jan 08",
            dateText = "Jan 08, 10:00 AM",
            scorePercentage = 0,
            correctAnswers = 0,
            totalQuestions = 1
        ),
        ChallengeHistoryItem(
            id = "7",
            type = ChallengeType.MINI,
            title = "Stadium Secrets",
            dateText = "Jan 07, 4:15 PM",
            scorePercentage = 70,
            correctAnswers = 7,
            totalQuestions = 10
        )
    )
}