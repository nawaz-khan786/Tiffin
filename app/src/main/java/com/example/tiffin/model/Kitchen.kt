package com.example.tiffin.model

data class Kitchen(
    val id: Int,
    val name: String,
    val cuisine: String,
    val price: Int,
    val isVeg: Boolean,
    val rating: Double,
    val area: String,
    val description: String,
    val weeklyMenu: List<WeeklyMenu>
)

data class WeeklyMenu(
    val day: String,
    val meal: String
)