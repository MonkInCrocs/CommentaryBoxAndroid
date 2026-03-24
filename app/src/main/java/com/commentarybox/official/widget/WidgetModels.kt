package com.commentarybox.official.widget

data class WidgetUpcomingMatch(
    val team1Code: String,
    val team1FlagUrl: String?,
    val team2Code: String,
    val team2FlagUrl: String?,
    val startTimeMs: Long,
    val venue: String? = null
)

data class WidgetPreviousMatch(
    val team1Code: String,
    val team1FlagUrl: String?,
    val team2Code: String,
    val team2FlagUrl: String?,
    val winnerCode: String?,
    val team1Score: String,
    val team2Score: String
)

