package com.example.tugass.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.tugass.data.RecipeRepository
import com.example.tugass.model.Recipe

enum class AppTab {
    HOME, CATEGORIES, FAVORITES, SHOPPING
}

class RecipeViewModel : ViewModel() {
    var currentTab by mutableStateOf(AppTab.HOME)
        private set

    var searchQuery by mutableStateOf("")
        private set

    var selectedCategory by mutableStateOf("Semua")
        private set

    var favoriteRecipeIds by mutableStateOf(setOf<String>("1", "2"))
        private set

    var selectedRecipe by mutableStateOf<Recipe?>(null)
        private set

    var servingMultiplier by mutableStateOf(1)
        private set

    var checkedIngredients by mutableStateOf(setOf<String>())
        private set

    var checkedShoppingItems by mutableStateOf(setOf<String>())
        private set

    fun setTab(tab: AppTab) {
        currentTab = tab
    }

    fun resetFilters() {
        searchQuery = ""
        selectedCategory = "Semua"
    }

    fun updateSearchQuery(query: String) {
        searchQuery = query
    }

    fun updateSelectedCategory(category: String) {
        selectedCategory = category
    }

    fun selectRecipe(recipe: Recipe?) {
        selectedRecipe = recipe
        recipe?.let {
            servingMultiplier = 1
            checkedIngredients = emptySet()
        }
    }

    fun toggleFavorite(recipeId: String) {
        favoriteRecipeIds = if (favoriteRecipeIds.contains(recipeId)) {
            favoriteRecipeIds - recipeId
        } else {
            favoriteRecipeIds + recipeId
        }
    }

    fun updateServingMultiplier(multiplier: Int) {
        if (multiplier in 1..8) {
            servingMultiplier = multiplier
        }
    }

    fun toggleIngredientCheck(ingredientName: String) {
        checkedIngredients = if (checkedIngredients.contains(ingredientName)) {
            checkedIngredients - ingredientName
        } else {
            checkedIngredients + ingredientName
        }
    }

    fun toggleShoppingItemCheck(item: String) {
        checkedShoppingItems = if (checkedShoppingItems.contains(item)) {
            checkedShoppingItems - item
        } else {
            checkedShoppingItems + item
        }
    }

    fun clearCheckedShoppingItems() {
        checkedShoppingItems = emptySet()
    }

    fun selectAllShoppingItems(items: List<String>) {
        checkedShoppingItems = items.toSet()
    }

    val filteredRecipes: List<Recipe>
        get() {
            return RecipeRepository.recipes.filter { recipe ->
                val matchesCategory = selectedCategory == "Semua" || recipe.category.equals(selectedCategory, ignoreCase = true)
                val matchesSearch = searchQuery.isBlank() ||
                        recipe.title.contains(searchQuery, ignoreCase = true) ||
                        recipe.ingredients.any { it.name.contains(searchQuery, ignoreCase = true) }
                matchesCategory && matchesSearch
            }
        }

    val favoriteRecipes: List<Recipe>
        get() = RecipeRepository.recipes.filter { favoriteRecipeIds.contains(it.id) }
}
