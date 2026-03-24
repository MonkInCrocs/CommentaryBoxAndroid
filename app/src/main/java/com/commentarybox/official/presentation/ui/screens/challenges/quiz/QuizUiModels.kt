package com.commentarybox.official.presentation.ui.screens.challenges.quiz

data class QuizQuestionDisplay(
    val id: String,
    val questionText: String,
    val options: List<String>,
    val correctAnswerIndex: Int,
    val difficulty: String = "Medium",
    val explanation: String = ""
)

data class QuizResultDisplay(
    val totalQuestions: Int,
    val correctAnswers: Int,
    val wrongAnswers: Int,
    val scorePercentage: Int,
    val message: String = ""
) {
    val passed: Boolean get() = scorePercentage >= 70
}

object QuizDummyData {
    val famousRecordsQuestions = listOf(
        QuizQuestionDisplay(
            id = "1",
            questionText = "Who holds the record for most international centuries?",
            options = listOf(
                "Sachin Tendulkar - 100",
                "Virat Kohli - 80",
                "Ricky Ponting - 71",
                "Kumar Sangakkara - 63"
            ),
            correctAnswerIndex = 0,
            explanation = "Sachin Tendulkar is the only player to score 100 international centuries"
        ),
        QuizQuestionDisplay(
            id = "2",
            questionText = "Who scored the fastest Test century?",
            options = listOf(
                "Brendon McCullum - 54 balls",
                "Viv Richards - 56 balls",
                "Adam Gilchrist - 57 balls",
                "Shahid Afridi - 60 balls"
            ),
            correctAnswerIndex = 0,
            explanation = "Brendon McCullum scored his century in just 54 balls against Pakistan in 2016"
        ),
        QuizQuestionDisplay(
            id = "3",
            questionText = "Highest individual Test score?",
            options = listOf(
                "Brian Lara - 400*",
                "Matthew Hayden - 380",
                "Virender Sehwag - 319",
                "Don Bradman - 334"
            ),
            correctAnswerIndex = 0,
            explanation = "Brian Lara scored 400 not out against England in 2004"
        ),
        QuizQuestionDisplay(
            id = "4",
            questionText = "Most Test wickets by a bowler?",
            options = listOf(
                "Muttiah Muralitharan - 800",
                "Shane Warne - 708",
                "Anil Kumble - 619",
                "James Anderson - 690"
            ),
            correctAnswerIndex = 0,
            explanation = "Muttiah Muralitharan holds the record with 800 Test wickets"
        ),
        QuizQuestionDisplay(
            id = "5",
            questionText = "Who hit the most sixes in international cricket?",
            options = listOf(
                "Rohit Sharma - 572",
                "Chris Gayle - 553",
                "Shahid Afridi - 476",
                "Brendon McCullum - 398"
            ),
            correctAnswerIndex = 0,
            explanation = "Rohit Sharma holds the record across all formats"
        ),
        QuizQuestionDisplay(
            id = "6",
            questionText = "Highest team total in ODI cricket?",
            options = listOf(
                "England - 498/4",
                "Australia - 481/6",
                "India - 465/9",
                "South Africa - 439/2"
            ),
            correctAnswerIndex = 0,
            explanation = "England scored 498/4 against Netherlands in 2022"
        ),
        QuizQuestionDisplay(
            id = "7",
            questionText = "Most runs in a single World Cup?",
            options = listOf(
                "Sachin Tendulkar - 673 (2003)",
                "Rohit Sharma - 648 (2019)",
                "Matthew Hayden - 659 (2007)",
                "Kumar Sangakkara - 541 (2015)"
            ),
            correctAnswerIndex = 0,
            explanation = "Sachin scored 673 runs in 2003 World Cup"
        ),
        QuizQuestionDisplay(
            id = "8",
            questionText = "Fastest ball ever bowled?",
            options = listOf(
                "Shoaib Akhtar - 161.3 km/h",
                "Brett Lee - 160.4 km/h",
                "Mitchell Starc - 160.0 km/h",
                "Shaun Tait - 161.1 km/h"
            ),
            correctAnswerIndex = 0,
            explanation = "Shoaib Akhtar bowled the fastest delivery against England in 2003"
        ),
        QuizQuestionDisplay(
            id = "9",
            questionText = "Best bowling figures in ODI?",
            options = listOf(
                "Chaminda Vaas - 8/19",
                "Glenn McGrath - 7/15",
                "Muttiah Muralitharan - 7/30",
                "Shahid Afridi - 7/12"
            ),
            correctAnswerIndex = 0,
            explanation = "Chaminda Vaas took 8/19 against Bangladesh in 2001"
        ),
        QuizQuestionDisplay(
            id = "10",
            questionText = "Most World Cup wins by a team?",
            options = listOf(
                "Australia - 5",
                "India - 2",
                "West Indies - 2",
                "England - 1"
            ),
            correctAnswerIndex = 0,
            explanation = "Australia has won the most World Cups with 5 titles"
        )
    )

