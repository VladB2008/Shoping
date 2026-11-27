package com.example.shoping.Navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector

data class BottomTab(
    val name:String,
    val icon: ImageVector,
    val screen: Route,
)

val bottomTabs = listOf(
    BottomTab("Главная", Icons.Filled.Home, Route.Home),
    BottomTab("Каталог", Icons.Filled.Menu, Route.Catalog),
    BottomTab("Проекты", Icons.Filled.DateRange, Route.Profile),
    BottomTab("Профиль", Icons.Filled.Person, Route.Profile),
)