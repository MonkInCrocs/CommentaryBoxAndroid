package com.example.commentarybox.presentation.ui.screens.player.comparison

/**
 * UI-specific models for Player Comparison screen
 * Display-only models (UI layer)
 */

/* ---------------- PLAYER ---------------- */

data class PlayerComparisonDisplay(
    val id: String,
    val name: String,
    val country: String,
    val countryCode: String,
    val role: PlayerRole,
    val imageUrl: String? = null
)

enum class PlayerRole {
    BATTER,
    BOWLER,
    ALL_ROUNDER
}

/* ---------------- FORMAT ---------------- */

enum class CricketFormat {
    TEST, ODI, T20I
}

/* ---------------- SECTIONS ---------------- */

data class ComparisonSectionUiModel(
    val title: String,
    val type: SectionType,
    val stats: List<ComparisonStatDisplay>
)

enum class SectionType {
    BATTING,
    BOWLING,
    ALL_ROUNDER_BATTING,
    ALL_ROUNDER_BOWLING
}

/* ---------------- STATS ---------------- */

data class ComparisonStatDisplay(
    val statKey: StatKey,
    val label: String,
    val playerOneValue: String,
    val playerTwoValue: String,
    val playerOneProgress: Float, // 0f–1f
    val playerTwoProgress: Float  // 0f–1f
)

enum class StatKey {
    // Batting
    MATCHES,
    INNINGS,
    RUNS,
    AVERAGE,
    STRIKE_RATE,
    HIGH_SCORE,
    FIFTIES,
    HUNDREDS,

    // Bowling
    WICKETS,
    BOWLING_AVERAGE,
    ECONOMY,
    BOWLING_STRIKE_RATE,
    BEST_BOWLING,
    THREE_WICKET_HAUL,
    FIVE_WICKET_HAUL
}

/* ---------------- DUMMY DATA (PREVIEW) ---------------- */

object PlayerComparisonDummyData {

    val kohli = PlayerComparisonDisplay(
        id = "1",
        name = "Virat Kohli",
        country = "India",
        countryCode = "IND",
        role = PlayerRole.BATTER
    )

    val rohit = PlayerComparisonDisplay(
        id = "2",
        name = "Rohit Sharma",
        country = "India",
        countryCode = "IND",
        role = PlayerRole.BATTER
    )

    val battingSection = ComparisonSectionUiModel(
        title = "Batting",
        type = SectionType.BATTING,
        stats = listOf(
            ComparisonStatDisplay(
                statKey = StatKey.MATCHES,
                label = "Matches",
                playerOneValue = "308",
                playerTwoValue = "276",
                playerOneProgress = 0.85f,
                playerTwoProgress = 0.76f
            ),
            ComparisonStatDisplay(
                statKey = StatKey.RUNS,
                label = "Runs",
                playerOneValue = "14,325",
                playerTwoValue = "11,429",
                playerOneProgress = 0.95f,
                playerTwoProgress = 0.76f
            ),
            ComparisonStatDisplay(
                statKey = StatKey.AVERAGE,
                label = "Average",
                playerOneValue = "58.67",
                playerTwoValue = "44.53",
                playerOneProgress = 0.88f,
                playerTwoProgress = 0.67f
            )
        )
    )

    val sections = listOf(battingSection)
}
