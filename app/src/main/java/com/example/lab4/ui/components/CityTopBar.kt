package com.example.lab4.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.Composable

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CityTopBar(
    isShowingListPage: Boolean,
    onBackClick: () -> Unit,
    onMenuClick: () -> Unit,
    isExpanded: Boolean,
    title: String
) {
    TopAppBar(
        title = { Text(title) },
        navigationIcon = {
            if (!isShowingListPage) {
                IconButton(onClick = onBackClick) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Назад")
                }
            } else if (!isExpanded) {
                IconButton(onClick = onMenuClick) {
                    Icon(Icons.Default.Menu, contentDescription = "Меню")
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    )
}