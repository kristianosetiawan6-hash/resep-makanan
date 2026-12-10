package com.example.tugass.model

data class Ingredient(
    val name: String,
    val amount: Double,
    val unit: String
)

data class CookingStep(
    val stepNumber: Int,
    val title: String,
    val description: String
)

data class Nutrition(
    val calories: Int,
    val protein: Int, // in grams
    val carbs: Int,   // in grams
    val fat: Int      // in grams
)

data class Recipe(
    val id: String,
    val title: String,
    val category: String,
    val description: String,
    val prepTimeMinutes: Int,
    val cookTimeMinutes: Int,
    val baseServings: Int,
    val rating: Double,
    val reviewCount: Int,
    val author: String,
    val imageUrl: String, // placeholder identifier or image keyword
    val nutrition: Nutrition,
    val ingredients: List<Ingredient>,
    val steps: List<CookingStep>,
    val isFeatured: Boolean = false
)
