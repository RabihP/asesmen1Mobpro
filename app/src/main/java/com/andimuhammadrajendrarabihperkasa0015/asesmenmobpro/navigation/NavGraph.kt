package com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.ui.screen.ArmorScreen
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.ui.screen.InfoScreen
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.ui.screen.MainScreen
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.ui.screen.WeaponScreen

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
        composable(route = Screen.Weapon.route){
            WeaponScreen(navController)
        }
        composable(route = Screen.EditWeapon.route,
            arguments = listOf(
                navArgument(KEY_ID_WEAPON) {type = NavType.LongType}
            )
        ){ navBackStack ->
            val id =navBackStack.arguments?.getLong(KEY_ID_WEAPON)
            WeaponScreen(navController, id)
        }
        composable(route = Screen.Armor.route){
            ArmorScreen(navController)
        }

        composable(route = Screen.EditArmor.route,
            arguments = listOf(
                navArgument(KEY_ID_ARMOR) {type = NavType.LongType}
            )
        ){ navBackStack ->
            val id =navBackStack.arguments?.getLong(KEY_ID_ARMOR)
            ArmorScreen(navController, id)
        }
    }
}