package com.example.commentarybox.presentation.ui.screens.challenges.quiz

data class QuizQuestionDisplay(
    val id: String,
    val questionText: String,
    val options: List<String>,
    val correctAnswerIndex: Int,
    val difficulty: String = "Medium"
)

data class QuizResultDisplay(
    val totalQuestions: Int,
    val correctAnswers: Int,
    val wrongAnswers: Int,
    val scorePercentage: Int
) {
    val passed: Boolean get() = scorePercentage >= 70
}

object QuizDummyData {
    val famousRecordsQuestions = listOf(
        QuizQuestionDisplay(
            id = "1",
            questionText = "Who holds the record for most ODI centuries?",
            options = listOf("Sachin Tendulkar", "Virat Kohli", "Ricky Ponting"),
            correctAnswerIndex = 0
        ),
        QuizQuestionDisplay(
            id = "2",
            questionText = "Who scored the fastest ODI century?",
            options = listOf("Shahid Afridi", "AB de Villiers", "Corey Anderson"),
            correctAnswerIndex = 1
        ),
        QuizQuestionDisplay(
            id = "3",
            questionText = "Highest individual Test score?",
            options = listOf("375 runs", "400 runs", "450 runs"),
            correctAnswerIndex = 1
        ),
        QuizQuestionDisplay(
            id = "4",
            questionText = "Most Test wickets by a bowler?",
            options = listOf("700", "800", "900"),
            correctAnswerIndex = 1
        ),
        QuizQuestionDisplay(
            id = "5",
            questionText = "Who hit the fastest T20I century?",
            options = listOf("Chris Gayle", "Rohit Sharma", "David Miller"),
            correctAnswerIndex = 1
        ),
        QuizQuestionDisplay(
            id = "6",
            questionText = "Highest team total in ODI cricket?",
            options = listOf("481/6", "498/4", "444/3"),
            correctAnswerIndex = 1
        ),
        QuizQuestionDisplay(
            id = "7",
            questionText = "Most runs in a single Test innings?",
            options = listOf("365", "400", "375"),
            correctAnswerIndex = 1
        ),
        QuizQuestionDisplay(
            id = "8",
            questionText = "Most wickets in a single Test match?",
            options = listOf("17", "19", "21"),
            correctAnswerIndex = 1
        ),
        QuizQuestionDisplay(
            id = "9",
            questionText = "Fastest Test century?",
            options = listOf("50 balls", "54 balls", "56 balls"),
            correctAnswerIndex = 2
        ),
        QuizQuestionDisplay(
            id = "10",
            questionText = "Most World Cup wins by a team?",
            options = listOf("3 times", "5 times", "4 times"),
            correctAnswerIndex = 1
        )
    )

    val playerNicknamesQuestions = listOf(
        QuizQuestionDisplay(
            id = "11",
            questionText = "Who is known as 'Captain Cool'?",
            options = listOf("MS Dhoni", "Virat Kohli", "Rohit Sharma"),
            correctAnswerIndex = 0
        ),
        QuizQuestionDisplay(
            id = "12",
            questionText = "Who is called the 'God of Cricket'?",
            options = listOf("Don Bradman", "Sachin Tendulkar", "Brian Lara"),
            correctAnswerIndex = 1
        ),
        QuizQuestionDisplay(
            id = "13",
            questionText = "Who is known as 'Master Blaster'?",
            options = listOf("Viv Richards", "Sachin Tendulkar", "Chris Gayle"),
            correctAnswerIndex = 1
        ),
        QuizQuestionDisplay(
            id = "14",
            questionText = "Who is called 'Hitman'?",
            options = listOf("Virat Kohli", "Rohit Sharma", "KL Rahul"),
            correctAnswerIndex = 1
        ),
        QuizQuestionDisplay(
            id = "15",
            questionText = "Who is known as 'The Wall'?",
            options = listOf("Rahul Dravid", "VVS Laxman", "Sourav Ganguly"),
            correctAnswerIndex = 0
        ),
        QuizQuestionDisplay(
            id = "16",
            questionText = "Who is called 'Universe Boss'?",
            options = listOf("AB de Villiers", "Chris Gayle", "David Warner"),
            correctAnswerIndex = 1
        ),
        QuizQuestionDisplay(
            id = "17",
            questionText = "Who is known as 'Dada'?",
            options = listOf("Sachin Tendulkar", "Sourav Ganguly", "Anil Kumble"),
            correctAnswerIndex = 1
        ),
        QuizQuestionDisplay(
            id = "18",
            questionText = "Who is called 'Mr. 360'?",
            options = listOf("AB de Villiers", "Jos Buttler", "Glenn Maxwell"),
            correctAnswerIndex = 0
        ),
        QuizQuestionDisplay(
            id = "19",
            questionText = "Who is known as 'King Kohli'?",
            options = listOf("Virat Kohli", "Rohit Sharma", "Shikhar Dhawan"),
            correctAnswerIndex = 0
        ),
        QuizQuestionDisplay(
            id = "20",
            questionText = "Who is called 'Boom Boom'?",
            options = listOf("Shahid Afridi", "Chris Gayle", "Brendon McCullum"),
            correctAnswerIndex = 0
        )
    )
}