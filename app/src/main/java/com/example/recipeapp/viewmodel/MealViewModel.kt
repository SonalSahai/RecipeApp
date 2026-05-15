package com.example.recipeapp.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recipeapp.model.Meal
import com.example.recipeapp.repository.MealRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class MealViewModel : ViewModel() {

    private val repository = MealRepository()

    val meals = mutableStateOf<List<Meal>>(emptyList())


    val searchQuery = MutableStateFlow("")

    val selectedMeal = mutableStateOf<Meal?>(null)

    init {

        observeSearch()
    }

    private fun observeSearch() {

        viewModelScope.launch {

            searchQuery
                .debounce(500)
                .collectLatest {
                    searchMeals(it)
                }
        }
    }

    private fun searchMeals(query: String) {

        viewModelScope.launch {

            try {

                val response = repository.searchMeals(query)

                if(response.isSuccessful) {

                    meals.value =
                        response.body()?.meals ?: emptyList()
                }

            } catch (e: Exception) {

                e.printStackTrace()
            }
        }
    }
    fun fetchMealDetails(id: String) {

        viewModelScope.launch {

            try {

                val response = repository.getMealDetails(id)

                if(response.isSuccessful) {

                    selectedMeal.value =
                        response.body()?.meals?.firstOrNull()
                }

            } catch (e: Exception) {

                e.printStackTrace()
            }
        }
    }

}