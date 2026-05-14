package com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.database.ArmorDao
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.database.WeaponDao
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class MainViewModel(wDao: WeaponDao,aDao: ArmorDao): ViewModel() {

    var weaponData: StateFlow<List<Equipment>> = wDao.getWeapons().stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(),
        emptyList())

    var armorData: StateFlow<List<Equipment>> = aDao.getArmors().stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(),
        emptyList())
}