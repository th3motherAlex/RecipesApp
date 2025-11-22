package com.example.recipesapp.data

import com.example.recipesapp.model.Recipe

object RecipeRepository {
    fun getRecipes(): List<Recipe> {
        val salad = Recipe(
            title = "Ensalada templada de pollo y quinoa baja en calorías",
            subtitle = "Mediterránea",
            imageUrl = "https://picsum.photos/seed/salad/800/600",
            difficulty = 1,
            time = "25 min",
            category = "Mediterránea",
            ingredients = listOf(
                "Pechuga de pollo (120 g)",
                "Quinoa (40 g, cruda)",
                "Lechuga romana (2 tazas, troceada)",
                "Tomates cherry (8, cortados a la mitad)",
                "Pepino (1/2, en medias lunas)"
            ),
            steps = listOf(
                "Cocinar la quinoa según las instrucciones del paquete.",
                "Dorar el pollo en una sartén con un poco de aceite.",
                "Mezclar la quinoa, el pollo y las verduras en un bol.",
                "Aliñar al gusto y servir templado."
            )
        )

        val eggs = Recipe(
            title = "Huevos revueltos a la mexicana",
            subtitle = "Mexicana",
            imageUrl = "https://picsum.photos/seed/eggs/800/600",
            difficulty = 3,
            time = "15 min",
            category = "Mexicana",
            ingredients = listOf(
                "2 huevos",
                "1/4 cebolla",
                "1 tomate",
                "1 jalapeño",
                "Cilantro",
                "Tortillas o pan",
                "Rodajas de limón (opcional)"
            ),
            steps = listOf(
                "Picar finamente la cebolla, el tomate y el jalapeño.",
                "Calentar el aceite en una sartén a fuego medio y sofreír la cebolla 2 minutos.",
                "Agregar el tomate y el jalapeño y cocinar 2-3 minutos más.",
                "Batir los huevos y verterlos en la sartén.",
                "Remover suavemente hasta obtener huevos cremosos.",
                "Servir sobre tortillas o pan y acompañar con aguacate y limón."
            )
        )

        return listOf(salad, eggs)
    }
}
