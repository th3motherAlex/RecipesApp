# RecipesApp

App de recetas hecha con **Kotlin + Jetpack Compose** para Android Studio.

Funcionalidades:
- Login fake con loading.
- Pantalla Home con:
  - Header tipo "Crea, cocina, comparte y disfruta".
  - Buscador (dummy) de ingredientes.
  - Sección "Tus recetas recientes".
  - Sección "Ideas rápidas" con chips.
  - Sección "Todas tus recetas".
- Modal de detalle de receta con:
  - Imagen remota (Coil AsyncImage).
  - Ingredientes.
  - Pasos de preparación.
  - Botón de cerrar.
- Loading overlay en Login y Home.
- Arquitectura simple con ViewModel y repositorio fake.

## Cómo abrir el proyecto

1. Abre Android Studio.
2. `File > Open...` y selecciona la carpeta `RecipesApp`.
3. Espera a que Gradle sincronice.
4. Ejecuta la app en un emulador o dispositivo físico.

## Custom font

En este proyecto la tipografía está centralizada en `ui/theme/Type.kt`.
Si quieres usar una fuente personalizada para la entrega:

1. Crea la carpeta `app/src/main/res/font/`.
2. Copia tu archivo `.ttf` o `.otf` (por ejemplo `poppins_regular.ttf`).
3. Declara el `FontFamily` en `Type.kt` y úsalo en `AppTypography`.
