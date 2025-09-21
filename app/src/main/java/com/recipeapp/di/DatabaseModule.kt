package com.recipeapp.di

import android.content.Context
import androidx.room.Room
import com.recipeapp.data.local.dao.RecipeDao
import com.recipeapp.data.local.Database
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideRecipeDatabase(@ApplicationContext context: Context): Database {
        return Room.databaseBuilder(
            context,
            Database::class.java,
            "recipe_database"
        ).build()
    }

    @Provides
    fun provideRecipeDao(database: Database): RecipeDao {
        return database.recipeDao()
    }
}