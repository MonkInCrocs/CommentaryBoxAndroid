package com.example.commentarybox.presentation.ui.screens.insight.facts

data class CricketFactDisplay(
    val id: String,
    val question: String,
    val answer: String,
    val imageUrl: String? = null,
    val category: String = "General"  // Records, Players, History, Rules
)

// Dummy data
object InterestingFactsDummyData {
    val facts = listOf(
        CricketFactDisplay(
            id = "1",
            question = "The only player to score 100 international centuries?",
            answer = "Sachin Tendulkar",
            category = "Records"
        ),
        CricketFactDisplay(
            id = "2",
            question = "Who hit the fastest century in ODI cricket?",
            answer = "AB de Villiers (31 balls)",
            category = "Records"
        ),
        CricketFactDisplay(
            id = "3",
            question = "Which country hosted the first Cricket World Cup?",
            answer = "England (1975)",
            category = "History"
        ),
        CricketFactDisplay(
            id = "4",
            question = "What is the highest individual score in Test cricket?",
            answer = "Brian Lara (400 not out)",
            category = "Records"
        ),
        CricketFactDisplay(
            id = "5",
            question = "Who has taken the most wickets in Test cricket?",
            answer = "Muttiah Muralitharan (800 wickets)",
            category = "Records"
        ),
        CricketFactDisplay(
            id = "6",
            question = "What does LBW stand for in cricket?",
            answer = "Leg Before Wicket",
            category = "Rules"
        ),
        CricketFactDisplay(
            id = "7",
            question = "Who is known as the 'God of Cricket'?",
            answer = "Sachin Tendulkar",
            category = "Players"
        ),
        CricketFactDisplay(
            id = "8",
            question = "How many players are there in a cricket team?",
            answer = "11 Players",
            category = "Rules"
        ),
        CricketFactDisplay(
            id = "9",
            question = "Which stadium is known as the 'Home of Cricket'?",
            answer = "Lord's Cricket Ground, London",
            category = "History"
        ),
        CricketFactDisplay(
            id = "10",
            question = "What is a hat-trick in cricket?",
            answer = "Taking 3 wickets in 3 consecutive balls",
            category = "Rules"
        )
    )
}