package com.example.tugass.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tugass.ui.screens.*
import com.example.tugass.ui.theme.TugassTheme
import com.example.tugass.ui.viewmodel.AppTab
import com.example.tugass.ui.viewmodel.RecipeViewModel

@Composable
fun RecipeApp(
    viewModel: RecipeViewModel = viewModel()
) {
    val currentTab = viewModel.currentTab
    val selectedRecipe = viewModel.selectedRecipe

    if (selectedRecipe != null) {
        DetailScreen(
            recipe = selectedRecipe,
            viewModel = viewModel,
            onBackClick = { viewModel.selectRecipe(null) }
        )
    } else {
        Scaffold(
            bottomBar = {
                NavigationBar {
                    NavigationBarItem(
                        selected = currentTab == AppTab.HOME,
                        onClick = { viewModel.setTab(AppTab.HOME) },
                        icon = { Icon(Icons.Default.Home, contentDescription = "Beranda") },
                        label = { Text("Beranda") }
                    )
                    NavigationBarItem(
                        selected = currentTab == AppTab.CATEGORIES,
                        onClick = { viewModel.setTab(AppTab.CATEGORIES) },
                        icon = { Icon(Icons.Default.Category, contentDescription = "Kategori") },
                        label = { Text("Kategori") }
                    )
                    NavigationBarItem(
                        selected = currentTab == AppTab.FAVORITES,
                        onClick = { viewModel.setTab(AppTab.FAVORITES) },
                        icon = { Icon(Icons.Default.Favorite, contentDescription = "Favorit") },
                        label = { Text("Favorit") }
                    )
                    NavigationBarItem(
                        selected = currentTab == AppTab.SHOPPING,
                        onClick = { viewModel.setTab(AppTab.SHOPPING) },
                        icon = { Icon(Icons.Default.ShoppingCart, contentDescription = "Belanja") },
                        label = { Text("Belanja") }
                    )
                }
            }
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                when (currentTab) {
                    AppTab.HOME -> HomeScreen(
                        viewModel = viewModel,
                        onRecipeClick = { recipe -> viewModel.selectRecipe(recipe) }
                    )
                    AppTab.CATEGORIES -> CategoriesScreen(
                        viewModel = viewModel
                    )
                    AppTab.FAVORITES -> FavoritesScreen(
                        viewModel = viewModel,
                        onRecipeClick = { recipe -> viewModel.selectRecipe(recipe) }
                    )
                    AppTab.SHOPPING -> ShoppingListScreen(
                        viewModel = viewModel
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun RecipeAppPreview() {
    TugassTheme {
        RecipeApp()
    }
}
