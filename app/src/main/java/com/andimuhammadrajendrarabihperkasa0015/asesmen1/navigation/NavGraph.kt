package com.andimuhammadrajendrarabihperkasa0015.asesmen1.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.andimuhammadrajendrarabihperkasa0015.asesmen1.ui.screen.InfoScreen
import com.andimuhammadrajendrarabihperkasa0015.asesmen1.ui.screen.MainScreen

@Composable
fun SetupNavGraph(navController: NavHostController = rememberNavController()){
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ){
        composable(route = Screen.Home.route){
            MainScreen(navController)
        }
        composable(route = Screen.Info.route){
            InfoScreen(navController)
        }
    }
}