package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.AmbientMood
import com.example.audio.SoundManager
import com.example.data.Alignment
import com.example.data.Choice
import com.example.data.DeedType
import com.example.data.GamePreferences
import com.example.data.GameScreen
import com.example.data.RewardBanner
import com.example.data.SaveState
import com.example.data.StoryDataRegistry
import com.example.data.StoryNode
import com.example.data.db.AppDatabase
import com.example.data.db.GameRepository
import com.example.data.db.InventoryItemEntity
import com.example.data.db.SaveSlotEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class GameUiState(
    val currentScreen: GameScreen = GameScreen.HOME_MENU,
    val currentChapter: Int = 1,
    val activeNodeKey: String = "start",
    val currentNode: StoryNode = StoryDataRegistry.getChapterNodes(1)["start"]!!,
    val survival: Int = 100,
    val morality: Int = 0,
    val focus: Int = 85,
    val mythicEnergy: Int = 60,
    val alignment: Alignment = Alignment.NEUTRAL,
    val flashHex: String? = null,
    val isMenuOverlayVisible: Boolean = false,
    val hasSavedFile: Boolean = false,
    val unlockedMaxChapter: Int = 19,
    val soundEnabled: Boolean = true,
    val hapticsEnabled: Boolean = true,
    val textSpeedMs: Long = 20L,
    val inventory: List<InventoryItemEntity> = emptyList(),
    val saveSlots: List<SaveSlotEntity> = emptyList(),
    val rewardBanner: RewardBanner? = null,
    val isInventoryOpen: Boolean = false
)

class GameViewModel(application: Application) : AndroidViewModel(application) {

    private val prefs = GamePreferences(application)
    private val soundManager = SoundManager(application)
    private val db = AppDatabase.getDatabase(application)
    private val repository = GameRepository(db.playerProgressDao(), db.inventoryDao(), db.choiceHistoryDao(), db.saveSlotDao())

    private val _uiState = MutableStateFlow(GameUiState())
    val uiState: StateFlow<GameUiState> = _uiState.asStateFlow()

    init {
        val saved = prefs.loadGame()
        val unlocked = prefs.unlockedMaxChapter
        _uiState.update {
            it.copy(
                hasSavedFile = saved != null,
                unlockedMaxChapter = unlocked,
                soundEnabled = prefs.soundEnabled,
                hapticsEnabled = prefs.hapticsEnabled,
                textSpeedMs = prefs.textSpeedMs
            )
        }

        if (prefs.soundEnabled) {
            soundManager.startAmbientMusic(AmbientMood.MYSTICAL)
        }

        // Observe Room inventory reactive stream
        viewModelScope.launch {
            repository.inventoryItemsFlow.collectLatest { items ->
                _uiState.update { it.copy(inventory = items) }
            }
        }

        // Observe Room player progress stream
        viewModelScope.launch {
            repository.playerProgressFlow.collectLatest { progress ->
                if (progress != null) {
                    _uiState.update { currentState ->
                        currentState.copy(
                            hasSavedFile = true,
                            unlockedMaxChapter = maxOf(currentState.unlockedMaxChapter, progress.unlockedMaxChapter)
                        )
                    }
                } else {
                    _uiState.update { currentState ->
                        currentState.copy(hasSavedFile = false)
                    }
                }
            }
        }

        // Observe Room save slots
        viewModelScope.launch {
            repository.saveSlotsFlow.collectLatest { slots ->
                _uiState.update { it.copy(saveSlots = slots) }
            }
        }
    }

    fun onPause() {
        soundManager.stopAmbientMusic()
    }

    fun onResume() {
        if (_uiState.value.soundEnabled) {
            val mood = when (_uiState.value.alignment) {
                Alignment.HEROIC -> AmbientMood.HEROIC
                Alignment.RUTHLESS -> AmbientMood.BRUTAL
                Alignment.NEUTRAL -> AmbientMood.MYSTICAL
            }
            soundManager.startAmbientMusic(mood)
        }
    }

    fun navigateTo(screen: GameScreen) {
        if (_uiState.value.soundEnabled) soundManager.playClickSound()
        _uiState.update { it.copy(currentScreen = screen, isMenuOverlayVisible = false, isInventoryOpen = false) }
    }

    fun toggleInventory() {
        if (_uiState.value.soundEnabled) soundManager.playClickSound()
        _uiState.update { it.copy(isInventoryOpen = !it.isInventoryOpen) }
    }

    fun startNewGame() {
        if (_uiState.value.soundEnabled) soundManager.playClickSound()
        viewModelScope.launch {
            repository.clearAllGameData()
        }
        loadChapterAndNode(chapterNum = 1, nodeKey = "start", resetStats = true)
        _uiState.update { it.copy(currentScreen = GameScreen.STORY, isMenuOverlayVisible = false, rewardBanner = null) }
    }

