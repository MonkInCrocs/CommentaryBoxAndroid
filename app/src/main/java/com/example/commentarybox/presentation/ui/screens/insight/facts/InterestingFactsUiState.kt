package com.example.commentarybox.presentation.ui.screens.insight.facts

data class InterestingFactsUiState(
    val facts: List<CricketFactDisplay> = emptyList(),
    val currentFactIndex: Int = 0,
    val isLoading: Boolean = false,
    val error: String? = null
)