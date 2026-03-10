package com.example.commentarybox.presentation.ui.screens.insight.facts

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

import com.example.commentarybox.domain.repository.FactsRepository

/**
 * ViewModel for managing Interesting Facts screen state
 */
@HiltViewModel
class InterestingFactsViewModel @Inject constructor(
    private val factsRepository: FactsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<InterestingFactsUiState>(
        InterestingFactsUiState.Loading
    )
    val uiState: StateFlow<InterestingFactsUiState> = _uiState.asStateFlow()

    init {
        loadFacts()
    }

    /**
     * Load facts from repository
     * Currently uses sample data, will be replaced with API call
     */
    private fun loadFacts() {
        viewModelScope.launch {
            try {
                // Simulate loading
                val facts = factsRepository.getAllFacts()

                if (facts.isEmpty()) {
                    _uiState.value = InterestingFactsUiState.Error("No facts found")
                    return@launch
                }

                val displayFacts = facts.mapIndexed { index, fact ->
                    InterestingFactDisplay(
                        id = index,
                        factText = fact.fact,
                        category = parseCategory(fact.type)
                    )
                }

                _uiState.value = InterestingFactsUiState.Success(
                    facts = displayFacts,
                    currentPage = 0
                )
            } catch (e: Exception) {
                _uiState.value = InterestingFactsUiState.Error(
                    message = e.message ?: "Unable to load facts"
                )
            }
        }
    }

    /**
     * Update current page when user swipes
     */
    fun updateCurrentPage(page: Int) {
        val currentState = _uiState.value
        if (currentState is InterestingFactsUiState.Success) {
            _uiState.value = currentState.copy(currentPage = page)
        }
    }

    fun navigateToNext() {
        val currentState = _uiState.value
        if (currentState is InterestingFactsUiState.Success) {
            if (currentState.currentPage < currentState.facts.size - 1) {
                _uiState.value = currentState.copy(currentPage = currentState.currentPage + 1)
            }
        }
    }

    fun navigateToPrevious() {
        val currentState = _uiState.value
        if (currentState is InterestingFactsUiState.Success) {
            if (currentState.currentPage > 0) {
                _uiState.value = currentState.copy(currentPage = currentState.currentPage - 1)
            }
        }
    }

    /**
     * Retry loading facts after error
     */
    fun retry() {
        _uiState.value = InterestingFactsUiState.Loading
        loadFacts()
    }

    private fun parseCategory(type: String): FactCategory {
        return try {
            // Map common database strings to new categories
            val normalizedType = type.uppercase().trim().replace(" ", "_")
            if (normalizedType == "RECORDS") return FactCategory.FAMOUS_RECORD
            if (normalizedType == "PLAYERS") return FactCategory.PLAYER_STATS
            if (normalizedType == "HISTORY") return FactCategory.HISTORICAL_RULES
            
            FactCategory.valueOf(normalizedType)
        } catch (e: Exception) {
            FactCategory.GENERAL
        }
    }
}