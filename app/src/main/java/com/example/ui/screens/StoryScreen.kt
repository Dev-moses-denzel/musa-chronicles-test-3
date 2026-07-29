package com.example.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.Alignment as StoryAlignment
import com.example.data.Choice
import com.example.data.DeedType
import com.example.data.RewardBanner
import com.example.data.StoryNode
import com.example.data.db.InventoryItemEntity
import com.example.ui.theme.BorderGlow
import com.example.ui.theme.CrimsonNeon
import com.example.ui.theme.DarkBackground
import com.example.ui.theme.DarkSurface
import com.example.ui.theme.HeroicCyan
import com.example.ui.theme.IceBluePrimary
import com.example.ui.theme.OnIceBluePrimary
import com.example.ui.theme.RuthlessViolet
import com.example.ui.theme.TextLight
import com.example.ui.theme.TextMuted
import kotlinx.coroutines.delay

@Composable
fun StoryScreen(
    currentChapter: Int,
    node: StoryNode,
    survival: Int,
    morality: Int,
    focus: Int = 85,
    mythicEnergy: Int = 60,
    alignment: StoryAlignment,
    flashHex: String?,
    textSpeedMs: Long,
    inventory: List<InventoryItemEntity>,
    rewardBanner: RewardBanner?,
    isInventoryOpen: Boolean,
    onSelectChoice: (Choice) -> Unit,
    onToggleMenu: () -> Unit,
    onToggleInventory: () -> Unit,
    onDismissRewardBanner: () -> Unit,
    onClearFlash: () -> Unit,
    onActivateFocusAim: () -> Unit = {},
    onActivateMythicSurge: () -> Unit = {}
) {
    val bgDrawableRes = if (node.bg.lowercase() == "alley") R.drawable.bg_alley else R.drawable.bg_apartment

    // Typewriter effect state
    var displayedText by remember(node.text) { mutableStateOf("") }
    var isTextComplete by remember(node.text) { mutableStateOf(false) }

    LaunchedEffect(node.text) {
        displayedText = ""
        isTextComplete = false
        val fullText = node.text
        for (i in 1..fullText.length) {
            displayedText = fullText.substring(0, i)
            delay(textSpeedMs)
        }
        isTextComplete = true
    }

    // Flash animation overlay
    val flashAlpha = remember { Animatable(0f) }
    val parsedFlashColor = remember(flashHex) {
        try {
            if (!flashHex.isNullOrBlank()) {
                Color(android.graphics.Color.parseColor(flashHex))
            } else null
        } catch (_: Exception) {
            null
        }
    }

    LaunchedEffect(flashHex) {
        if (parsedFlashColor != null) {
            flashAlpha.snapTo(0.6f)
            flashAlpha.animateTo(0f, animationSpec = tween(400))
            onClearFlash()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
    ) {
        // Dynamic Story Background Image
        Image(
            painter = painterResource(id = bgDrawableRes),
            contentDescription = "Story Scene Background",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // Gradient Dark Overlay for readability
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            DarkBackground.copy(alpha = 0.75f),
                            DarkBackground.copy(alpha = 0.6f),
                            DarkBackground.copy(alpha = 0.98f)
                        )
                    )
                )
        )

        // Main Layout Container
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // --- CYBER COMBAT HUD OVERLAY ---
            CyberCombatHudOverlay(
                isVisible = node.isCombatHighStakes,
                survival = survival,
                focus = focus,
                mythicEnergy = mythicEnergy,
                onActivateFocusAim = onActivateFocusAim,
                onActivateMythicSurge = onActivateMythicSurge,
                modifier = Modifier.padding(bottom = 6.dp)
            )

            // --- TOP HUD LAYER ---
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(25.dp))
                    .background(DarkSurface)
                    .border(1.dp, BorderGlow, RoundedCornerShape(25.dp))
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Survival Health Pill
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Favorite,
                        contentDescription = "Survival",
                        tint = if (survival < 30) CrimsonNeon else IceBluePrimary,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Column {
                        Text(
                            text = "SURVIVAL: $survival%",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (survival < 30) CrimsonNeon else IceBluePrimary
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        LinearProgressIndicator(
                            progress = { survival / 100f },
                            modifier = Modifier
                                .width(54.dp)
                                .height(4.dp)
                                .clip(RoundedCornerShape(2.dp)),
                            color = if (survival < 30) CrimsonNeon else IceBluePrimary,
                            trackColor = BorderGlow
                        )
                    }
                }

                // Path Alignment Pill
                val alignColor = when (alignment) {
                    StoryAlignment.HEROIC -> HeroicCyan
                    StoryAlignment.RUTHLESS -> RuthlessViolet
                    StoryAlignment.NEUTRAL -> IceBluePrimary
                }
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = alignColor.copy(alpha = 0.15f),
                    border = androidx.compose.foundation.BorderStroke(1.dp, alignColor)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Shield,
                            contentDescription = null,
                            tint = alignColor,
                            modifier = Modifier.size(12.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = alignment.name,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = alignColor
                        )
                    }
                }

                // Inventory & Menu Buttons
                Row(verticalAlignment = Alignment.CenterVertically) {
                    // Inventory Button
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = IceBluePrimary.copy(alpha = 0.15f),
                        border = androidx.compose.foundation.BorderStroke(1.dp, IceBluePrimary.copy(alpha = 0.4f)),
                        modifier = Modifier
                            .clickable { onToggleInventory() }
                            .testTag("hud_inventory_button")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Inventory2,
                                contentDescription = "Inventory",
                                tint = IceBluePrimary,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "DEEDS (${inventory.size})",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = IceBluePrimary
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(6.dp))

                    // Menu Button
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = IceBluePrimary.copy(alpha = 0.15f),
                        border = androidx.compose.foundation.BorderStroke(1.dp, IceBluePrimary.copy(alpha = 0.4f)),
                        modifier = Modifier.clickable { onToggleMenu() }.testTag("hud_menu_button")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Menu,
                                contentDescription = "Menu",
                                tint = IceBluePrimary,
                                modifier = Modifier.size(14.dp)
                            )
                        }
                    }
                }
            }

            // --- CENTRAL CHOICE DECK ---
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(vertical = 8.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (node.choices.isNotEmpty()) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth(0.98f)
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        node.choices.forEach { choice ->
                            ChoiceCard(choice = choice, onClick = { onSelectChoice(choice) })
                        }
                    }
                } else {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth(0.98f)
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        ChoiceCard(
                            choice = Choice("🔄 Restart Current Chapter", "restart_chapter"),
                            onClick = { onSelectChoice(Choice("🔄 Restart Current Chapter", "restart_chapter")) }
                        )
                        ChoiceCard(
                            choice = Choice("🏠 Return to Main Menu", "next_chapter_1"),
                            onClick = { onSelectChoice(Choice("🏠 Return to Main Menu", "next_chapter_1")) }
                        )
                    }
                }
            }

            // --- BOTTOM DIALOGUE WINDOW ---
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(DarkSurface)
                    .border(1.dp, BorderGlow, RoundedCornerShape(24.dp))
                    .clickable {
                        if (!isTextComplete) {
                            displayedText = node.text
                            isTextComplete = true
                        }
                    }
                    .padding(18.dp)
            ) {
                // Speaker Name Tag
                Surface(
                    modifier = Modifier.align(Alignment.TopStart),
                    shape = RoundedCornerShape(8.dp),
                    color = IceBluePrimary
                ) {
                    Text(
                        text = node.name.uppercase(),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Black,
                        color = OnIceBluePrimary,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                        letterSpacing = 1.sp
                    )
                }

                // Story Narrative Text
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(top = 28.dp, bottom = 12.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    Text(
                        text = displayedText,
                        fontSize = 14.sp,
                        lineHeight = 22.sp,
                        fontWeight = FontWeight.Normal,
                        color = TextLight
                    )
                }

                // Tap Indicator
                if (isTextComplete) {
                    Text(
                        text = "Tap to Proceed ▶",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = IceBluePrimary,
                        letterSpacing = 0.5.sp,
                        modifier = Modifier.align(Alignment.BottomEnd)
                    )
                }
            }
        }

        // Reward Banner Overlay at Top
        RewardBannerOverlay(
            banner = rewardBanner,
            onDismiss = onDismissRewardBanner,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .statusBarsPadding()
        )

        // Inventory Dialog Sheet
        if (isInventoryOpen) {
            InventoryDialog(
                inventoryItems = inventory,
                onClose = onToggleInventory
            )
        }

        // Animated Screen Flash Overlay
        if (parsedFlashColor != null && flashAlpha.value > 0f) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(parsedFlashColor.copy(alpha = flashAlpha.value))
            )
        }
    }
}

