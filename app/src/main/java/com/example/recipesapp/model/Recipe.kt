package com.example.recipesapp.model

data class Recipe(
    val id: String = java.util.UUID.randomUUID().toString(),
    val title: String,
    val subtitle: String,
    val imageUrl: String,
    val difficulty: Int,
    val time: String,
    val category: String,
    val ingredients: List<String>,
    val steps: List<String>,
    val isSaved: Boolean = false
)
