package com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.database

import android.content.Context
import androidx.room.AutoMigration
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.model.Armor
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.model.Weapons

@Database(entities = [Weapons::class, Armor::class], version = 1,exportSchema = false)
abstract class EquipmentDb : RoomDatabase(){

    abstract val weaponDao: WeaponDao
    abstract val armorDao : ArmorDao

    companion object {
        @Volatile
        private var INSTANCE: EquipmentDb? = null

        fun getInstance(context: Context): EquipmentDb{
            synchronized(this){
                var instance = INSTANCE

                if (instance == null){
                    instance = Room.databaseBuilder(
                        context.applicationContext,
                        EquipmentDb::class.java,
                        "equipment.db"
                    ).build()
                    INSTANCE = instance
                }
                return instance
            }
        }
    }
}