    fun loadSavedGame() {
        val saved = prefs.loadGame()
        if (saved != null) {
            if (_uiState.value.soundEnabled) soundManager.playClickSound()
            loadChapterAndNode(
                chapterNum = saved.currentChapter,
                nodeKey = saved.activeNode,
                resetStats = false,
                initialSurvival = saved.survival,
                initialMorality = saved.morality
            )
            _uiState.update { it.copy(currentScreen = GameScreen.STORY, isMenuOverlayVisible = false) }
        }
    }

    fun quickSave() {
        val s = _uiState.value
        val save = SaveState(
            survival = s.survival,
            morality = s.morality,
            currentChapter = s.currentChapter,
            activeNode = s.activeNodeKey
        )
        prefs.saveGame(save)
        viewModelScope.launch {
            repository.savePlayerProgress(
                chapter = s.currentChapter,
                nodeKey = s.activeNodeKey,
                survival = s.survival,
                morality = s.morality,
                unlockedMaxChapter = s.unlockedMaxChapter
            )
        }
        if (s.soundEnabled) soundManager.playClickSound()
        _uiState.update { it.copy(hasSavedFile = true, isMenuOverlayVisible = false) }
    }

    fun saveToSlot(slotId: Int) {
        val s = _uiState.value
        val slotTitle = "Ch. ${s.currentChapter}: ${s.currentNode.name.take(24)}"
        viewModelScope.launch {
            repository.saveToSlot(
                slotId = slotId,
                slotName = slotTitle,
                chapter = s.currentChapter,
                nodeKey = s.activeNodeKey,
                survival = s.survival,
                morality = s.morality,
                focus = s.focus,
                mythicEnergy = s.mythicEnergy,
                unlockedMaxChapter = s.unlockedMaxChapter
            )
        }
        if (s.soundEnabled) soundManager.playClickSound()
        if (s.hapticsEnabled) soundManager.triggerVibration(100L)
    }

    fun loadFromSlot(slotId: Int) {
        viewModelScope.launch {
            val slot = repository.loadSlotDirect(slotId)
            if (slot != null && slot.isUsed) {
                if (_uiState.value.soundEnabled) soundManager.playClickSound()
                loadChapterAndNode(
                    chapterNum = slot.currentChapter,
                    nodeKey = slot.activeNodeKey,
                    resetStats = false,
                    initialSurvival = slot.survival,
                    initialMorality = slot.morality
                )
                _uiState.update {
                    it.copy(
                        currentScreen = GameScreen.STORY,
                        focus = slot.focus,
                        mythicEnergy = slot.mythicEnergy,
                        unlockedMaxChapter = maxOf(it.unlockedMaxChapter, slot.unlockedMaxChapter),
                        isMenuOverlayVisible = false
                    )
                }
            }
        }
    }

    fun deleteSaveSlot(slotId: Int) {
        viewModelScope.launch {
            repository.deleteSlot(slotId)
        }
        if (_uiState.value.soundEnabled) soundManager.playClickSound()
    }

    fun toggleMenuOverlay() {
        if (_uiState.value.soundEnabled) soundManager.playClickSound()
        _uiState.update { it.copy(isMenuOverlayVisible = !it.isMenuOverlayVisible) }
    }

    fun jumpToChapter(chapterNum: Int) {
        if (_uiState.value.soundEnabled) soundManager.playClickSound()
        prefs.unlockedMaxChapter = maxOf(prefs.unlockedMaxChapter, chapterNum)
        loadChapterAndNode(
            chapterNum = chapterNum,
            nodeKey = "start",
            resetStats = false,
            initialSurvival = _uiState.value.survival,
            initialMorality = _uiState.value.morality
        )
        _uiState.update {
            it.copy(
                currentScreen = GameScreen.STORY,
                unlockedMaxChapter = prefs.unlockedMaxChapter,
                isMenuOverlayVisible = false
            )
        }
    }

    fun restartCurrentChapter() {
        if (_uiState.value.soundEnabled) soundManager.playClickSound()
        val currentCh = _uiState.value.currentChapter
        loadChapterAndNode(chapterNum = currentCh, nodeKey = "start", resetStats = true)
        _uiState.update { it.copy(isMenuOverlayVisible = false) }
    }

    fun selectChoice(choice: Choice) {
        selectChoice(choice.target, choice)
    }

