package com.example.lab4.ui

import com.example.lab4.data.CityCategory
import com.example.lab4.data.LocalDataProvider
import com.example.lab4.data.Place

data class CityUiState(
    val categories: List<CityCategory> = CityCategory.values().toList(),
    val selectedCategory: CityCategory = CityCategory.Coffee,
    val currentPlace: Place = LocalDataProvider.places.first(),
    val isShowingListPage: Boolean = true
)