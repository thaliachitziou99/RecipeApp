package com.recipeapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.recipeapp.ui.screen.FavoritesScreen
import com.recipeapp.ui.screen.RecipeDetailScreen
import com.recipeapp.ui.screen.RecipeListScreen
import com.recipeapp.ui.viewmodel.RecipeViewModel

@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController(),
    viewModel: RecipeViewModel
) {
    NavHost(
        navController = navController,
        startDestination = "recipe_list"
    ) {
        composable("recipe_list") {
            RecipeListScreen(
                viewModel = viewModel,
                onRecipeClick = { recipe ->
                    viewModel.selectRecipe(recipe)
                    navController.navigate("recipe_detail")
                },
                onFavoritesClick = {
                    navController.navigate("favorites")
                }
            )
        }
        composable("recipe_detail") {
            RecipeDetailScreen(
                viewModel = viewModel,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
        composable("favorites") {
            FavoritesScreen(
                viewModel = viewModel,
                onRecipeClick = { recipe ->
                    viewModel.selectRecipe(recipe)
                    navController.navigate("recipe_detail")
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