    val playerNicknamesQuestions = listOf(
        QuizQuestionDisplay(
            id = "11",
            questionText = "Who is known as 'Captain Cool'?",
            options = listOf("MS Dhoni", "Virat Kohli", "Rohit Sharma", "Steve Smith"),
            correctAnswerIndex = 0,
            explanation = "MS Dhoni earned this nickname for his calm demeanor under pressure"
        ),
        QuizQuestionDisplay(
            id = "12",
            questionText = "Who is called the 'Master Blaster'?",
            options = listOf("Sachin Tendulkar", "Viv Richards", "Chris Gayle", "AB de Villiers"),
            correctAnswerIndex = 0,
            explanation = "Sachin Tendulkar is famously known as the Master Blaster"
        ),
        QuizQuestionDisplay(
            id = "13",
            questionText = "Who is known as 'The Wall'?",
            options = listOf("Rahul Dravid", "VVS Laxman", "Cheteshwar Pujara", "Sourav Ganguly"),
            correctAnswerIndex = 0,
            explanation = "Rahul Dravid earned this for his solid defensive technique"
        ),
        QuizQuestionDisplay(
            id = "14",
            questionText = "Who is called 'Hitman'?",
            options = listOf("Rohit Sharma", "Virat Kohli", "KL Rahul", "Shikhar Dhawan"),
            correctAnswerIndex = 0,
            explanation = "Rohit Sharma is known as Hitman for his aggressive batting"
        ),
        QuizQuestionDisplay(
            id = "15",
            questionText = "Who is called 'Universe Boss'?",
            options = listOf("Chris Gayle", "AB de Villiers", "David Warner", "Glenn Maxwell"),
            correctAnswerIndex = 0,
            explanation = "Chris Gayle gave himself this nickname"
        ),
        QuizQuestionDisplay(
            id = "16",
            questionText = "Who is called 'Mr. 360'?",
            options = listOf("AB de Villiers", "Glenn Maxwell", "Jos Buttler", "Kevin Pietersen"),
            correctAnswerIndex = 0,
            explanation = "AB de Villiers can hit shots all around the ground"
        ),
        QuizQuestionDisplay(
            id = "17",
            questionText = "Who is known as 'Punter'?",
            options = listOf("Ricky Ponting", "Matthew Hayden", "Adam Gilchrist", "Steve Waugh"),
            correctAnswerIndex = 0,
            explanation = "Ricky Ponting's nickname from his love of horse racing"
        ),
        QuizQuestionDisplay(
            id = "18",
            questionText = "Who is called 'Boom Boom'?",
            options = listOf("Shahid Afridi", "Chris Gayle", "Brendon McCullum", "Virender Sehwag"),
            correctAnswerIndex = 0,
            explanation = "Shahid Afridi is known for his explosive batting"
        ),
        QuizQuestionDisplay(
            id = "19",
            questionText = "Who is known as 'Sultan of Swing'?",
            options = listOf("Wasim Akram", "James Anderson", "Glenn McGrath", "Dale Steyn"),
            correctAnswerIndex = 0,
            explanation = "Wasim Akram mastered swing bowling"
        ),
        QuizQuestionDisplay(
            id = "20",
            questionText = "Who is called 'Sanga'?",
            options = listOf("Kumar Sangakkara", "Sanath Jayasuriya", "Mahela Jayawardene", "Angelo Mathews"),
            correctAnswerIndex = 0,
            explanation = "Kumar Sangakkara's short nickname"
        )
    )
}