package com.example.commentarybox.presentation.screens.insight.facts

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for managing Interesting Facts screen state
 */
@HiltViewModel
class InterestingFactsViewModel @Inject constructor(
    // TODO: Inject repository when backend is ready
    // private val factsRepository: FactsRepository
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
                // TODO: Replace with actual repository call
                // val facts = factsRepository.getFacts()

                val facts = SampleFacts.facts

                _uiState.value = InterestingFactsUiState.Success(
                    facts = facts,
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

    /**
     * Retry loading facts after error
     */
    fun retry() {
        _uiState.value = InterestingFactsUiState.Loading
        loadFacts()
    }
}