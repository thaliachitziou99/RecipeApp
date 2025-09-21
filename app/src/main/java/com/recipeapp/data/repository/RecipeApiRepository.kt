package com.recipeapp.data.repository

import com.recipeapp.data.local.table.RecipeTable
import com.recipeapp.data.local.dao.RecipeDao
import com.recipeapp.data.remote.RecipeApiService
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RecipeApiRepository @Inject constructor(
    private val apiService: RecipeApiService,
    private val recipeDao: RecipeDao
) {
    suspend fun searchRecipesFromApi(query: String) : Result<List<RecipeTable>>{
        try {
            val response = apiService.searchRecipes(query)
            val recipeTables = response.results.map { result ->
                RecipeTable(
                    id = result.id,
                    title = result.title,
                    image = result.image,
                    readyInMinutes = result.readyInMinutes,
                    servings = result.servings,
                    summary = null,
                    instructions = null,
                    ingredients = null
                )
            }
            recipeDao.insertRecipes(recipeTables)
            return Result.success(recipeTables)
        } catch (e: Exception) {
            e.printStackTrace()
            return Result.failure(e)
        }
    }

    suspend fun getRecipeDetailsFromApi(id: Int) : Result<RecipeTable> {
        try {
            val response = apiService.getRecipeDetails(id)
            val ingredients = response.extendedIngredients?.joinToString("\n") {
                "${it.amount} ${it.unit} ${it.name}"
            }

            val recipeTable = RecipeTable(
                id = response.id,
                title = response.title,
                image = response.image,
                readyInMinutes = response.readyInMinutes,
                servings = response.servings,
                summary = response.summary,
                instructions = response.instructions,
                ingredients = ingredients
            )
            recipeDao.insertRecipe(recipeTable)
            return Result.success(recipeTable)
        } catch (e: Exception) {
            e.printStackTrace()
            return Result.failure(e)
        }
    }
}