@Composable
fun ChoiceCard(choice: Choice, onClick: () -> Unit) {
    val borderColor = when (choice.deedType) {
        DeedType.GOOD -> IceBluePrimary.copy(alpha = 0.8f)
        DeedType.BAD -> CrimsonNeon.copy(alpha = 0.8f)
        DeedType.NEUTRAL -> BorderGlow
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable { onClick() }
            .testTag("choice_card_${choice.target}"),
        colors = CardDefaults.cardColors(containerColor = DarkSurface),
        border = androidx.compose.foundation.BorderStroke(1.dp, borderColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = choice.text,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = TextLight,
                    lineHeight = 18.sp,
                    modifier = Modifier.weight(1f)
                )
                if (choice.deedType != DeedType.NEUTRAL) {
                    Spacer(modifier = Modifier.width(8.dp))
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = if (choice.deedType == DeedType.GOOD) IceBluePrimary.copy(alpha = 0.2f) else CrimsonNeon.copy(alpha = 0.2f)
                    ) {
                        Text(
                            text = if (choice.deedType == DeedType.GOOD) "✨ GOOD DEED" else "💀 BAD DEED",
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Black,
                            color = if (choice.deedType == DeedType.GOOD) IceBluePrimary else CrimsonNeon,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }
            }
            if (choice.reward != null) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Reward: ${choice.reward.name}",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextMuted
                )
            }
        }
    }
}
