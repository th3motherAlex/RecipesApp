package com.example.recipesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.recipesapp.ui.home.HomeScreen
import com.example.recipesapp.ui.home.HomeViewModel
import com.example.recipesapp.ui.login.LoginScreen
import com.example.recipesapp.ui.login.LoginViewModel
import com.example.recipesapp.ui.theme.RecipesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RecipesTheme {
                Surface {
                    val navController = rememberNavController()
                    val loginVM: LoginViewModel = viewModel()
                    val homeVM: HomeViewModel = viewModel()

                    NavHost(
                        navController = navController,
                        startDestination = "login"
                    ) {
                        composable("login") {
                            LoginScreen(loginVM) {
                                navController.navigate("home") {
                                    popUpTo("login") { inclusive = true }
                                }
                            }
                        }
                        composable("home") {
                            HomeScreen(homeVM)
                        }
                    }
                }
            }
        }
    }
}
