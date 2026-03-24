package com.commentarybox.official.presentation.ui.screens.insight

enum class InsightTab {
    ALL, VENUES, RULES, BASICS
}

data class VenueDisplay(
    val id: String,
    val name: String,
    val location: String,
    val description: String,
    val capacity: Int,
    val imageUrl: String? = null
)

data class RuleDisplay(
    val id: String,
    val name: String,
    val description: String,
    val iconName: String // For future icon support
)

data class MatchBasicDisplay(
    val id: String,
    val formatName: String,
    val description: String,
    val points: List<String>
)

// Dummy data
object InsightDummyData {
    val venues = listOf(
        VenueDisplay(
            id = "1",
            name = "Wankhede Stadium",
            location = "Mumbai, India",
            description = "Historic venue known for batting-friendly pitches",
            capacity = 33108
        ),
        VenueDisplay(
            id = "2",
            name = "Eden Gardens",
            location = "Kolkata, India",
            description = "One of the oldest and largest cricket stadiums",
            capacity = 68349
        ),
        VenueDisplay(
            id = "3",
            name = "Lord's Cricket Ground",
            location = "London, England",
            description = "The home of cricket, iconic venue with rich history",
            capacity = 31100
        )
    )

    val rules = listOf(
        RuleDisplay(
            id = "1",
            name = "LBW (Leg Before Wicket)",
            description = "Batsman is out if the ball hits the leg before hitting the bat, and would have hit the stumps",
            iconName = "lbw"
        ),
        RuleDisplay(
            id = "2",
            name = "No Ball",
            description = "Bowler delivers a bowler oversteps, or ball is too high. Results in 1 extra run and re-bowl",
            iconName = "no_ball"
        ),
        RuleDisplay(
            id = "3",
            name = "Wide Ball",
            description = "Ball bowled too wide of the batsman. Results in 1 extra run and re-bowl",
            iconName = "wide"
        ),
        RuleDisplay(
            id = "4",
            name = "Free Hit",
            description = "After a no ball, batsman cannot be out except run out on next delivery",
            iconName = "free_hit"
        )
    )

    val matchBasics = listOf(
        MatchBasicDisplay(
            id = "1",
            formatName = "T20 Format",
            description = "Quick and Exciting",
            points = listOf(
                "20 overs per side",
                "Each over has 6 balls",
                "Fast-paced, high-scoring"
            )
        ),
        MatchBasicDisplay(
            id = "2",
            formatName = "ODI Format",
            description = "One Day International",
            points = listOf(
                "50 overs per side",
                "Duration: ~8 hours",
                "Strategic gameplay"
            )
        ),
        MatchBasicDisplay(
            id = "3",
            formatName = "Test Format",
            description = "The Ultimate Test",
            points = listOf(
                "5 days, 2 innings each",
                "90 overs per day",
                "True test of skill and endurance"
            )
        )
    )
}