package com.example.commentarybox.presentation.screens.insight.facts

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
    RECORDS("Records"),
    PLAYERS("Players"),
    HISTORY("History"),
    RULES("Rules"),
    GENERAL("General")
}

/**
 * Sample facts for preview and initial testing
 */
object SampleFacts {
    val facts = listOf(
        InterestingFactDisplay(
            id = 1,
            factText = "Sachin Tendulkar is the only player to score 100 international centuries",
            category = FactCategory.RECORDS
        ),
        InterestingFactDisplay(
            id = 2,
            factText = "AB de Villiers scored the fastest ODI century in just 31 balls",
            category = FactCategory.RECORDS
        ),
        InterestingFactDisplay(
            id = 3,
            factText = "The first Cricket World Cup was held in England in 1975",
            category = FactCategory.HISTORY
        ),
        InterestingFactDisplay(
            id = 4,
            factText = "Brian Lara holds the record for highest Test score with 400 not out",
            category = FactCategory.RECORDS
        ),
        InterestingFactDisplay(
            id = 5,
            factText = "Muttiah Muralitharan took 800 Test wickets, the most by any bowler",
            category = FactCategory.RECORDS
        ),
        InterestingFactDisplay(
            id = 6,
            factText = "A cricket team has 11 players on the field",
            category = FactCategory.RULES
        ),
        InterestingFactDisplay(
            id = 7,
            factText = "Yuvraj Singh hit 6 sixes in one over against England in 2007",
            category = FactCategory.RECORDS
        ),
        InterestingFactDisplay(
            id = 8,
            factText = "Lord's Cricket Ground in London is known as the 'Home of Cricket'",
            category = FactCategory.HISTORY
        ),
        InterestingFactDisplay(
            id = 9,
            factText = "Virat Kohli averages over 50 in all three formats of international cricket",
            category = FactCategory.PLAYERS
        ),
        InterestingFactDisplay(
            id = 10,
            factText = "The cricket ball is made of cork and covered with leather",
            category = FactCategory.RULES
        )
    )
}