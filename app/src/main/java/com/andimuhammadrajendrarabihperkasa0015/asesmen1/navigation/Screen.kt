package com.andimuhammadrajendrarabihperkasa0015.asesmen1.navigation

sealed class Screen(val route: String) {
    data object Home: Screen("mainScreen")

    data object Info: Screen("infoScreen")
}