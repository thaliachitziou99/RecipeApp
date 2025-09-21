package com.recipeapp.data.repository

import com.recipeapp.data.local.table.RecipeTable
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RecipeRepository @Inject constructor(
    private val localRepository: RecipeLocalRepository,
    private val apiRepository: RecipeApiRepository
) {
    fun getAllRecipes(): Flow<List<RecipeTable>> = localRepository.getAllRecipes()

    fun searchRecipes(query: String): Flow<List<RecipeTable>> = localRepository.searchRecipes(query)

    suspend fun getRecipeById(id: Int): RecipeTable? = localRepository.getRecipeById(id)

    suspend fun searchRecipesFromApi(query: String): Result<Unit> {
        return apiRepository.searchRecipesFromApi(query)
            .onSuccess { recipes ->
                localRepository.insertRecipes(recipes)
            }
            .map { }
    }

    suspend fun updateFavoriteStatus(id: Int, isFavorite: Boolean) = localRepository.updateFavoriteStatus(id, isFavorite)

    fun getFavorites(): Flow<List<RecipeTable>> = localRepository.getFavorites()


    suspend fun getRecipeDetailsFromApi(id: Int): Result<RecipeTable> {
        return apiRepository.getRecipeDetailsFromApi(id)
            .onSuccess { recipe ->
                localRepository.insertRecipe(recipe)
            }
    }

    suspend fun refreshRecipes() {
        searchRecipesFromApi("popular")
    }
}