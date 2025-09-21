package com.recipeapp.data.repository

import com.recipeapp.data.local.table.RecipeTable
import com.recipeapp.data.local.dao.RecipeDao
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RecipeLocalRepository @Inject constructor(
    private val recipeDao: RecipeDao
) {
    fun getAllRecipes(): Flow<List<RecipeTable>> = recipeDao.getAllRecipes()

    fun searchRecipes(query: String): Flow<List<RecipeTable>> = recipeDao.searchRecipes(query)

    suspend fun getRecipeById(id: Int): RecipeTable? = recipeDao.getRecipeById(id)

    suspend fun insertRecipes(recipeTables: List<RecipeTable>) = recipeDao.insertRecipes(recipeTables)

    suspend fun insertRecipe(recipeTable: RecipeTable) = recipeDao.insertRecipe(recipeTable)

    suspend fun updateFavoriteStatus(id: Int, isFavorite: Boolean) = recipeDao.updateFavoriteStatus(id, isFavorite)

    fun getFavorites(): Flow<List<RecipeTable>> = recipeDao.getFavorites()
}