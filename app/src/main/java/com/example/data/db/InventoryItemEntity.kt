package com.example.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "inventory_items")
data class InventoryItemEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val itemId: String,
    val name: String,
    val description: String,
    val deedType: String, // "GOOD", "BAD", "NEUTRAL"
    val chapterAcquired: Int,
    val acquiredAtNodeKey: String,
    val timestamp: Long = System.currentTimeMillis()
)
