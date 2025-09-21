package com.recipeapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.recipeapp.data.local.table.RecipeTable
import com.recipeapp.data.repository.RecipeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RecipeViewModel @Inject constructor(
    private val repository: RecipeRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _selectedRecipe = MutableStateFlow<RecipeTable?>(null)
    val selectedRecipe: StateFlow<RecipeTable?> = _selectedRecipe.asStateFlow()

    @OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
    val recipes: StateFlow<List<RecipeTable>> = searchQuery
        .debounce(300)
        .distinctUntilChanged()
        .flatMapLatest { query ->
            if (query.isBlank()) {
                repository.getAllRecipes()
            } else {
                repository.searchRecipes(query)
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val favorites: StateFlow<List<RecipeTable>> = repository.getFavorites()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    init {
        refreshRecipes()
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
        if (query.isNotBlank()) {
            searchRecipesFromApi(query)
        }
    }

    fun selectRecipe(recipe: RecipeTable) {
        _selectedRecipe.value = recipe
        if (recipe.instructions == null) {
            getRecipeDetails(recipe.id)
        }
    }

    fun toggleFavorite(recipeId: Int) {
        viewModelScope.launch {
            val currentRecipe = repository.getRecipeById(recipeId)
            currentRecipe?.let { recipe ->
                val newFavoriteStatus = !recipe.isFavorite
                repository.updateFavoriteStatus(recipeId, newFavoriteStatus)

                if (_selectedRecipe.value?.id == recipeId) {
                    _selectedRecipe.value = recipe.copy(isFavorite = newFavoriteStatus)
                }
            }
        }
    }

    private fun refreshRecipes() {
        viewModelScope.launch {
            _isLoading.value = true
            repository.refreshRecipes()
            _isLoading.value = false
        }
    }

    private fun searchRecipesFromApi(query: String) {
        viewModelScope.launch {
            _isLoading.value = true
            repository.searchRecipesFromApi(query)
            _isLoading.value = false
        }
    }

    private fun getRecipeDetails(id: Int) {
        viewModelScope.launch {
            repository.getRecipeDetailsFromApi(id)
            _selectedRecipe.value = repository.getRecipeById(id)
        }
    }
}