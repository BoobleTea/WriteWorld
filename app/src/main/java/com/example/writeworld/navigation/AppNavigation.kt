package com.example.writeworld.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.writeworld.ui.components.PlaceholderScreen
import com.example.writeworld.ui.create.CreateStoryScreen
import com.example.writeworld.ui.create.CreateStoryViewModel
import com.example.writeworld.ui.home.HomeScreen
import com.example.writeworld.ui.theme.BackgroundColor

@Composable
fun WriteWorldScreen() {

    // Контроллер навигации
    val navController = rememberNavController()

    // Общая ViewModel для создания произведений
    val storyViewModel: CreateStoryViewModel = viewModel()

    // Текущий экран
    val navBackStackEntry by
    navController.currentBackStackEntryAsState()

    val currentRoute =
        navBackStackEntry?.destination?.route

    // Определяем активную кнопку нижнего меню
    val selectedTab = Screen.entries.indexOfFirst {
        it.route == currentRoute
    }.coerceAtLeast(0)

    WriteWorldScaffold(
        selectedTab = selectedTab,
        onTabSelected = { index ->

            val screen = Screen.entries[index]

            navController.navigate(screen.route) {

                popUpTo(
                    navController.graph.findStartDestination().id
                ) {
                    saveState = true
                }

                launchSingleTop = true
                restoreState = true
            }
        }
    ) {

        NavHost(
            navController = navController,
            startDestination = Screen.HOME.route,
            modifier = Modifier.fillMaxSize()
        ) {

            // Главная
            composable(Screen.HOME.route) {
                HomeScreen()
            }

            // Библиотека
            composable(Screen.LIBRARY.route) {
                PlaceholderScreen(
                    title = Screen.LIBRARY.title
                )
            }

            // Создание произведения
            composable(Screen.CREATE.route) {
                CreateStoryScreen(
                    storyViewModel = storyViewModel
                )
            }

            // Поиск
            composable(Screen.SEARCH.route) {
                PlaceholderScreen(
                    title = Screen.SEARCH.title
                )
            }

            // Профиль
            composable(Screen.PROFILE.route) {
                PlaceholderScreen(
                    title = Screen.PROFILE.title
                )
            }
        }
    }
}

@Composable
fun WriteWorldScaffold(
    selectedTab: Int,
    onTabSelected: (Int) -> Unit,
    content: @Composable () -> Unit
) {
    Scaffold(
        containerColor = BackgroundColor,

        bottomBar = {
            WriteWorldBottomBar(
                selectedTab = selectedTab,
                onTabSelected = onTabSelected
            )
        }

    ) { innerPadding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            content()
        }
    }
}
