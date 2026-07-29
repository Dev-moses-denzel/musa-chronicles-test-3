package com.example.data.db

import kotlinx.coroutines.flow.Flow

class GameRepository(
    private val playerProgressDao: PlayerProgressDao,
    private val inventoryDao: InventoryDao,
    private val choiceHistoryDao: ChoiceHistoryDao,
    private val saveSlotDao: SaveSlotDao
) {
    val playerProgressFlow: Flow<PlayerProgressEntity?> = playerProgressDao.getProgress()
    val inventoryItemsFlow: Flow<List<InventoryItemEntity>> = inventoryDao.getAllItems()
    val choiceHistoryFlow: Flow<List<StoryChoiceHistoryEntity>> = choiceHistoryDao.getAllHistory()
    val saveSlotsFlow: Flow<List<SaveSlotEntity>> = saveSlotDao.getAllSlots()

    suspend fun saveToSlot(
        slotId: Int,
        slotName: String,
        chapter: Int,
        nodeKey: String,
        survival: Int,
        morality: Int,
        focus: Int,
        mythicEnergy: Int,
        unlockedMaxChapter: Int
    ) {
        val slot = SaveSlotEntity(
            slotId = slotId,
            slotName = slotName,
            currentChapter = chapter,
            activeNodeKey = nodeKey,
            survival = survival,
            morality = morality,
            focus = focus,
            mythicEnergy = mythicEnergy,
            unlockedMaxChapter = unlockedMaxChapter,
            timestamp = System.currentTimeMillis(),
            isUsed = true
        )
        saveSlotDao.saveSlot(slot)
    }

    suspend fun loadSlotDirect(slotId: Int): SaveSlotEntity? {
        return saveSlotDao.getSlotById(slotId)
    }

    suspend fun deleteSlot(slotId: Int) {
        saveSlotDao.deleteSlot(slotId)
    }

    suspend fun savePlayerProgress(
        chapter: Int,
        nodeKey: String,
        survival: Int,
        morality: Int,
        unlockedMaxChapter: Int
    ) {
        val entity = PlayerProgressEntity(
            id = 1,
            currentChapter = chapter,
            activeNodeKey = nodeKey,
            survival = survival,
            morality = morality,
            unlockedMaxChapter = unlockedMaxChapter,
            timestamp = System.currentTimeMillis()
        )
        playerProgressDao.saveProgress(entity)
    }

    suspend fun addInventoryItem(
        itemId: String,
        name: String,
        description: String,
        deedType: String,
        chapter: Int,
        nodeKey: String
    ) {
        val item = InventoryItemEntity(
            itemId = itemId,
            name = name,
            description = description,
            deedType = deedType,
            chapterAcquired = chapter,
            acquiredAtNodeKey = nodeKey
        )
        inventoryDao.insertItem(item)
    }

    suspend fun recordChoiceHistory(
        chapter: Int,
        nodeKey: String,
        choiceText: String,
        targetNodeKey: String,
        deedType: String,
        rewardName: String?
    ) {
        val history = StoryChoiceHistoryEntity(
            chapter = chapter,
            nodeKey = nodeKey,
            choiceText = choiceText,
            targetNodeKey = targetNodeKey,
            deedType = deedType,
            rewardName = rewardName
        )
        choiceHistoryDao.insertHistory(history)
    }

    suspend fun clearAllGameData() {
        playerProgressDao.clearProgress()
        inventoryDao.clearInventory()
        choiceHistoryDao.clearHistory()
    }
}
