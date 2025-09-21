package com.recipeapp.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.recipeapp.data.local.dao.RecipeDao
import com.recipeapp.data.local.table.RecipeTable

@Database(
    entities = [RecipeTable::class],
    version = 1,
    exportSchema = false
)
abstract class Database : RoomDatabase() {
    abstract fun recipeDao(): RecipeDao
}