package com.example.data

import androidx.compose.runtime.Immutable

enum class DeedType {
    NEUTRAL,
    GOOD,
    BAD
}

@Immutable
data class RewardItem(
    val id: String,
    val name: String,
    val description: String,
    val deedType: DeedType = DeedType.NEUTRAL,
    val iconName: String = "ic_star"
)

@Immutable
data class Choice(
    val text: String,
    val target: String,
    val deedType: DeedType = DeedType.NEUTRAL,
    val reward: RewardItem? = null,
    val vibrateMs: Long = 80L
)

@Immutable
data class DeltaStat(
    val survival: Int? = null,
    val morality: Int? = null,
    val focus: Int? = null,
    val mythicEnergy: Int? = null
)

@Immutable
data class StoryNode(
    val text: String,
    val name: String,
    val bg: String = "apartment",
    val flash: String? = null,
    val vibrate: Long? = null,
    val deltaStat: DeltaStat? = null,
    val choices: List<Choice> = emptyList(),
    val isHighStakes: Boolean = false
) {
    val isCombatHighStakes: Boolean
        get() = isHighStakes ||
                choices.any { it.deedType != DeedType.NEUTRAL } ||
                deltaStat != null ||
                flash != null ||
                name.contains("combat", ignoreCase = true) ||
                name.contains("boss", ignoreCase = true) ||
                name.contains("standoff", ignoreCase = true) ||
                name.contains("clash", ignoreCase = true) ||
                name.contains("siege", ignoreCase = true) ||
                name.contains("core", ignoreCase = true) ||
                name.contains("vault", ignoreCase = true) ||
                text.contains("combat", ignoreCase = true) ||
                text.contains("battle", ignoreCase = true) ||
                text.contains("fight", ignoreCase = true)
}

@Immutable
data class ChapterInfo(
    val number: Int,
    val title: String,
    val description: String,
    val startNodeKey: String = "start"
)

enum class Alignment {
    NEUTRAL,
    HEROIC,
    RUTHLESS
}

enum class GameScreen {
    HOME_MENU,
    STORY,
    CHAPTER_ARCHIVE,
    LORE_CODEX,
    SETTINGS
}

data class SaveState(
    val survival: Int = 100,
    val morality: Int = 0,
    val currentChapter: Int = 1,
    val activeNode: String = "start",
    val timestamp: Long = System.currentTimeMillis()
)

data class CodexEntry(
    val title: String,
    val category: String, // "Character", "Pantheon", "Artifact"
    val description: String,
    val icon: String
)

@Immutable
data class RewardBanner(
    val title: String,
    val itemName: String,
    val description: String,
    val deedType: DeedType
)
