package com.example.commentarybox.presentation.ui.screens.challenges.home

data class ChallengeTypeDisplay(
    val id: String,
    val name: String,
    val description: String,
    val icon: String = "🎯",
    val questionCount: Int = 10
)

data class TodaysChallengeDisplay(
    val id: String,
    val title: String,
    val description: String,
    val challengeType: String,
    val imageUrl: String = ""
)

object ChallengesDummyData {
    val challengeTypes = listOf(
        ChallengeTypeDisplay(
            id = "1",
            name = "Famous Records",
            description = "Test your knowledge of cricket records",
            icon = "📊"
        ),
        ChallengeTypeDisplay(
            id = "2",
            name = "Player Nicknames",
            description = "Can you match players with their nicknames?",
            icon = "👤"
        ),
        ChallengeTypeDisplay(
            id = "3",
            name = "World Cup Trivia",
            description = "How well do you know World Cup history?",
            icon = "🏆"
        ),
        ChallengeTypeDisplay(
            id = "4",
            name = "Cricket Rules",
            description = "Master the rules of the game",
            icon = "📜"
        ),
        ChallengeTypeDisplay(
            id = "5",
            name = "Stadium Secrets",
            description = "Identify famous cricket venues",
            icon = "🏟️"
        ),
        ChallengeTypeDisplay(
            id = "6",
            name = "Team Trivia",
            description = "Test your team knowledge",
            icon = "🏴"
        ),
        ChallengeTypeDisplay(
            id = "7",
            name = "Historic Matches",
            description = "Remember legendary cricket moments",
            icon = "⚡"
        ),
        ChallengeTypeDisplay(
            id = "8",
            name = "Fast Facts",
            description = "Quick cricket trivia questions",
            icon = "💨"
        ),
        ChallengeTypeDisplay(
            id = "9",
            name = "Test Your Stats",
            description = "Number-based cricket challenges",
            icon = "🔢"
        ),
        ChallengeTypeDisplay(
            id = "10",
            name = "Cricket Legends",
            description = "Learn about cricket's greatest players",
            icon = "⭐"
        )
    )

    val todaysChallenge = TodaysChallengeDisplay(
        id = "today_1",
        title = "Today's Challenge",
        description = "Guess the stadium from clues",
        challengeType = "Stadium Secrets"
    )
}