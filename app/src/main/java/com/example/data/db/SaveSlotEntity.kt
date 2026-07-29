package com.example.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "save_slots")
data class SaveSlotEntity(
    @PrimaryKey val slotId: Int,
    val slotName: String,
    val currentChapter: Int,
    val activeNodeKey: String,
    val survival: Int = 100,
    val morality: Int = 0,
    val focus: Int = 85,
    val mythicEnergy: Int = 60,
    val unlockedMaxChapter: Int = 1,
    val timestamp: Long = System.currentTimeMillis(),
    val isUsed: Boolean = true
)
