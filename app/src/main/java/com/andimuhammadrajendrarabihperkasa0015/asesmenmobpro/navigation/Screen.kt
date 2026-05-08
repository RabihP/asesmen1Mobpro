package com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.navigation

sealed class Screen(val route: String) {
    data object Home: Screen("mainScreen")

    data object Info: Screen("infoScreen")
}