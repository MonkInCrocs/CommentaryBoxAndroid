package com.example.commentarybox.presentation.ui.screens.challenges.home

object ChallengesDummyData {
    val challengeTypes = listOf(
        ChallengeTypeDisplay(
            id = "1",
            name = "Famous Records",
            description = "Test your knowledge of cricket records",
            icon = "📊",
            questionCount = 10
        ),
        ChallengeTypeDisplay(
            id = "2",
            name = "Player Nicknames",
            description = "Match players with their nicknames",
            icon = "👤",
            questionCount = 10
        ),
        ChallengeTypeDisplay(
            id = "3",
            name = "World Cup Trivia",
            description = "How well do you know World Cup history?",
            icon = "🏆",
            questionCount = 10
        ),
        ChallengeTypeDisplay(
            id = "4",
            name = "Cricket Rules",
            description = "Master the rules of the game",
            icon = "📖",
            questionCount = 10
        ),
        ChallengeTypeDisplay(
            id = "5",
            name = "Stadium Secrets",
            description = "Identify famous cricket venues",
            icon = "🏟️",
            questionCount = 10
        ),
        ChallengeTypeDisplay(
            id = "6",
            name = "Team Trivia",
            description = "Test your team knowledge",
            icon = "🛡️",
            questionCount = 10
        ),
        ChallengeTypeDisplay(
            id = "7",
            name = "Historic Matches",
            description = "Remember legendary cricket moments",
            icon = "📜",
            questionCount = 10
        ),
        ChallengeTypeDisplay(
            id = "8",
            name = "Fast Facts",
            description = "Quick cricket trivia questions",
            icon = "⚡",
            questionCount = 10
        ),
        ChallengeTypeDisplay(
            id = "9",
            name = "Test Your Stats",
            description = "Number-based cricket challenges",
            icon = "🔢",
            questionCount = 10
        ),
        ChallengeTypeDisplay(
            id = "10",
            name = "Cricket Legends",
            description = "Learn about cricket's greatest players",
            icon = "⭐",
            questionCount = 10
        )
    )

    val todaysChallenge = TodaysChallengeDisplay(
        id = "today_1",
        title = "Today's Challenge",
        description = "Guess the stadium from clues",
        challengeType = "Stadium Secrets"
    )
}