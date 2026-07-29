package com.example.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ChoiceHistoryDao {
    @Query("SELECT * FROM story_choice_history ORDER BY timestamp DESC")
    fun getAllHistory(): Flow<List<StoryChoiceHistoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHistory(history: StoryChoiceHistoryEntity)

    @Query("DELETE FROM story_choice_history")
    suspend fun clearHistory()
}
