package com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.navigation

const val KEY_ID_WEAPON = "id_weapon"

const val KEY_ID_ARMOR = "id_armor"
sealed class Screen(val route: String) {
    data object Home: Screen("mainScreen")
    data object Info: Screen("infoScreen")
    data object Weapon: Screen("weaponScreen")

    data object EditWeapon: Screen("weaponScreen/{$KEY_ID_WEAPON}") {
        fun withId(id: Long) = "weaponScreen/$id"
    }

    data object Armor: Screen("armorScreen")

    data object EditArmor: Screen("armorScreen/{$KEY_ID_ARMOR}") {
        fun withId(id: Long) = "armorScreen/$id"
    }
}