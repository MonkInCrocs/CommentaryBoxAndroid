package com.example.commentarybox.presentation.ui.screens.matchdetails

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.commentarybox.data.mapper.toMatchDetailsUi
import com.example.commentarybox.domain.repository.MatchDetailsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import androidx.lifecycle.viewModelScope
import com.example.commentarybox.domain.models.Match
import com.example.commentarybox.domain.repository.MatchRepository
import com.example.commentarybox.presentation.ui.mappers.toLiveMatchUi
import dagger.hilt.android.lifecycle.HiltViewModel
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class MatchDetailsViewModel @Inject constructor(
    private val repository: MatchRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<MatchDetailsUiState?>(null)
    val uiState: StateFlow<MatchDetailsUiState?> = _uiState

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading
    fun loadMatch(matchId: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val match: Match? = repository.getMatchDetails(matchId)
                val ui = match?.toMatchDetailsUi()
                // ✅ ADD LOG HERE
                Log.d(
                    "SCORECARD_DEBUG",
                    "innings=${ui?.scorecard?.innings?.size}"
                )
                _uiState.value = ui
            } catch (e: Exception) {
                Log.e("MATCH_DETAILS", "Failed", e)
                _uiState.value = null
            } finally {
                _isLoading.value = false
            }
        }
    }
    fun onTabSelected(tab: MatchTab) {
        _uiState.update { it?.copy(selectedTab = tab) }
    }
}

//@HiltViewModel
//class MatchDetailsViewModel @Inject constructor(
//    private val supabase: SupabaseClient
//) : ViewModel() {
//
//    private val _uiState = MutableStateFlow<MatchDetailsUiState?>(null)
//    val uiState: StateFlow<MatchDetailsUiState?> = _uiState
//
//    fun loadMatch(matchId: Int) {
//        viewModelScope.launch {
//            try {
//                val match = supabase
//                    .from("match")
//                    .select { filter { eq("matchid", matchId) } }
//                    .decodeSingleOrNull<Match>()
//
//                match?.let {
//                    _uiState.value = it.toMatchDetailsUi()
//                }
//            } catch (e: Exception) {
//                e.printStackTrace()
//            }
//        }
//    }
//    fun onTabSelected(tab: MatchTab) {
//        _uiState.update { it?.copy(selectedTab = tab) }
//    }
//}

/* ---------- Match Type ---------- */

enum class MatchType {
    LIVE,
    PAST,
    UPCOMING
}
