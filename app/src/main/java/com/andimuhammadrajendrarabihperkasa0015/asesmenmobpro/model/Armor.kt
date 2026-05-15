package com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Armor(
    @PrimaryKey(autoGenerate = true)
    override val id: Long = 0L,
    override val name: String,
    override val type: Boolean,
    override val grade :String,
    override val creationDate: String,
    val redRes: Double,
    val whiteRes: Double,
    val blackRes: Double,
    val paleRes: Double
): Equipment(id,type=true,name,grade,creationDate)
