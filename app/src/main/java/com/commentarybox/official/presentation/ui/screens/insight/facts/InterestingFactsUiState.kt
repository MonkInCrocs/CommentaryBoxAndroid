package com.commentarybox.official.presentation.ui.screens.insight.facts

/**
 * UI state for the Interesting Facts screen
 */
sealed class InterestingFactsUiState {

    /**
     * Loading state - shown when fetching facts
     */
    data object Loading : InterestingFactsUiState()

    /**
     * Success state - facts loaded successfully
     * @param facts List of interesting cricket facts to display
     * @param currentPage Current page index in the pager
     */
    data class Success(
        val facts: List<InterestingFactDisplay>,
        val currentPage: Int = 0
    ) : InterestingFactsUiState()

    /**
     * Error state - shown when facts cannot be loaded
     * @param message Error message to display
     */
    data class Error(
        val message: String = "Unable to load facts. Please try again."
    ) : InterestingFactsUiState()
}