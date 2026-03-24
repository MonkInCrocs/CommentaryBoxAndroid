package com.commentarybox.official.presentation.ui.screens.insight.facts

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

import com.commentarybox.official.domain.repository.FactsRepository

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
                }.shuffled()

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

    private fun parseCategory(type: String?): FactCategory {
        if (type == null) return FactCategory.GENERAL
        
        val normalized = type.lowercase().trim()
        return when {
            normalized.contains("famous record") -> FactCategory.FAMOUS_RECORD
            normalized.contains("nick name") || normalized.contains("legends") -> FactCategory.PLAYER_NICKNAME
            normalized.contains("world cup") -> FactCategory.WORLD_CUP
            normalized.contains("ipl") -> FactCategory.IPL
            normalized.contains("mini challenges") -> FactCategory.MINI_CHALLENGES
            normalized.contains("rules") && !normalized.contains("historic") -> FactCategory.RULES
            normalized.contains("stadium") || normalized.contains("staydium") -> FactCategory.STADIUM
            normalized.contains("team") && !normalized.contains("international") && !normalized.contains("national") -> FactCategory.TEAM
            normalized.contains("equipment") || normalized.contains("terminology") -> FactCategory.EQUIPMENT_TERMINOLOGY
            normalized.contains("unique") || normalized.contains("insides") -> FactCategory.UNIQUE_RECORD
            normalized.contains("facts") || normalized.contains("fast") -> FactCategory.FACTS
            normalized.contains("bowling") -> FactCategory.BOWLING
            normalized.contains("batting") -> FactCategory.BATTING
            normalized.contains("player stats") || normalized.contains("famous crickter") -> FactCategory.PLAYER_STATS
            normalized.contains("comparison") || normalized.contains("compare") -> FactCategory.COMPARISON
            normalized.contains("historical") || normalized.contains("historic") -> FactCategory.HISTORICAL_RULES
            normalized.contains("international") || normalized.contains("national") -> FactCategory.INTERNATIONAL
            else -> FactCategory.GENERAL
        }
    }
}