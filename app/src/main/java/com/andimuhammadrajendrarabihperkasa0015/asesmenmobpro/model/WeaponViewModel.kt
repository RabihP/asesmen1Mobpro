package com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.database.WeaponDao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class WeaponViewModel(private  val dao: WeaponDao): ViewModel(){
    private val formatter = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US)

    fun insert(
        name: String,
        grade: String,
        damageType: String,
        damage: Double,
        attackSpeed: Double,
        attackRange: Double
    ){
        val weapon = Weapons(
            name = name,
            type = false,
            grade = grade,
            damageType = damageType,
            damage = damage,
            attackSpeed = attackSpeed,
            attackRange = attackRange,
            creationDate = formatter.format(Date())
        )
        viewModelScope.launch(Dispatchers.IO){
            dao.insert(weapon)
        }
    }

    suspend fun getWeapon(id: Long): Weapons?{
        return dao.getWeaponById(id)
    }

    fun update(
        id: Long,
        name: String,
        grade: String,
        damageType: String,
        damage: Double,
        attackSpeed: Double,
        attackRange: Double
    ){
        val weapon = Weapons(
            id = id,
            name = name,
            type = false,
            grade = grade,
            damageType = damageType,
            damage = damage,
            attackSpeed = attackSpeed,
            attackRange = attackRange,
            creationDate = formatter.format(Date())
        )
        viewModelScope.launch(Dispatchers.IO){
            dao.update(weapon)
        }
    }

    fun delete(id: Long) {
        viewModelScope.launch(Dispatchers.IO){
            dao.deleteById(id)
        }
    }
}