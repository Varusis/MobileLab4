package com.example.lab4.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lab4.data.CityCategory
import com.example.lab4.data.LocalDataProvider
import com.example.lab4.ui.components.CityTopBar
import com.example.lab4.ui.screens.*
import kotlinx.coroutines.launch

@Composable
fun CityApp(windowSize: WindowWidthSizeClass) {
    val viewModel: CityViewModel = viewModel()
    val uiState by viewModel.uiState.collectAsState()
    val scope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(DrawerValue.Closed)

    val isExpanded = windowSize == WindowWidthSizeClass.Expanded

    BackHandler(enabled = !uiState.isShowingListPage) {
        viewModel.navigateBack()
    }

    if (isExpanded) {
        PermanentNavigationDrawer(
            drawerContent = {
                PermanentDrawerSheet(Modifier.width(240.dp)) {
                    Spacer(Modifier.height(12.dp))
                    NavigationDrawerContent(uiState, viewModel)
                }
            }
        ) {
            MainScaffold(uiState, viewModel, isExpanded, drawerState, scope)
        }
    } else {
        ModalNavigationDrawer(
            drawerState = drawerState,
            drawerContent = {
                ModalDrawerSheet {
                    Spacer(Modifier.height(12.dp))
                    NavigationDrawerContent(uiState, viewModel, onAction = {
                        scope.launch { drawerState.close() }
                    })
                }
            }
        ) {
            MainScaffold(uiState, viewModel, isExpanded, drawerState, scope)
        }
    }
}

@Composable
fun NavigationDrawerContent(
    uiState: CityUiState,
    viewModel: CityViewModel,
    onAction: () -> Unit = {}
) {
    uiState.categories.forEach { category ->
        NavigationDrawerItem(
            label = { Text(stringResource(category.titleRes)) },
            selected = uiState.selectedCategory == category,
            onClick = {
                viewModel.updateCategory(category)
                onAction()
            },
            icon = { Icon(category.icon, null) },
            modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
        )
    }
}

@Composable
fun MainScaffold(
    uiState: CityUiState,
    viewModel: CityViewModel,
    isExpanded: Boolean,
    drawerState: DrawerState,
    scope: kotlinx.coroutines.CoroutineScope
) {
    Scaffold(
        topBar = {
            CityTopBar(
                isShowingListPage = uiState.isShowingListPage,
                onBackClick = { viewModel.navigateBack() },
                onMenuClick = { scope.launch { drawerState.open() } },
                isExpanded = isExpanded,
                title = stringResource(uiState.selectedCategory.titleRes)
            )
        },
        bottomBar = {
            if (!isExpanded) {
                NavigationBar {
                    uiState.categories.take(3).forEach { category ->
                        NavigationBarItem(
                            selected = uiState.selectedCategory == category,
                            onClick = { viewModel.updateCategory(category) },
                            icon = { Icon(category.icon, null) },
                            label = { Text(stringResource(category.titleRes)) }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        AppNavigationContent(uiState, viewModel, Modifier.padding(innerPadding))
    }
}

@Composable
fun AppNavigationContent(
    uiState: CityUiState,
    viewModel: CityViewModel,
    modifier: Modifier = Modifier
) {
    when (uiState.selectedCategory) {
        CityCategory.About -> AboutScreen(modifier)
        else -> {
            val places = LocalDataProvider.places.filter { it.category == uiState.selectedCategory }
            if (uiState.isShowingListPage) {
                PlaceListScreen(
                    places = places,
                    onPlaceClick = { viewModel.updateCurrentPlace(it) },
                    modifier = modifier
                )
            } else {
                PlaceDetailScreen(
                    place = uiState.currentPlace,
                    modifier = modifier
                )
            }
        }
    }
}