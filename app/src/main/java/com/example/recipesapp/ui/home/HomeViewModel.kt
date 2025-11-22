package com.example.recipesapp.ui.home

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recipesapp.data.RecipeRepository
import com.example.recipesapp.model.Recipe
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {
    val isLoading = mutableStateOf(false)
    val recentRecipes = mutableStateOf<List<Recipe>>(emptyList())
    val allRecipes = mutableStateOf<List<Recipe>>(emptyList())
    val selectedRecipe = mutableStateOf<Recipe?>(null)
    val showModal = mutableStateOf(false)

    init {
        loadRecipes()
    }

    private fun loadRecipes() {
        isLoading.value = true
        viewModelScope.launch {
            delay(1000)
            val list = RecipeRepository.getRecipes()
            recentRecipes.value = list
            allRecipes.value = list
            isLoading.value = false
        }
    }

    fun openRecipe(recipe: Recipe) {
        selectedRecipe.value = recipe
        showModal.value = true
    }

    fun closeModal() {
        showModal.value = false
    }
}
