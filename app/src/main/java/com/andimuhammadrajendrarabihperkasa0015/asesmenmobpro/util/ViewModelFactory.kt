package com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.util

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.database.EquipmentDb
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.model.ArmorViewModel
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.model.MainViewModel
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.model.WeaponViewModel

class ViewModelFactory (
    private val context: Context
): ViewModelProvider.Factory{
    @Suppress("unchecked_cast")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val wDao = EquipmentDb.getInstance(context).weaponDao
        val aDao = EquipmentDb.getInstance(context).armorDao
        if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
            return MainViewModel(wDao,aDao) as T
        }else if (modelClass.isAssignableFrom(WeaponViewModel::class.java)){
            return WeaponViewModel(wDao) as T
        }else if (modelClass.isAssignableFrom(ArmorViewModel::class.java)){
            return WeaponViewModel(wDao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}