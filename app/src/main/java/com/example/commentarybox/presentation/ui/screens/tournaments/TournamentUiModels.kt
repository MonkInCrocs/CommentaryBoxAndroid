package com.example.commentarybox.presentation.ui.screens.tournaments

enum class TournamentCategory {
    ALL,
    INTERNATIONAL,
    T20_LEAGUES,
    WOMEN
}

data class TournamentUi(
    val id: String,
    val name: String,
    val year: Int,
    val logoKey: String,
    val matches: Int,
    val startDate: String,
    val endDate: String,
    val category: TournamentCategory
)

data class TournamentYearSection(
    val year: Int,
    val tournaments: List<TournamentUi>
)
