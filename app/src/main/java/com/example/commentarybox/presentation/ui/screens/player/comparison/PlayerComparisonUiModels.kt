package com.example.commentarybox.presentation.ui.screens.player.comparison

/**
 * UI-specific models for Player Comparison screen
 * These are display models, not domain models
 */

data class PlayerComparisonDisplay(
    val id: String,
    val name: String,
    val country: String,
    val countryCode: String,
    val role: String,
    val imageUrl: String? = null
)

data class ComparisonStatDisplay(
    val statName: String,
    val playerOneValue: String,
    val playerTwoValue: String,
    val playerOneProgress: Float, // 0.0 to 1.0 for bar width
    val playerTwoProgress: Float  // 0.0 to 1.0 for bar width
)

enum class CricketFormat {
    TEST, ODI, T20I
}

// Dummy data for preview/testing
object PlayerComparisonDummyData {
    val kohli = PlayerComparisonDisplay(
        id = "1",
        name = "Virat Kohli",
        country = "India",
        countryCode = "IND",
        role = "Batsman"
    )

    val rohit = PlayerComparisonDisplay(
        id = "2",
        name = "Rohit Sharma",
        country = "India",
        countryCode = "IND",
        role = "Batsman"
    )

    val sampleStats = listOf(
        ComparisonStatDisplay("Matches", "308", "276", 0.85f, 0.76f),
        ComparisonStatDisplay("Runs", "14,325", "11,429", 0.95f, 0.76f),
        ComparisonStatDisplay("Average", "58.67", "44.53", 0.88f, 0.67f),
        ComparisonStatDisplay("Strike Rate", "93.32", "92.86", 0.72f, 0.71f),
        ComparisonStatDisplay("High Score", "183", "264", 0.48f, 0.70f)
    )
}