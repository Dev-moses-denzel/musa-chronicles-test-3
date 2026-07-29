package com.example.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "story_choice_history")
data class StoryChoiceHistoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val chapter: Int,
    val nodeKey: String,
    val choiceText: String,
    val targetNodeKey: String,
    val deedType: String, // "GOOD", "BAD", "NEUTRAL"
    val rewardName: String? = null,
    val timestamp: Long = System.currentTimeMillis()
)
