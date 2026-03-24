package com.commentarybox.official.presentation.ui.screens.insight.facts

/**
 * UI model for displaying interesting cricket facts
 */
data class InterestingFactDisplay(
    val id: Int,
    val factText: String,
    val category: FactCategory = FactCategory.GENERAL
)

/**
 * Categories for organizing facts
 */
enum class FactCategory(val displayName: String) {
    FAMOUS_RECORD("Famous Record"),
    PLAYER_NICKNAME("Player/ Nick Name"),
    WORLD_CUP("World Cup"),
    IPL("IPL"),
    MINI_CHALLENGES("Mini Challenges"),
    RULES("Rules"),
    STADIUM("Staydium"),
    TEAM("Team"),
    EQUIPMENT_TERMINOLOGY("Rquipment/ Cricket Terminology"),
    UNIQUE_RECORD("Insides/ Uniqe Record"),
    FACTS("Facts"),
    BOWLING("Bowling"),
    BATTING("Batting"),
    PLAYER_STATS("Famous Crickter/ Player Stats"),
    COMPARISON("Comparison"),
    HISTORICAL_RULES("Historical Rules"),
    INTERNATIONAL("International"),
    GENERAL("General")
}

/**
 * Sample facts for preview and initial testing
 */
object SampleFacts {
    val facts = listOf(
        InterestingFactDisplay(
            id = 1,
            factText = "Glenn McGrath took 71 wickets in World Cup history, the most ever",
            category = FactCategory.WORLD_CUP
        ),
        InterestingFactDisplay(
            id = 2,
            factText = "Sachin Tendulkar is the only player to score 100 international centuries",
            category = FactCategory.FAMOUS_RECORD
        ),
        InterestingFactDisplay(
            id = 3,
            factText = "IPL 2024 was won by Kolkata Knight Riders",
            category = FactCategory.IPL
        ),
        InterestingFactDisplay(
            id = 4,
            factText = "Lord's Cricket Ground in London is known as the 'Home of Cricket'",
            category = FactCategory.STADIUM
        ),
        InterestingFactDisplay(
            id = 5,
            factText = "Muttiah Muralitharan took 800 Test wickets, the most by any bowler",
            category = FactCategory.FAMOUS_RECORD
        ),
        InterestingFactDisplay(
            id = 6,
            factText = "The first Cricket World Cup was held in England in 1975",
            category = FactCategory.WORLD_CUP
        ),
        InterestingFactDisplay(
            id = 7,
            factText = "Virat Kohli is often called 'King Kohli'",
            category = FactCategory.PLAYER_NICKNAME
        ),
        InterestingFactDisplay(
            id = 8,
            factText = "A cricket team has 11 players on the field",
            category = FactCategory.TEAM
        ),
        InterestingFactDisplay(
            id = 9,
            factText = "The cricket ball is made of cork and covered with leather",
            category = FactCategory.EQUIPMENT_TERMINOLOGY
        ),
        InterestingFactDisplay(
            id = 10,
            factText = "Yuvraj Singh hit 6 sixes in one over against England in 2007",
            category = FactCategory.FAMOUS_RECORD
        )
    )
}