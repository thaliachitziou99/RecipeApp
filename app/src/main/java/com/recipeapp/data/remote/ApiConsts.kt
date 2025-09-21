package com.recipeapp.data.remote

object ApiConsts {
    const val BASE_URL = "https://api.spoonacular.com/"
    const val API_KEY = "c886ef84453c47b8812f5f74d1b21765"

    object Endpoints {
        const val RECIPES = "recipes/"
        const val SEARCH_RECIPES = "${RECIPES}/complexSearch"
        const val RECIPES_INFO = "information"
    }
}