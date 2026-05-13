package com.example.recipeapp.repository

import com.example.recipeapp.api.RetrofitInstance

class MealRepository {

    suspend fun searchMeals(query: String) =
        RetrofitInstance.api.searchMeals(query)
}