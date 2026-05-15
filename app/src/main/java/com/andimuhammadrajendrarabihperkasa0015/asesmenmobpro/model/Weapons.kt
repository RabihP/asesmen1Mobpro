package com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Weapons(
    @PrimaryKey(autoGenerate = true)
    override val id: Long = 0L,
    override val name: String,
    override val type: Boolean,
    override val grade : String,
    override val creationDate: String,
    val damageType: String,
    val damage: Double,
    val attackSpeed: Double,
    val attackRange: Double
): Equipment(id, type = false,name ,grade,creationDate)
