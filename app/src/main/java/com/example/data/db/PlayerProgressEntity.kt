package com.example.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "player_progress")
data class PlayerProgressEntity(
    @PrimaryKey val id: Int = 1,
    val currentChapter: Int = 1,
    val activeNodeKey: String = "start",
    val survival: Int = 100,
    val morality: Int = 0,
    val unlockedMaxChapter: Int = 1,
    val timestamp: Long = System.currentTimeMillis()
)
