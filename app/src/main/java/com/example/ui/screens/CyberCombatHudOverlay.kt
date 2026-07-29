package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CenterFocusStrong
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.BorderGlow
import com.example.ui.theme.CrimsonNeon
import com.example.ui.theme.HeroicCyan
import com.example.ui.theme.IceBluePrimary

val CyberCyan = Color(0xFF00F0FF)
val CyberGold = Color(0xFFFFB700)
val CyberMagenta = Color(0xFFE000FF)
val CyberDarkObsidian = Color(0xED0A0F1D)
val CyberDarkBorder = Color(0x8000F0FF)

@Composable
fun CyberCombatHudOverlay(
    isVisible: Boolean,
    survival: Int,
    focus: Int,
    mythicEnergy: Int,
    onActivateFocusAim: () -> Unit,
    onActivateMythicSurge: () -> Unit,
    modifier: Modifier = Modifier
) {
    AnimatedVisibility(
        visible = isVisible,
        enter = fadeIn(tween(300)) + slideInVertically(initialOffsetY = { -it }),
        exit = fadeOut(tween(250)) + slideOutVertically(targetOffsetY = { -it }),
        modifier = modifier
    ) {
        val infiniteTransition = rememberInfiniteTransition(label = "hudPulse")
        val beaconAlpha by infiniteTransition.animateFloat(
            initialValue = 0.3f,
            targetValue = 1.0f,
            animationSpec = infiniteRepeatable(
                animation = tween(800, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "beaconAlpha"
        )

        val animatedSurvival by animateFloatAsState(
            targetValue = (survival.coerceIn(0, 100) / 100f),
            animationSpec = tween(500),
            label = "animatedSurvival"
        )
        val animatedFocus by animateFloatAsState(
            targetValue = (focus.coerceIn(0, 100) / 100f),
            animationSpec = tween(500),
            label = "animatedFocus"
        )
        val animatedMythic by animateFloatAsState(
            targetValue = (mythicEnergy.coerceIn(0, 100) / 100f),
            animationSpec = tween(500),
            label = "animatedMythic"
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 4.dp)
                .clip(CutCornerShape(topStart = 0.dp, topEnd = 0.dp, bottomStart = 12.dp, bottomEnd = 12.dp))
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            CyberDarkObsidian,
                            Color(0xFA050812)
                        )
                    )
                )
                .border(
                    width = 1.dp,
                    brush = Brush.horizontalGradient(
                        colors = listOf(CyberCyan.copy(alpha = 0.6f), CyberGold.copy(alpha = 0.6f), CyberMagenta.copy(alpha = 0.6f))
                    ),
                    shape = CutCornerShape(topStart = 0.dp, topEnd = 0.dp, bottomStart = 12.dp, bottomEnd = 12.dp)
                )
                .padding(horizontal = 12.dp, vertical = 8.dp)
                .testTag("cyber_combat_hud")
        ) {
            // Cyber Grid / Corner reticle canvas accent
            Canvas(modifier = Modifier.matchParentSize()) {
                val w = size.width
                val h = size.height

                // Corner crosshairs
                val strokeWidth = 1.5f
                val bracketLen = 14f

                // Top Left
                drawPath(
                    path = Path().apply {
                        moveTo(0f, bracketLen)
                        lineTo(0f, 0f)
                        lineTo(bracketLen, 0f)
                    },
                    color = CyberCyan.copy(alpha = 0.5f),
                    style = Stroke(width = strokeWidth)
                )
                // Top Right
                drawPath(
                    path = Path().apply {
                        moveTo(w - bracketLen, 0f)
                        lineTo(w, 0f)
                        lineTo(w, bracketLen)
                    },
                    color = CyberCyan.copy(alpha = 0.5f),
                    style = Stroke(width = strokeWidth)
                )
                // Bottom Left
                drawPath(
                    path = Path().apply {
                        moveTo(0f, h - bracketLen)
                        lineTo(0f, h)
                        lineTo(bracketLen, h)
                    },
                    color = CyberGold.copy(alpha = 0.5f),
                    style = Stroke(width = strokeWidth)
                )
                // Bottom Right
                drawPath(
                    path = Path().apply {
                        moveTo(w - bracketLen, h)
                        lineTo(w, h)
                        lineTo(w, h - bracketLen)
                    },
                    color = CyberMagenta.copy(alpha = 0.5f),
                    style = Stroke(width = strokeWidth)
                )
            }

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                // Header Bar
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(CrimsonNeon)
                                .alpha(beaconAlpha)
                        )
                        Text(
                            text = "CYBER TACTICAL HUD // HIGH-STAKES SCENE",
                            color = CyberCyan,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Monospace,
                            letterSpacing = 1.sp
                        )
                    }

                    Text(
                        text = "SYS.ONLINE",
                        color = CyberGold,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.SemiBold,
                        fontFamily = FontFamily.Monospace,
                        letterSpacing = 0.8.sp
                    )
                }

                // Gauge Bars Grid
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Vitality Gauge
                    HudStatBar(
                        label = "VITALITY",
                        valueText = "$survival%",
                        progress = animatedSurvival,
                        barColor = HeroicCyan,
                        icon = Icons.Default.Shield,
                        modifier = Modifier.weight(1f)
                    )

                    // Focus Gauge
                    HudStatBar(
                        label = "FOCUS",
                        valueText = "$focus%",
                        progress = animatedFocus,
                        barColor = CyberGold,
                        icon = Icons.Default.CenterFocusStrong,
                        modifier = Modifier.weight(1f)
                    )

                    // Mythic Energy Gauge
                    HudStatBar(
                        label = "MYTHIC",
                        valueText = "$mythicEnergy%",
                        progress = animatedMythic,
                        barColor = CyberMagenta,
                        icon = Icons.Default.Bolt,
                        modifier = Modifier.weight(1f)
                    )
                }

                // Tactical Quick Burst Actions Bar
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Focus Aim Button
                    Surface(
                        onClick = onActivateFocusAim,
                        enabled = focus >= 20,
                        shape = CutCornerShape(4.dp),
                        color = if (focus >= 20) Color(0x33FFB700) else Color(0x11FFFFFF),
                        border = androidx.compose.foundation.BorderStroke(
                            width = 1.dp,
                            color = if (focus >= 20) CyberGold.copy(alpha = 0.8f) else Color.Gray.copy(alpha = 0.3f)
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .height(26.dp)
                            .testTag("hud_focus_aim_btn")
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.CenterFocusStrong,
                                contentDescription = "Focus Aim",
                                tint = if (focus >= 20) CyberGold else Color.Gray,
                                modifier = Modifier.size(12.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "FOCUS AIM (-20)",
                                color = if (focus >= 20) Color.White else Color.Gray,
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                fontFamily = FontFamily.Monospace
                            )
                        }
                    }

                    // Mythic Surge Button
                    Surface(
                        onClick = onActivateMythicSurge,
                        enabled = mythicEnergy >= 30,
                        shape = CutCornerShape(4.dp),
                        color = if (mythicEnergy >= 30) Color(0x33E000FF) else Color(0x11FFFFFF),
                        border = androidx.compose.foundation.BorderStroke(
                            width = 1.dp,
                            color = if (mythicEnergy >= 30) CyberMagenta.copy(alpha = 0.8f) else Color.Gray.copy(alpha = 0.3f)
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .height(26.dp)
                            .testTag("hud_mythic_surge_btn")
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.AutoAwesome,
                                contentDescription = "Mythic Surge",
                                tint = if (mythicEnergy >= 30) CyberMagenta else Color.Gray,
                                modifier = Modifier.size(12.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "MYTHIC SURGE (-30)",
                                color = if (mythicEnergy >= 30) Color.White else Color.Gray,
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                fontFamily = FontFamily.Monospace
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun HudStatBar(
    label: String,
    valueText: String,
    progress: Float,
    barColor: Color,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .background(Color(0x33000000), shape = RoundedCornerShape(4.dp))
            .border(0.5.dp, barColor.copy(alpha = 0.3f), shape = RoundedCornerShape(4.dp))
            .padding(4.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = icon,
                    contentDescription = label,
                    tint = barColor,
                    modifier = Modifier.size(10.dp)
                )
                Spacer(modifier = Modifier.width(2.dp))
                Text(
                    text = label,
                    color = Color.LightGray,
                    fontSize = 8.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Monospace
                )
            }
            Text(
                text = valueText,
                color = barColor,
                fontSize = 8.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace
            )
        }

        Spacer(modifier = Modifier.height(3.dp))

        // Cyber segment progress bar
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(5.dp)
                .clip(RoundedCornerShape(2.dp))
                .background(Color(0x661A2234))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(progress.coerceIn(0f, 1f))
                    .height(5.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(
                                barColor.copy(alpha = 0.6f),
                                barColor
                            )
                        )
                    )
            )
        }
    }
}
