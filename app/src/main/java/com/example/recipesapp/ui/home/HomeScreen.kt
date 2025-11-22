package com.example.recipesapp.ui.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.recipesapp.ui.components.*

@Composable
fun HomeScreen(
    viewModel: HomeViewModel
) {
    val isLoading = viewModel.isLoading.value
    val recent = viewModel.recentRecipes.value
    val all = viewModel.allRecipes.value
    val selected = viewModel.selectedRecipe.value
    val showModal = viewModel.showModal.value

    Box {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            item {
                Text("Hola", style = MaterialTheme.typography.bodyLarge)
                Text(
                    "Crea, cocina, comparte y disfruta",
                    style = MaterialTheme.typography.headlineMedium
                )
                Spacer(Modifier.height(16.dp))

                OutlinedTextField(
                    value = "",
                    onValueChange = {},
                    enabled = false,
                    placeholder = { Text("Escribe tus ingredientes...") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(24.dp))

                Text("Tus recetas recientes", style = MaterialTheme.typography.titleLarge)
                Spacer(Modifier.height(8.dp))
            }
            item {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(recent) { recipe ->
                        RecipeCard(recipe = recipe) {
                            viewModel.openRecipe(recipe)
                        }
                    }
                }
                Spacer(Modifier.height(24.dp))
            }
            item {
                Text("Ideas rápidas", style = MaterialTheme.typography.titleLarge)
                Spacer(Modifier.height(8.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Chip("Rápidas (10 min)")
                    Chip("Pocas calorías")
                    Chip("Sin horno")
                }
                Spacer(Modifier.height(16.dp))
                QuickIdeaCard()
                Spacer(Modifier.height(24.dp))
                Text("Todas tus recetas", style = MaterialTheme.typography.titleLarge)
                Spacer(Modifier.height(8.dp))
            }
            items(all) { recipe ->
                RecipeRow(recipe = recipe) {
                    viewModel.openRecipe(recipe)
                }
                Spacer(Modifier.height(8.dp))
            }
        }

        if (isLoading) {
            LoadingOverlay()
        }

        if (showModal && selected != null) {
            RecipeDetailModal(recipe = selected) {
                viewModel.closeModal()
            }
        }
    }
}

@Composable
fun QuickIdeaCard() {
    Surface(
        tonalElevation = 2.dp,
        shape = MaterialTheme.shapes.large,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                "¿No sabes qué cocinar hoy?",
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                "Genera una receta aleatoria",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
