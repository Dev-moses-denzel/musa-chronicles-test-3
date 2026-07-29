package com.example.ui.screens

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.FolderOpen
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.GameScreen
import com.example.ui.theme.BorderGlow
import com.example.ui.theme.DarkBackground
import com.example.ui.theme.DarkSurface
import com.example.ui.theme.GoldNeon
import com.example.ui.theme.IceBlueContainer
import com.example.ui.theme.IceBluePrimary
import com.example.ui.theme.OnIceBluePrimary
import com.example.ui.theme.TextLight
import com.example.ui.theme.TextMuted

@Composable
fun HomeScreen(
    hasSavedFile: Boolean,
    unlockedMaxChapter: Int,
    onStartGame: () -> Unit,
    onLoadGame: () -> Unit,
    onNavigate: (GameScreen) -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1.0f,
        targetValue = 1.04f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scalePulse"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
    ) {
        // Hero Background Artwork with dark gradient overlay
        Image(
            painter = painterResource(id = R.drawable.bg_apartment),
            contentDescription = "Penthouse Background",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            DarkBackground.copy(alpha = 0.65f),
                            DarkBackground.copy(alpha = 0.88f),
                            DarkBackground
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Header Branding Badge
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(30.dp))
                    .background(IceBlueContainer.copy(alpha = 0.4f))
                    .border(1.dp, IceBluePrimary.copy(alpha = 0.3f), RoundedCornerShape(30.dp))
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = null,
                    tint = IceBluePrimary,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "CHAPTER 01-$unlockedMaxChapter • ELEGANT EDITION",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = IceBluePrimary,
                    letterSpacing = 1.2.sp
                )
            }

            // Main Title Branding Cluster
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(vertical = 16.dp)
            ) {
                // Game Logo Icon
                Surface(
                    modifier = Modifier
                        .size(90.dp)
                        .scale(pulseScale)
                        .shadow(20.dp, CircleShape, spotColor = IceBluePrimary)
                        .clip(CircleShape)
                        .border(2.dp, IceBluePrimary, CircleShape),
                    color = DarkSurface
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_game_icon),
                        contentDescription = "Game Icon",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "MUSA CHRONICLES",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Black,
                    color = TextLight,
                    letterSpacing = 2.sp,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "THE GOLDEN SCAR LEGACY",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = GoldNeon,
                    letterSpacing = 3.sp,
                    textAlign = TextAlign.Center
                )
            }

            // Central Action Buttons Deck
            Column(
                modifier = Modifier.fillMaxWidth(0.9f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Primary Start Button
                Button(
                    onClick = onStartGame,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .scale(pulseScale)
                        .testTag("initiate_story_button"),
                    shape = RoundedCornerShape(28.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = IceBluePrimary,
                        contentColor = OnIceBluePrimary
                    ),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.PlayArrow,
                        contentDescription = null,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "INITIATE STORY",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 1.sp
                    )
                }

                // Load Save Game Button
                if (hasSavedFile) {
                    Button(
                        onClick = onLoadGame,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("load_save_button"),
                        shape = RoundedCornerShape(25.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = DarkSurface,
                            contentColor = IceBluePrimary
                        ),
                        border = androidx.compose.foundation.BorderStroke(1.dp, BorderGlow)
                    ) {
                        Icon(
                            imageVector = Icons.Default.FolderOpen,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "LOAD LAST SAVE",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Chapter Archives Button
                    OutlinedButton(
                        onClick = { onNavigate(GameScreen.CHAPTER_ARCHIVE) },
                        modifier = Modifier
                            .weight(1f)
                            .height(46.dp)
                            .testTag("archives_button"),
                        shape = RoundedCornerShape(23.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, BorderGlow),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = DarkSurface,
                            contentColor = TextLight
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Default.Book,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                            tint = IceBluePrimary
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(text = "ARCHIVES", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }

                    // Lore Codex Button
                    OutlinedButton(
                        onClick = { onNavigate(GameScreen.LORE_CODEX) },
                        modifier = Modifier
                            .weight(1f)
                            .height(46.dp)
                            .testTag("codex_button"),
                        shape = RoundedCornerShape(23.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, BorderGlow),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = DarkSurface,
                            contentColor = TextLight
                        )
                    ) {
                        Text(text = "📖 CODEX", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                }

                // Settings Button
                OutlinedButton(
                    onClick = { onNavigate(GameScreen.SETTINGS) },
                    modifier = Modifier
                        .fillMaxWidth(0.6f)
                        .height(42.dp)
                        .testTag("settings_button"),
                    shape = RoundedCornerShape(21.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, BorderGlow),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = TextMuted)
                ) {
                    Icon(
                        imageVector = Icons.Default.Settings,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(text = "SETTINGS", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            }

            // Footer Version Info
            Text(
                text = "Musa Chronicles • Elegant Dark Edition",
                fontSize = 10.sp,
                color = TextMuted,
                textAlign = TextAlign.Center
            )
        }
    }
}

