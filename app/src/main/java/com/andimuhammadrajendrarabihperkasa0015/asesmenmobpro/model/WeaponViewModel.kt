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

    fun insert(name: String, grade: String){
        val weapon = Weapons(
            name = name,
            grade = grade,
            creationDate = formatter.format(Date())
        )
        viewModelScope.launch(Dispatchers.IO){
            dao.insert(weapon)
        }
    }

    suspend fun getWeapon(id: Long): Weapons?{
        return dao.getWeaponById(id)
    }

    fun update(id: Long, name: String, grade: String){
        val weapon = Weapons(
            id = id,
            name = name,
            grade = grade,
            creationDate = formatter.format(Date())
        )
        viewModelScope.launch(Dispatchers.IO){
            dao.update(weapon)
        }
    }

    fun delete(weapon: Weapons) {
        viewModelScope.launch(Dispatchers.IO){
            dao.delete(weapon)
        }
    }
}