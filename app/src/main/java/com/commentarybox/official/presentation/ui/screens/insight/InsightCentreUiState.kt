package com.commentarybox.official.presentation.ui.screens.insight

data class InsightCentreUiState(
    val selectedTab: InsightTab = InsightTab.ALL,
    val venues: List<VenueDisplay> = emptyList(),
    val rules: List<RuleDisplay> = emptyList(),
    val matchBasics: List<MatchBasicDisplay> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)