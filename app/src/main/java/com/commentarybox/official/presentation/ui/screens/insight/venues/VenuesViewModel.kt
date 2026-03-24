package com.commentarybox.official.presentation.ui.screens.insight.venues

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.commentarybox.official.domain.models.Venue
import com.commentarybox.official.domain.repository.VenueRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class VenuesUiState {
    data object Loading : VenuesUiState()
    data class Success(
        val venues: List<Venue>,
        val currentPage: Int = 0
    ) : VenuesUiState()
    data class Error(val message: String) : VenuesUiState()
}

@HiltViewModel
class VenuesViewModel @Inject constructor(
    private val venueRepository: VenueRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<VenuesUiState>(VenuesUiState.Loading)
    val uiState: StateFlow<VenuesUiState> = _uiState.asStateFlow()

    init {
        loadVenues()
    }

    private fun loadVenues() {
        viewModelScope.launch {
            _uiState.value = VenuesUiState.Loading
            try {
                val venues = venueRepository.getAllVenues()
                _uiState.value = VenuesUiState.Success(venues)
            } catch (e: Exception) {
                _uiState.value = VenuesUiState.Error(e.message ?: "Failed to load venues")
            }
        }
    }

    fun updateCurrentPage(page: Int) {
        val currentState = _uiState.value
        if (currentState is VenuesUiState.Success) {
            _uiState.value = currentState.copy(currentPage = page)
        }
    }

    fun navigateToNext() {
        val currentState = _uiState.value
        if (currentState is VenuesUiState.Success) {
            if (currentState.currentPage < currentState.venues.size - 1) {
                _uiState.value = currentState.copy(currentPage = currentState.currentPage + 1)
            }
        }
    }

    fun navigateToPrevious() {
        val currentState = _uiState.value
        if (currentState is VenuesUiState.Success) {
            if (currentState.currentPage > 0) {
                _uiState.value = currentState.copy(currentPage = currentState.currentPage - 1)
            }
        }
    }
}
