package com.example.ui.screens

import android.icu.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CenterFocusStrong
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.FolderOpen
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.SaveSlotEntity
import com.example.ui.theme.BorderGlow
import com.example.ui.theme.CrimsonNeon
import com.example.ui.theme.DarkSurface
import com.example.ui.theme.DarkSurfaceVariant
import com.example.ui.theme.HeroicCyan
import com.example.ui.theme.IceBluePrimary
import com.example.ui.theme.OnIceBluePrimary
import com.example.ui.theme.TextLight
import com.example.ui.theme.TextMuted

@Composable
fun MenuOverlayDialog(
    hasSavedFile: Boolean,
    saveSlots: List<SaveSlotEntity>,
    onQuickSave: () -> Unit,
    onQuickLoad: () -> Unit,
    onSaveToSlot: (Int) -> Unit,
    onLoadFromSlot: (Int) -> Unit,
    onDeleteSlot: (Int) -> Unit,
    onRestartChapter: () -> Unit,
    onReturnHome: () -> Unit,
    onClose: () -> Unit
) {
    var selectedTab by remember { mutableStateOf(0) } // 0 = Multi-Slot Save Manager, 1 = Quick Controls

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.82f))
            .clickable { onClose() },
        contentAlignment = Alignment.Center
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.92f)
                .fillMaxHeight(0.85f)
                .clip(CutCornerShape(16.dp))
                .clickable(enabled = false) {}
                .border(1.dp, Brush.horizontalGradient(listOf(CyberCyan, CyberGold)), CutCornerShape(16.dp)),
            color = DarkSurface,
            shadowElevation = 24.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(18.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "CYBER TACTICAL SYSTEM // LOGS & SLOTS",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Black,
                        fontFamily = FontFamily.Monospace,
                        color = CyberCyan,
                        letterSpacing = 1.2.sp
                    )

                    Text(
                        text = "CLOSE ✕",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextMuted,
                        modifier = Modifier
                            .clickable { onClose() }
                            .padding(4.dp)
                            .testTag("close_menu_btn")
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Tab Switcher
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(38.dp)
                        .background(Color(0x44000000), CutCornerShape(8.dp))
                        .padding(2.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    // Tab 0: Save Slots
                    Surface(
                        onClick = { selectedTab = 0 },
                        shape = CutCornerShape(6.dp),
                        color = if (selectedTab == 0) CyberCyan.copy(alpha = 0.25f) else Color.Transparent,
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            if (selectedTab == 0) CyberCyan else Color.Transparent
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .testTag("tab_save_slots")
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "ROOM SAVE SLOTS",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                fontFamily = FontFamily.Monospace,
                                color = if (selectedTab == 0) CyberCyan else TextMuted
                            )
                        }
                    }

                    // Tab 1: Quick Actions
                    Surface(
                        onClick = { selectedTab = 1 },
                        shape = CutCornerShape(6.dp),
                        color = if (selectedTab == 1) CyberGold.copy(alpha = 0.25f) else Color.Transparent,
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            if (selectedTab == 1) CyberGold else Color.Transparent
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .testTag("tab_quick_actions")
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "QUICK ACTIONS",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                fontFamily = FontFamily.Monospace,
                                color = if (selectedTab == 1) CyberGold else TextMuted
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                if (selectedTab == 0) {
                    // Multi-Slot Save Manager View
                    val slotsMap = remember(saveSlots) { saveSlots.associateBy { it.slotId } }

                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items((1..5).toList()) { slotId ->
                            val slot = slotsMap[slotId]
                            SaveSlotItemCard(
                                slotId = slotId,
                                slotEntity = slot,
                                onSave = { onSaveToSlot(slotId) },
                                onLoad = { onLoadFromSlot(slotId) },
                                onDelete = { onDeleteSlot(slotId) }
                            )
                        }
                    }
                } else {
                    // Quick Controls View
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Spacer(modifier = Modifier.height(8.dp))

                        // Quick Save
                        Button(
                            onClick = onQuickSave,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("quick_save_btn"),
                            shape = CutCornerShape(8.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = CyberCyan,
                                contentColor = Color.Black
                            )
                        ) {
                            Icon(imageVector = Icons.Default.Save, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = "QUICK SAVE PROGRESS", fontSize = 12.sp, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace)
                        }

                        // Quick Load
                        Button(
                            onClick = onQuickLoad,
                            enabled = hasSavedFile,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("quick_load_btn"),
                            shape = CutCornerShape(8.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = DarkSurfaceVariant,
                                contentColor = CyberCyan
                            ),
                            border = androidx.compose.foundation.BorderStroke(1.dp, BorderGlow)
                        ) {
                            Icon(imageVector = Icons.Default.FolderOpen, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = "LOAD LAST AUTO/QUICK SAVE", fontSize = 12.sp, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace)
                        }

                        // Restart Chapter
                        OutlinedButton(
                            onClick = onRestartChapter,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(44.dp)
                                .testTag("restart_chapter_btn"),
                            shape = CutCornerShape(8.dp),
                            border = androidx.compose.foundation.BorderStroke(1.dp, CrimsonNeon.copy(alpha = 0.6f)),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = CrimsonNeon)
                        ) {
                            Icon(imageVector = Icons.Default.Refresh, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = "RESTART CHAPTER", fontSize = 11.sp, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace)
                        }

                        // Return Home
                        OutlinedButton(
                            onClick = onReturnHome,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(44.dp)
                                .testTag("return_home_btn"),
                            shape = CutCornerShape(8.dp),
                            border = androidx.compose.foundation.BorderStroke(1.dp, BorderGlow),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = TextLight)
                        ) {
                            Icon(imageVector = Icons.Default.Home, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = "RETURN TO MAIN MENU", fontSize = 11.sp, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SaveSlotItemCard(
    slotId: Int,
    slotEntity: SaveSlotEntity?,
    onSave: () -> Unit,
    onLoad: () -> Unit,
    onDelete: () -> Unit
) {
    val dateFormat = remember { SimpleDateFormat("MMM dd, HH:mm", Locale.getDefault()) }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(CutCornerShape(8.dp))
            .border(
                width = 1.dp,
                color = if (slotEntity != null) CyberCyan.copy(alpha = 0.5f) else Color(0x33FFFFFF),
                shape = CutCornerShape(8.dp)
            )
            .testTag("save_slot_$slotId"),
        color = if (slotEntity != null) Color(0x220A1628) else Color(0x11000000)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "SLOT 0$slotId",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Monospace,
                    color = if (slotEntity != null) CyberGold else TextMuted
                )

                if (slotEntity != null) {
                    Text(
                        text = dateFormat.format(Date(slotEntity.timestamp)),
                        fontSize = 9.sp,
                        fontFamily = FontFamily.Monospace,
                        color = TextMuted
                    )
                } else {
                    Text(
                        text = "EMPTY SLOT",
                        fontSize = 9.sp,
                        fontFamily = FontFamily.Monospace,
                        color = Color.Gray
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            if (slotEntity != null) {
                // Title
                Text(
                    text = slotEntity.slotName,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    maxLines = 1
                )

                Spacer(modifier = Modifier.height(6.dp))

                // Stats summary row
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    StatPill(icon = Icons.Default.Shield, text = "${slotEntity.survival}%", color = HeroicCyan)
                    StatPill(icon = Icons.Default.CenterFocusStrong, text = "${slotEntity.focus}%", color = CyberGold)
                    StatPill(icon = Icons.Default.AutoAwesome, text = "${slotEntity.mythicEnergy}%", color = CyberMagenta)
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Action buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Load
                    Button(
                        onClick = onLoad,
                        shape = CutCornerShape(4.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = CyberCyan, contentColor = Color.Black),
                        modifier = Modifier
                            .weight(1.2f)
                            .height(30.dp)
                            .testTag("load_slot_$slotId")
                    ) {
                        Text("LOAD", fontSize = 10.sp, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace)
                    }

                    // Overwrite Save
                    OutlinedButton(
                        onClick = onSave,
                        shape = CutCornerShape(4.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, CyberGold.copy(alpha = 0.8f)),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = CyberGold),
                        modifier = Modifier
                            .weight(1.4f)
                            .height(30.dp)
                            .testTag("overwrite_slot_$slotId")
                    ) {
                        Text("OVERWRITE", fontSize = 9.sp, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace)
                    }

                    // Delete
                    IconButton(
                        onClick = onDelete,
                        modifier = Modifier
                            .size(30.dp)
                            .testTag("delete_slot_$slotId")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Delete Slot",
                            tint = CrimsonNeon,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            } else {
                // Empty Slot Save Action
                OutlinedButton(
                    onClick = onSave,
                    shape = CutCornerShape(4.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, CyberCyan.copy(alpha = 0.6f)),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = CyberCyan),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(32.dp)
                        .testTag("save_to_slot_$slotId")
                ) {
                    Icon(imageVector = Icons.Default.Save, contentDescription = null, modifier = Modifier.size(12.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("SAVE TO SLOT 0$slotId", fontSize = 10.sp, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace)
                }
            }
        }
    }
}

@Composable
private fun StatPill(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    text: String,
    color: Color
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .background(Color(0x33000000), RoundedCornerShape(3.dp))
            .border(0.5.dp, color.copy(alpha = 0.4f), RoundedCornerShape(3.dp))
            .padding(horizontal = 4.dp, vertical = 2.dp)
    ) {
        Icon(imageVector = icon, contentDescription = null, tint = color, modifier = Modifier.size(9.dp))
        Spacer(modifier = Modifier.width(3.dp))
        Text(text = text, color = color, fontSize = 8.sp, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Monospace)
    }
}
