package com.recipeapp.data.remote

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface RecipeApiService {
    @GET(ApiConsts.Endpoints.SEARCH_RECIPES)
    suspend fun searchRecipes(
        @Query("query") query: String,
        @Query("number") number: Int = 20,
        @Query("apiKey") apiKey: String = ApiConsts.API_KEY
    ): RecipeSearchResponse

    @GET("${ApiConsts.Endpoints.RECIPES}{id}/${ApiConsts.Endpoints.RECIPES_INFO}")
    suspend fun getRecipeDetails(
        @Path("id") id: Int,
        @Query("apiKey") apiKey: String = ApiConsts.API_KEY
    ): RecipeDetailResponse
}

data class RecipeSearchResponse(
    val results: List<RecipeSearchResult>
)

data class RecipeSearchResult(
    val id: Int,
    val title: String,
    val image: String?,
    val readyInMinutes: Int?,
    val servings: Int?
)

data class RecipeDetailResponse(
    val id: Int,
    val title: String,
    val image: String?,
    val readyInMinutes: Int?,
    val servings: Int?,
    val summary: String?,
    val instructions: String?,
    val extendedIngredients: List<Ingredient>?
)

data class Ingredient(
    val id: Int,
    val name: String,
    val amount: Double,
    val unit: String
)