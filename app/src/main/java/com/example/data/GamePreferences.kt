package com.example.data

import android.content.Context
import android.content.SharedPreferences

class GamePreferences(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("musa_chronicles_prefs", Context.MODE_PRIVATE)

    fun saveGame(state: SaveState) {
        prefs.edit()
            .putInt("survival", state.survival)
            .putInt("morality", state.morality)
            .putInt("currentChapter", state.currentChapter)
            .putString("activeNode", state.activeNode)
            .putLong("timestamp", state.timestamp)
            .apply()
    }

    fun loadGame(): SaveState? {
        if (!prefs.contains("survival")) return null
        return SaveState(
            survival = prefs.getInt("survival", 100),
            morality = prefs.getInt("morality", 0),
            currentChapter = prefs.getInt("currentChapter", 1),
            activeNode = prefs.getString("activeNode", "start") ?: "start",
            timestamp = prefs.getLong("timestamp", System.currentTimeMillis())
        )
    }

    fun clearSave() {
        prefs.edit().remove("survival").remove("morality").remove("currentChapter").remove("activeNode").remove("timestamp").apply()
    }

    var soundEnabled: Boolean
        get() = prefs.getBoolean("soundEnabled", true)
        set(value) = prefs.edit().putBoolean("soundEnabled", value).apply()

    var hapticsEnabled: Boolean
        get() = prefs.getBoolean("hapticsEnabled", true)
        set(value) = prefs.edit().putBoolean("hapticsEnabled", value).apply()

    var textSpeedMs: Long
        get() = prefs.getLong("textSpeedMs", 20L)
        set(value) = prefs.edit().putLong("textSpeedMs", value).apply()

    var unlockedMaxChapter: Int
        get() = prefs.getInt("unlockedMaxChapter", 19)
        set(value) {
            prefs.edit().putInt("unlockedMaxChapter", value).apply()
        }
}
