package com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.database

import androidx.room.Dao
import androidx.room.Query
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.model.Armor
import kotlinx.coroutines.flow.Flow

@Dao
abstract class ArmorDao: BaseDao<Armor> {
    @Query("SELECT * FROM Armor ORDER BY creationDate")
    abstract fun getArmors(): Flow<List<Armor>>

    @Query("SELECT * FROM Armor WHERE id = :id")
    abstract suspend fun getArmorById(id: Long): Armor?

    @Query("DELETE FROM Armor WHERE id = :id")
    abstract suspend fun deleteById(id: Long)
}