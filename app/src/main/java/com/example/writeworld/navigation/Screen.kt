package com.example.writeworld.navigation

enum class Screen(
    val route: String,
    val title: String,
    val icon: String
) {
    HOME("home", "Главная", "⌂"),
    LIBRARY("library", "Библиотека", "▤"),
    CREATE("create", "Создать", "+"),
    SEARCH("search", "Поиск", "⌕"),
    PROFILE("profile", "Профиль", "◉")
}
