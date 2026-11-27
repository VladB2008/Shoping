package com.example.shoping.Screen.data

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

object CatalogDate {
    var search by mutableStateOf("")

    var category by mutableStateOf(categories[0])

    val show get() = CartOll.filter { card ->

        val serchShow = search.trim()

        (category == categories[0] || card.category == category)&&
                (card.text.contains(serchShow, true))
    }
    fun reset(){
        search ="";
        category =categories[0]
    }
}