package com.example.tugass.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.tugass.data.RecipeRepository
import com.example.tugass.ui.viewmodel.AppTab
import com.example.tugass.ui.viewmodel.RecipeViewModel

data class CategoryUiModel(
    val name: String,
    val icon: ImageVector,
    val description: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoriesScreen(
    viewModel: RecipeViewModel
) {
    val categoriesList = listOf(
        CategoryUiModel("Tradisional", Icons.Default.Restaurant, "Resep warisan leluhur cita rasa autentik"),
        CategoryUiModel("Sehat", Icons.Default.Eco, "Menu bernutrisi tinggi & rendah kalori"),
        CategoryUiModel("Cepat & Praktis", Icons.Default.FlashOn, "Sajian kilat cocok untuk kesibukan"),
        CategoryUiModel("Dessert", Icons.Default.Cake, "Kue manis, kudapan & pencuci mulut"),
        CategoryUiModel("Minuman", Icons.Default.LocalBar, "Minuman segar pelepas dahaga")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Kategori Kuliner 🍲", fontWeight = FontWeight.Bold) }
            )
        }
    ) { paddingValues ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(categoriesList) { cat ->
                val count = RecipeRepository.recipes.count { it.category.equals(cat.name, ignoreCase = true) }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp)
                        .clickable {
                            viewModel.updateSelectedCategory(cat.name)
                            viewModel.setTab(AppTab.HOME)
                        },
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.primaryContainer,
                            modifier = Modifier.size(44.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = cat.icon,
                                    contentDescription = cat.name,
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                        Column {
                            Text(
                                text = cat.name,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "$count Resep",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
        }
    }
}
