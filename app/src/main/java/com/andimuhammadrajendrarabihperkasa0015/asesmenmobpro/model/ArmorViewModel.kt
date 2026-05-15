package com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.database.ArmorDao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

//IDE Error failed to read the body
class ArmorViewModel(private val dao: ArmorDao): ViewModel(){
    private val formatter = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US)

    fun insert(name: String,
               grade: String,
               redRes: Double,
               whiteRes: Double,
               blackRes: Double,
               paleRes: Double,) {
        val armor = Armor(
            name = name,
            type = true,
            grade = grade,
            redRes = redRes,
            whiteRes = whiteRes,
            blackRes = blackRes,
            paleRes = paleRes,
            creationDate = formatter.format(Date())
        )
        viewModelScope.launch(Dispatchers.IO) {
            dao.insert(armor)
        }
    }

    suspend fun getArmor(id: Long): Armor? {
        return dao.getArmorById(id)
    }

    fun update(id: Long,
               name: String,
               grade: String,
               redRes: Double,
               whiteRes: Double,
               blackRes: Double,
               paleRes: Double) {
        val armor = Armor(
            id = id,
            name = name,
            type = true,
            grade = grade,
            redRes = redRes,
            whiteRes = whiteRes,
            blackRes = blackRes,
            paleRes = paleRes,
            creationDate = formatter.format(Date())
        )
        viewModelScope.launch(Dispatchers.IO) {
            dao.update(armor)
        }
    }

    fun delete(id: Long) {
        viewModelScope.launch(Dispatchers.IO) {
            dao.deleteById(id)
        }
    }
}