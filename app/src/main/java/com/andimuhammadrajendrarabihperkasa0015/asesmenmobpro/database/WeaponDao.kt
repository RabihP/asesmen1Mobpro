package com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.database

import androidx.room.Dao
import androidx.room.Query
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.model.Weapons
import kotlinx.coroutines.flow.Flow

@Dao
abstract class WeaponDao: BaseDao<Weapons> {

    @Query("SELECT * FROM Weapons ORDER BY creationDate")
    abstract fun getWeapons(): Flow<List<Weapons>>

    @Query("SELECT * FROM Weapons WHERE id = :id")
    abstract suspend fun getWeaponById(id: Long): Weapons?

    @Query("DELETE FROM Weapons WHERE id = :id")
    abstract suspend fun deleteById(id: Long)
}