package com.example.lab4.data

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Coffee
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Park
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.lab4.R

enum class CityCategory(
    @StringRes val titleRes: Int,
    val icon: ImageVector
) {
    Coffee(R.string.cat_coffee, Icons.Default.Coffee),
    Parks(R.string.cat_parks, Icons.Default.Park),
    Restaurants(R.string.cat_restaurants, Icons.Default.Restaurant),
    About(R.string.cat_about, Icons.Default.Info)
}