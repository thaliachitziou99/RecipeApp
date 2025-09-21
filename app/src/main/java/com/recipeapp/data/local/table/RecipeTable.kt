package com.recipeapp.data.local.table

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "recipes")
data class RecipeTable(
    @PrimaryKey val id: Int,
    val title: String,
    val image: String?,
    val readyInMinutes: Int?,
    val servings: Int?,
    val summary: String?,
    val instructions: String?,
    val ingredients: String?,
    val isFavorite: Boolean = false
)