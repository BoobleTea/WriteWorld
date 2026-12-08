package com.example.writeworld.navigation

import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.navArgument
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.writeworld.data.AppContainer
import com.example.writeworld.ui.components.PlaceholderScreen
import com.example.writeworld.ui.create.CreateStoryScreen
import com.example.writeworld.ui.create.CreateStoryViewModel
import com.example.writeworld.ui.home.HomeScreen
import com.example.writeworld.ui.search.SearchScreen
import com.example.writeworld.ui.details.WorkDetailsScreen
import com.example.writeworld.ui.reader.ReaderScreen
import com.example.writeworld.ui.theme.BackgroundColor
import com.example.writeworld.ui.library.LibraryScreen
import com.example.writeworld.ui.library.LibraryViewModel
import com.example.writeworld.ui.create.CreateFormatScreen
import com.example.writeworld.ui.editor.EditorScreen
import androidx.compose.runtime.saveable.rememberSaveable
import com.example.writeworld.ui.search.SearchViewModel
private const val DETAILS_ROUTE = "details/{workId}"

private const val READER_ROUTE =
    "reader/{workId}/{chapterIndex}"

private const val CREATE_FORM_ROUTE = "create_form"

private const val EDITOR_ROUTE = "editor/{workId}"

@Composable
fun WriteWorldScreen() {

    val navController = rememberNavController()

    val storyViewModel: CreateStoryViewModel = viewModel()

    val libraryViewModel: LibraryViewModel = viewModel()

    val searchViewModel: SearchViewModel = viewModel()

    var lastReadWorkId by rememberSaveable {
        mutableStateOf<String?>(null)
    }

    var lastReadChapter by rememberSaveable {
        mutableIntStateOf(0)
    }

    val libraryStatuses by
    libraryViewModel.library.collectAsState()

    val repository = AppContainer.workRepository

    val works by repository.works.collectAsState()

    val drafts by repository.drafts.collectAsState()

    val navBackStackEntry by
    navController.currentBackStackEntryAsState()

    val currentRoute =
        navBackStackEntry?.destination?.route
            ?: Screen.HOME.route

    val selectedTab = Screen.entries.indexOfFirst {
        it.route == currentRoute
    }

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


            composable(Screen.HOME.route) {

                HomeScreen(
                    works = works,
                    lastReadWorkId = lastReadWorkId,
                    lastReadChapter = lastReadChapter,

                    onSearch = { query ->

                        searchViewModel.clearSearch()
                        searchViewModel.updateQuery(query)

                        navController.navigate(
                            Screen.SEARCH.route
                        ) {
                            popUpTo(
                                navController.graph
                                    .findStartDestination().id
                            ) {
                                saveState = true
                            }

                            launchSingleTop = true
                            restoreState = true
                        }
                    },

                    onWorkClick = { workId ->
                        navController.navigate(
                            "details/${Uri.encode(workId)}"
                        )
                    },

                    onContinueReading = { workId, chapterIndex ->
                        navController.navigate(
                            "reader/${Uri.encode(workId)}/$chapterIndex"
                        )
                    }
                )
            }




            composable(Screen.LIBRARY.route) {

                LibraryScreen(
                    libraryViewModel = libraryViewModel,

                    onWorkClick = { workId ->
                        navController.navigate(
                            "details/${Uri.encode(workId)}"
                        )
                    },

                    onEditDraft = { workId ->
                        navController.navigate(
                            "editor/${Uri.encode(workId)}"
                        )
                    }
                )
            }




            composable(Screen.CREATE.route) {

                CreateFormatScreen(
                    onSelectFormat = { format ->

                        storyViewModel.startNewWork(format)

                        navController.navigate(
                            CREATE_FORM_ROUTE
                        )
                    }
                )
            }


            composable(CREATE_FORM_ROUTE) {

                CreateStoryScreen(
                    storyViewModel = storyViewModel,

                    onBack = {
                        navController.popBackStack()
                    },

                    onNext = { workId ->
                        navController.navigate(
                            "editor/${Uri.encode(workId)}"
                        )
                    }
                )
            }

            composable(
                route = EDITOR_ROUTE,
                arguments = listOf(
                    navArgument("workId") {
                        type = NavType.StringType
                    }
                )
            ) { entry ->

                val workId = entry.arguments
                    ?.getString("workId") ?: ""

                val work = storyViewModel.pendingWork
                    ?.takeIf { it.id == workId }
                    ?: drafts.firstOrNull {
                        it.id == workId
                    }

                EditorScreen(
                    work = work,

                    onBack = {
                        navController.popBackStack()
                    },

                    onSave = { updatedWork ->

                        storyViewModel.saveDraft(updatedWork)

                        libraryViewModel.selectDrafts(true)

                        if (!navController.popBackStack(
                                Screen.LIBRARY.route,
                                false
                            )
                        ) {
                            navController.navigate(
                                Screen.LIBRARY.route
                            ) {

                                popUpTo(
                                    navController.graph
                                        .findStartDestination().id
                                ) {
                                    saveState = false
                                }

                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    }
                )
            }



            composable(Screen.SEARCH.route) {

                SearchScreen(
                    searchViewModel = searchViewModel,

                    onWorkClick = { workId ->
                        navController.navigate(
                            "details/${Uri.encode(workId)}"
                        )
                    }
                )
            }


            composable(Screen.PROFILE.route) {
                PlaceholderScreen(
                    title = Screen.PROFILE.title
                )
            }

            // Страница произведения
            composable(
                route = DETAILS_ROUTE,
                arguments = listOf(
                    navArgument("workId") {
                        type = NavType.StringType
                    }
                )
            ) { entry ->

                val workId = entry.arguments
                    ?.getString("workId") ?: ""

                val work = works.firstOrNull {
                    it.id == workId
                }


                WorkDetailsScreen(
                    work = work,

                    isInLibrary = workId in libraryStatuses,

                    onToggleLibrary = {
                        libraryViewModel.toggleLibrary(workId)
                    },

                    onBack = {
                        navController.popBackStack()
                    },

                    onRead = { chapterIndex ->
                        navController.navigate(
                            "reader/${Uri.encode(workId)}/$chapterIndex"
                        )
                    }
                )
            }

            // Экран чтения
            composable(
                route = READER_ROUTE,
                arguments = listOf(
                    navArgument("workId") {
                        type = NavType.StringType
                    },
                    navArgument("chapterIndex") {
                        type = NavType.IntType
                    }
                )
            ) { entry ->

                val workId = entry.arguments
                    ?.getString("workId") ?: ""

                val chapterIndex = entry.arguments
                    ?.getInt("chapterIndex") ?: 0

                val work = works.firstOrNull {
                    it.id == workId
                }
                ReaderScreen(
                    work = work,
                    initialChapter = chapterIndex,

                    onBack = {
                        navController.popBackStack()
                    },

                    onChapterChanged = { index ->
                        lastReadWorkId = workId
                        lastReadChapter = index
                    }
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
            // Нижнее меню только на основных экранах
            if (selectedTab >= 0) {
                WriteWorldBottomBar(
                    selectedTab = selectedTab,
                    onTabSelected = onTabSelected
                )
            }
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
