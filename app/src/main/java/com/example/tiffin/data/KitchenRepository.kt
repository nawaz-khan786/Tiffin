
package com.example.tiffin.data

import android.content.Context
import com.example.tiffin.model.Kitchen
import com.example.tiffin.model.WeeklyMenu
import org.json.JSONArray

class KitchenRepository(
    private val context: Context
) {

    fun getKitchens(): List<Kitchen> {

        // Read JSON file from assets
        val jsonString = context.assets
            .open("kitchens.json")
            .bufferedReader()
            .use { it.readText() }

        // Your JSON root is a direct array, so use JSONArray
        val jsonArray = JSONArray(jsonString)

        val kitchens = mutableListOf<Kitchen>()

        for (i in 0 until jsonArray.length()) {

            val item = jsonArray.getJSONObject(i)
            val menuArray = item.getJSONArray("weeklyMenu")

            val weeklyMenu = mutableListOf<WeeklyMenu>()

            for (j in 0 until menuArray.length()) {

                val menuItem = menuArray.getJSONObject(j)

                weeklyMenu.add(
                    WeeklyMenu(
                        day = menuItem.getString("day"),
                        meal = menuItem.getString("meal")
                    )
                )
            }

            kitchens.add(
                Kitchen(
                    id = item.getInt("id"),
                    name = item.getString("name"),
                    cuisine = item.getString("cuisine"),
                    price = item.getInt("price"),
                    isVeg = item.getBoolean("isVeg"),
                    rating = item.getDouble("rating"),
                    area = item.getString("area"),
                    description = item.getString("description"),
                    weeklyMenu = weeklyMenu
                )
            )
        }

        return kitchens
    }
}
