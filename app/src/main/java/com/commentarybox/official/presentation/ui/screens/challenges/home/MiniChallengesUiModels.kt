package com.commentarybox.official.presentation.ui.screens.challenges.home

import com.commentarybox.official.R

object ChallengesDummyData {
    val challengeTypes = listOf(
        ChallengeTypeDisplay(
            id = "1",
            name = "Bowling Types",
            description = "Master your knowledge of bowling variations",
            iconRes = R.raw.asset_bowling,
            completedCount = 0
        ),
        ChallengeTypeDisplay(
            id = "2",
            name = "Cricket Terminology",
            description = "Terms every cricket fan should know",
            iconRes = R.raw.asset_batting,
            completedCount = 9
        ),
        ChallengeTypeDisplay(
            id = "3",
            name = "Famous Records",
            description = "Test your knowledge of cricket records",
            iconRes = R.raw.asset_famous_records,
            completedCount = 0
        ),
        ChallengeTypeDisplay(
            id = "4",
            name = "Format Rules",
            description = "How well do you know the game formats?",
            iconRes = R.raw.asset_rules,
            completedCount = 0
        ),
        ChallengeTypeDisplay(
            id = "5",
            name = "Historical Moments",
            description = "Relive the greatest moments in cricket",
            iconRes = R.raw.asset_historic,
            completedCount = 0
        ),
        ChallengeTypeDisplay(
            id = "6",
            name = "Match the Stadium",
            description = "Identify famous cricket venues",
            iconRes = R.raw.asset_stadium,
            completedCount = 0
        ),
        ChallengeTypeDisplay(
            id = "7",
            name = "Player Nicknames",
            description = "Match players with their nicknames",
            iconRes = R.raw.asset_player,
            completedCount = 0
        ),
        ChallengeTypeDisplay(
            id = "8",
            name = "Player Stats",
            description = "Crunch the numbers for your favorite players",
            iconRes = R.raw.asset_legends,
            completedCount = 0
        ),
        ChallengeTypeDisplay(
            id = "9",
            name = "Rule Scenarios",
            description = "What happens in these tricky situations?",
            iconRes = R.raw.asset_rules,
            completedCount = 0
        ),
        ChallengeTypeDisplay(
            id = "10",
            name = "Team Trivia",
            description = "All about your favorite teams",
            iconRes = R.raw.asset_team,
            completedCount = 0
        )
    )

    val todaysChallenge = TodaysChallengeDisplay(
        id = "today_1",
        title = "Today's Challenge",
        description = "Guess the stadium from clues",
        challengeType = "Match the Stadium"
    )
}