package com.example.lab4.ui

import androidx.lifecycle.ViewModel
import com.example.lab4.data.CityCategory
import com.example.lab4.data.Place
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class CityViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(CityUiState())
    val uiState: StateFlow<CityUiState> = _uiState

    fun updateCategory(category: CityCategory) {
        _uiState.update {
            it.copy(selectedCategory = category, isShowingListPage = true)
        }
    }

    fun updateCurrentPlace(place: Place) {
        _uiState.update {
            it.copy(currentPlace = place, isShowingListPage = false)
        }
    }

    fun navigateBack() {
        _uiState.update { it.copy(isShowingListPage = true) }
    }
}