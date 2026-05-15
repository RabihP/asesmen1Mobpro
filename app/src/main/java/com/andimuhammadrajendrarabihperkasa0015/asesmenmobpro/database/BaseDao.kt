package com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.database

import androidx.room.Insert
import androidx.room.Update

interface BaseDao<T> {
    @Insert
    suspend fun insert(entity: T)

    @Update
    suspend fun update(entity: T)


}