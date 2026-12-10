package com.example.tugass.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.tugass.ui.viewmodel.RecipeViewModel

import androidx.compose.foundation.clickable
import com.example.tugass.ui.viewmodel.AppTab

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShoppingListScreen(
    viewModel: RecipeViewModel
) {
    // Gather all ingredients from favorite recipes as a shopping list preview
    val allIngredients = viewModel.favoriteRecipes.flatMap { recipe ->
        recipe.ingredients.map { "${it.name} (${it.amount} ${it.unit}) - ${recipe.title}" }
    }.distinct()

    val checkedItems = viewModel.checkedShoppingItems

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Daftar Belanja Bahan 🛒", fontWeight = FontWeight.Bold) },
                actions = {
                    if (allIngredients.isNotEmpty()) {
                        TextButton(onClick = {
                            if (checkedItems.size == allIngredients.size) {
                                viewModel.clearCheckedShoppingItems()
                            } else {
                                viewModel.selectAllShoppingItems(allIngredients)
                            }
                        }) {
                            Text(if (checkedItems.size == allIngredients.size) "Batal Semua" else "Centang Semua")
                        }
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(MaterialTheme.colorScheme.background)
        ) {
            if (allIngredients.isEmpty()) {
                Column(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Default.ShoppingCart,
                        contentDescription = "No Shopping List",
                        modifier = Modifier.size(64.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Daftar Belanja Masih Kosong",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Tambahkan resep ke Favorit untuk otomatis mengumpulkan daftar bahan belanjaan Anda.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(20.dp))
                    Button(onClick = { viewModel.setTab(AppTab.HOME) }) {
                        Text("Jelajahi Resep 🍲")
                    }
                }
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Bahan dari Resep Favorit Anda (${checkedItems.size}/${allIngredients.size}):",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.padding(bottom = 8.dp)
                            )
                            if (checkedItems.isNotEmpty()) {
                                TextButton(onClick = { viewModel.clearCheckedShoppingItems() }) {
                                    Text("Hapus Centang")
                                }
                            }
                        }
                    }
                    items(allIngredients) { item ->
                        val isChecked = checkedItems.contains(item)
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { viewModel.toggleShoppingItemCheck(item) },
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (isChecked) MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f) else MaterialTheme.colorScheme.surface
                            )
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Checkbox(
                                    checked = isChecked,
                                    onCheckedChange = { viewModel.toggleShoppingItemCheck(item) }
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = item,
                                    style = MaterialTheme.typography.bodyMedium,
                                    textDecoration = if (isChecked) TextDecoration.LineThrough else TextDecoration.None,
                                    color = if (isChecked) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