    fun selectChoice(targetKey: String, choiceObj: Choice? = null) {
        if (targetKey == "restart_chapter") {
            restartCurrentChapter()
            return
        }

        val activeChoice = choiceObj ?: _uiState.value.currentNode.choices.find { it.target == targetKey }

        // Sound effects based on deed type and rewards
        if (_uiState.value.soundEnabled) {
            when (activeChoice?.deedType) {
                DeedType.GOOD -> soundManager.playHeroicAscensionSound()
                DeedType.BAD -> soundManager.playBrutalExecutionSound()
                else -> soundManager.playClickSound()
            }
            if (activeChoice?.reward != null) {
                soundManager.playRewardAcquiredSound()
            }
        }

        // Trigger vibration pattern for choice click
        if (_uiState.value.hapticsEnabled) {
            val vibDuration = activeChoice?.vibrateMs ?: _uiState.value.currentNode.vibrate ?: 80L
            soundManager.triggerVibration(vibDuration)
        }

        // Process reward if choice awards a deed item
        activeChoice?.reward?.let { reward ->
            viewModelScope.launch {
                repository.addInventoryItem(
                    itemId = reward.id,
                    name = reward.name,
                    description = reward.description,
                    deedType = reward.deedType.name,
                    chapter = _uiState.value.currentChapter,
                    nodeKey = _uiState.value.activeNodeKey
                )
                repository.recordChoiceHistory(
                    chapter = _uiState.value.currentChapter,
                    nodeKey = _uiState.value.activeNodeKey,
                    choiceText = activeChoice.text,
                    targetNodeKey = targetKey,
                    deedType = reward.deedType.name,
                    rewardName = reward.name
                )
            }

            val title = when (reward.deedType) {
                DeedType.GOOD -> "✨ GOOD DEED REWARD UNLOCKED"
                DeedType.BAD -> "💀 BAD DEED REWARD UNLOCKED"
                DeedType.NEUTRAL -> "🏆 ITEM ACQUIRED"
            }
            _uiState.update {
                it.copy(
                    rewardBanner = RewardBanner(
                        title = title,
                        itemName = reward.name,
                        description = reward.description,
                        deedType = reward.deedType
                    )
                )
            }
        } ?: run {
            _uiState.update { it.copy(rewardBanner = null) }
        }

        if (targetKey.startsWith("next_chapter_")) {
            val nextCh = targetKey.replace("next_chapter_", "").toIntOrNull() ?: 1
            prefs.unlockedMaxChapter = maxOf(prefs.unlockedMaxChapter, nextCh)
            
            // If looping back to Chapter 1 from an ending, reset timeline stats (100% survival, 0 morality) and show menu
            val isTimelineLoopReset = (nextCh == 1 && _uiState.value.currentChapter > 1)
            val resetStats = isTimelineLoopReset

            loadChapterAndNode(
                chapterNum = nextCh,
                nodeKey = "start",
                resetStats = resetStats,
                initialSurvival = if (resetStats) 100 else _uiState.value.survival,
                initialMorality = if (resetStats) 0 else _uiState.value.morality
            )

            val targetScreen = if (isTimelineLoopReset) GameScreen.HOME_MENU else GameScreen.STORY
            _uiState.update {
                it.copy(
                    currentScreen = targetScreen,
                    unlockedMaxChapter = prefs.unlockedMaxChapter
                )
            }

            viewModelScope.launch {
                repository.savePlayerProgress(
                    chapter = nextCh,
                    nodeKey = "start",
                    survival = _uiState.value.survival,
                    morality = _uiState.value.morality,
                    unlockedMaxChapter = prefs.unlockedMaxChapter
                )
            }
            return
        }

        val chNodes = StoryDataRegistry.getChapterNodes(_uiState.value.currentChapter)
        val targetNode = chNodes[targetKey] ?: chNodes["start"] ?: return

        var newSurvival = _uiState.value.survival
        var newMorality = _uiState.value.morality
        var newFocus = _uiState.value.focus
        var newMythicEnergy = _uiState.value.mythicEnergy

        targetNode.deltaStat?.let { delta ->
            delta.survival?.let { newSurvival = (newSurvival + it).coerceIn(0, 100) }
            delta.morality?.let { newMorality += it }
            delta.focus?.let { newFocus = (newFocus + it).coerceIn(0, 100) }
            delta.mythicEnergy?.let { newMythicEnergy = (newMythicEnergy + it).coerceIn(0, 100) }
        }

        activeChoice?.deedType?.let { deed ->
            when (deed) {
                DeedType.GOOD -> {
                    newMythicEnergy = (newMythicEnergy + 15).coerceIn(0, 100)
                    newFocus = (newFocus + 10).coerceIn(0, 100)
                }
                DeedType.BAD -> {
                    newMythicEnergy = (newMythicEnergy + 20).coerceIn(0, 100)
                    newFocus = (newFocus - 15).coerceIn(0, 100)
                }
                DeedType.NEUTRAL -> {
                    if (targetNode.isCombatHighStakes) {
                        newMythicEnergy = (newMythicEnergy + 5).coerceIn(0, 100)
                        newFocus = (newFocus - 5).coerceIn(0, 100)
                    }
                }
            }
        }

        if (newSurvival <= 0 && targetKey != "defeat") {
            selectChoice("defeat", null)
            return
        }

        val newAlignment = when {
            newMorality >= 15 -> Alignment.HEROIC
            newMorality <= -15 -> Alignment.RUTHLESS
            else -> Alignment.NEUTRAL
        }

        // Update ambient music mood dynamically
        if (_uiState.value.soundEnabled) {
            val ambientMood = when {
                targetKey == "defeat" || newSurvival < 30 -> AmbientMood.TENSION
                newAlignment == Alignment.HEROIC -> AmbientMood.HEROIC
                newAlignment == Alignment.RUTHLESS -> AmbientMood.BRUTAL
                else -> AmbientMood.MYSTICAL
            }
            soundManager.setAmbientMood(ambientMood)

            if (targetNode.flash != null) soundManager.playFlashSound()
            if (targetNode.deltaStat?.survival != null && targetNode.deltaStat.survival < 0) soundManager.playDamageSound()
        }

        // Auto persist current progress to Room
        viewModelScope.launch {
            repository.savePlayerProgress(
                chapter = _uiState.value.currentChapter,
                nodeKey = targetKey,
                survival = newSurvival,
                morality = newMorality,
                unlockedMaxChapter = _uiState.value.unlockedMaxChapter
            )
        }

        _uiState.update {
            it.copy(
                activeNodeKey = targetKey,
                currentNode = targetNode,
                survival = newSurvival,
                morality = newMorality,
                focus = newFocus,
                mythicEnergy = newMythicEnergy,
                alignment = newAlignment,
                flashHex = targetNode.flash
            )
        }
    }

