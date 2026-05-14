package com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Weapons(
    @PrimaryKey(autoGenerate = true)
    override val id: Long = 0L,
    override val name: String,
    override val grade : String,
    override val creationDate: String
): Equipment(id, name ,grade,creationDate)
