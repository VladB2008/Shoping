package com.example.shoping.Navigation

import kotlinx.serialization.Serializable

sealed interface Route{
    @Serializable data object Home: Route
    @Serializable data object Catalog: Route
    @Serializable data object Project: Route
    @Serializable data object Profile: Route
    @Serializable data object Cart: Route
}