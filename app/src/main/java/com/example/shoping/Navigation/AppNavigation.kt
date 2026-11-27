package com.example.shoping.Navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val navBack by navController.currentBackStackEntryAsState()
    val current = navBack?.destination

    val showBottomBar = bottomTabs.any{ tab ->
        current?.hasRoute(tab.screen::class) ==true
    }

    fun openTab (screen: Route){
        navController.navigate(screen){
            popUpTo<Route.Home>{saveState=true}
            launchSingleTop = true
            restoreState = true
        }
    }

    Scaffold(
        bottomBar = {
            if (showBottomBar){
                NavigationBar {
                    bottomTabs.forEach { tab ->
                        val isSelected = current?.hasRoute(tab.screen::class)==true

                        NavigationBarItem(
                            selected = isSelected,
                            onClick = {openTab(tab.screen)},
                            icon = { Icon(tab.icon, contentDescription = tab.name)},
                            label ={ Text(tab.name) }
                        )
                    }
                }
            }
        }
    ) { innerPadding->
        NavHost(
            navController = navController,
            startDestination = Route.Catalog,
            modifier = Modifier.padding(innerPadding)
        ){
            composable<Route.Home> {
                HomeScreen(
                    onOpenCard = {navController.navigate(Route.Cart)}
                )
            }

            composable<Route.Catalog>{
                CatatalogScreen(
                    onOpenCart= {navController.navigate(Route.Cart)},
                )
            }

            composable<Route.Project> {
              ProjectScreen()
            }

            composable<Route.Profile>{
                ProfileScreen()
            }

            composable<Route.Cart> {
                CardScreen(
                    onBack ={navController.popBackStack()}
                )

            }
        }

    }
}
