package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.example.data.GameScreen
import com.example.ui.screens.ChapterArchiveScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LoreCodexScreen
import com.example.ui.screens.MenuOverlayDialog
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.StoryScreen
import com.example.ui.theme.DarkBackground
import com.example.ui.theme.MusaChroniclesTheme
import com.example.viewmodel.GameViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: GameViewModel by viewModels()

    override fun onPause() {
        super.onPause()
        viewModel.onPause()
    }

    override fun onResume() {
        super.onResume()
        viewModel.onResume()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MusaChroniclesTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = DarkBackground
                ) {
                    val state by viewModel.uiState.collectAsState()

                    Box(modifier = Modifier.fillMaxSize()) {
                        Crossfade(targetState = state.currentScreen, label = "screen_transition") { screen ->
                            when (screen) {
                                GameScreen.HOME_MENU -> {
                                    HomeScreen(
                                        hasSavedFile = state.hasSavedFile,
                                        unlockedMaxChapter = state.unlockedMaxChapter,
                                        onStartGame = { viewModel.startNewGame() },
                                        onLoadGame = { viewModel.loadSavedGame() },
                                        onNavigate = { viewModel.navigateTo(it) }
                                    )
                                }
                                GameScreen.STORY -> {
                                    StoryScreen(
                                        currentChapter = state.currentChapter,
                                        node = state.currentNode,
                                        survival = state.survival,
                                        morality = state.morality,
                                        focus = state.focus,
                                        mythicEnergy = state.mythicEnergy,
                                        alignment = state.alignment,
                                        flashHex = state.flashHex,
                                        textSpeedMs = state.textSpeedMs,
                                        inventory = state.inventory,
                                        rewardBanner = state.rewardBanner,
                                        isInventoryOpen = state.isInventoryOpen,
                                        onSelectChoice = { viewModel.selectChoice(it) },
                                        onToggleMenu = { viewModel.toggleMenuOverlay() },
                                        onToggleInventory = { viewModel.toggleInventory() },
                                        onDismissRewardBanner = { viewModel.dismissRewardBanner() },
                                        onClearFlash = { viewModel.clearFlash() },
                                        onActivateFocusAim = { viewModel.activateFocusAim() },
                                        onActivateMythicSurge = { viewModel.activateMythicSurge() }
                                    )
                                }
                                GameScreen.CHAPTER_ARCHIVE -> {
                                    ChapterArchiveScreen(
                                        unlockedMaxChapter = state.unlockedMaxChapter,
                                        onSelectChapter = { viewModel.jumpToChapter(it) },
                                        onBack = { viewModel.navigateTo(GameScreen.HOME_MENU) }
                                    )
                                }
                                GameScreen.LORE_CODEX -> {
                                    LoreCodexScreen(
                                        onBack = { viewModel.navigateTo(GameScreen.HOME_MENU) }
                                    )
                                }
                                GameScreen.SETTINGS -> {
                                    SettingsScreen(
                                        soundEnabled = state.soundEnabled,
                                        hapticsEnabled = state.hapticsEnabled,
                                        textSpeedMs = state.textSpeedMs,
                                        onSoundToggle = { viewModel.updateSoundEnabled(it) },
                                        onHapticsToggle = { viewModel.updateHapticsEnabled(it) },
                                        onTextSpeedChange = { viewModel.updateTextSpeed(it) },
                                        onBack = { viewModel.navigateTo(GameScreen.HOME_MENU) }
                                    )
                                }
                            }
                        }

                        // Save / In-Game System Menu Overlay
                        if (state.isMenuOverlayVisible) {
                            MenuOverlayDialog(
                                hasSavedFile = state.hasSavedFile,
                                saveSlots = state.saveSlots,
                                onQuickSave = { viewModel.quickSave() },
                                onQuickLoad = { viewModel.loadSavedGame() },
                                onSaveToSlot = { slotId -> viewModel.saveToSlot(slotId) },
                                onLoadFromSlot = { slotId -> viewModel.loadFromSlot(slotId) },
                                onDeleteSlot = { slotId -> viewModel.deleteSaveSlot(slotId) },
                                onRestartChapter = { viewModel.restartCurrentChapter() },
                                onReturnHome = { viewModel.navigateTo(GameScreen.HOME_MENU) },
                                onClose = { viewModel.toggleMenuOverlay() }
                            )
                        }
                    }
                }
            }
        }
    }
}