    fun activateFocusAim() {
        val s = _uiState.value
        if (s.focus < 20) return
        val newFocus = s.focus - 20
        val newSurvival = (s.survival + 15).coerceIn(0, 100)
        _uiState.update { it.copy(focus = newFocus, survival = newSurvival) }
        if (s.soundEnabled) soundManager.playClickSound()
        if (s.hapticsEnabled) soundManager.triggerVibration(100L)
    }

    fun activateMythicSurge() {
        val s = _uiState.value
        if (s.mythicEnergy < 30) return
        val newMythic = s.mythicEnergy - 30
        val newFocus = (s.focus + 35).coerceIn(0, 100)
        _uiState.update { it.copy(mythicEnergy = newMythic, focus = newFocus) }
        if (s.soundEnabled) soundManager.playHeroicAscensionSound()
        if (s.hapticsEnabled) soundManager.triggerVibration(180L)
    }

    fun dismissRewardBanner() {
        _uiState.update { it.copy(rewardBanner = null) }
    }

    fun clearFlash() {
        _uiState.update { it.copy(flashHex = null) }
    }

    private fun loadChapterAndNode(
        chapterNum: Int,
        nodeKey: String,
        resetStats: Boolean,
        initialSurvival: Int = _uiState.value.survival,
        initialMorality: Int = _uiState.value.morality
    ) {
        val chNodes = StoryDataRegistry.getChapterNodes(chapterNum)
        val node = chNodes[nodeKey] ?: chNodes["start"]!!

        val survival = if (resetStats) 100 else initialSurvival
        val morality = if (resetStats) 0 else initialMorality

        val alignment = when {
            morality >= 15 -> Alignment.HEROIC
            morality <= -15 -> Alignment.RUTHLESS
            else -> Alignment.NEUTRAL
        }

        _uiState.update {
            it.copy(
                currentChapter = chapterNum,
                activeNodeKey = nodeKey,
                currentNode = node,
                survival = survival,
                morality = morality,
                alignment = alignment,
                flashHex = node.flash
            )
        }
    }

    fun updateSoundEnabled(enabled: Boolean) {
        prefs.soundEnabled = enabled
        if (enabled) {
            soundManager.startAmbientMusic(AmbientMood.MYSTICAL)
        } else {
            soundManager.stopAmbientMusic()
        }
        _uiState.update { it.copy(soundEnabled = enabled) }
    }

    fun updateHapticsEnabled(enabled: Boolean) {
        prefs.hapticsEnabled = enabled
        _uiState.update { it.copy(hapticsEnabled = enabled) }
    }

    fun updateTextSpeed(speedMs: Long) {
        prefs.textSpeedMs = speedMs
        _uiState.update { it.copy(textSpeedMs = speedMs) }
    }

    override fun onCleared() {
        super.onCleared()
        soundManager.stopAmbientMusic()
    }
}
