package com.example.recipeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.recipeapp.screens.DetailScreen
import com.example.recipeapp.screens.HomeScreen
import com.example.recipeapp.viewmodel.MealViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            val navController = rememberNavController()

            val viewModel: MealViewModel = viewModel()

            NavHost(
                navController = navController,
                startDestination = "home"
            ) {

                composable("home") {

                    HomeScreen(
                        viewModel = viewModel,
                        onMealClick = {

                            navController.navigate("detail/$it")
                        }
                    )
                }

                composable("detail/{mealId}") {

                    val mealId =
                        it.arguments?.getString("mealId") ?: ""

                    DetailScreen(
                        mealId = mealId,
                        viewModel = viewModel
                    )
                }
            }
        }
    }
}