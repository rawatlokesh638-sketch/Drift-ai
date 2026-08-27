package com.example.ui.screens

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.AppScreen
import com.example.ui.NexusViewModel
import com.example.ui.theme.NexusBackground
import com.example.ui.theme.NexusBorder
import com.example.ui.theme.NexusCardBg
import com.example.ui.theme.NexusCyan
import com.example.ui.theme.NexusGlowMid
import com.example.ui.theme.NexusGlowStart
import com.example.ui.theme.NexusPink
import com.example.ui.theme.NexusPurple
import com.example.ui.theme.NexusTextPrimary
import com.example.ui.theme.NexusTextSecondary

@Composable
fun VoiceModeScreen(
    viewModel: NexusViewModel,
    modifier: Modifier = Modifier
) {
    val voiceStatus by viewModel.voiceStatus.collectAsState()
    val isVoiceActive by viewModel.isVoiceActive.collectAsState()
    val transcript by viewModel.voiceTranscript.collectAsState()
    val aiResponse by viewModel.voiceAiResponse.collectAsState()
    val amplitudes by viewModel.voiceAmplitudes.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.startVoiceMode()
    }

    val infiniteTransition = rememberInfiniteTransition(label = "orb_pulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 0.92f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(
            animation = tween(1800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse_scale"
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(NexusBackground)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Top Bar (Close & Title)
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(
                onClick = {
                    viewModel.stopVoiceMode()
                    viewModel.navigateTo(AppScreen.CHAT)
                },
                modifier = Modifier
                    .size(40.dp)
                    .background(NexusCardBg, CircleShape)
                    .border(1.dp, NexusBorder, CircleShape)
            ) {
                Icon(
                    imageVector = Icons.Filled.Close,
                    contentDescription = "Close Voice Mode",
                    tint = NexusTextPrimary
                )
            }

            Text(
                text = "Voice Mode",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = NexusTextPrimary
            )

            Spacer(modifier = Modifier.size(40.dp))
        }

        // Center Voice Visualizer & Status
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = voiceStatus,
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
                color = NexusCyan,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Glowing Cosmic Orb Visualizer
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(240.dp)
                    .scale(if (isVoiceActive) pulseScale else 1f)
            ) {
                // Background radial glow
                Box(
                    modifier = Modifier
                        .size(240.dp)
                        .background(
                            Brush.radialGradient(
                                listOf(
                                    NexusPurple.copy(alpha = 0.5f),
                                    NexusCyan.copy(alpha = 0.25f),
                                    Color.Transparent
                                )
                            ),
                            shape = CircleShape
                        )
                )

                // Outer Glowing Ring
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(190.dp)
                        .background(
                            Brush.sweepGradient(
                                listOf(
                                    NexusPurple,
                                    NexusPink,
                                    NexusCyan,
                                    NexusGlowMid,
                                    NexusPurple
                                )
                            ),
                            shape = CircleShape
                        )
                        .border(2.dp, NexusCyan.copy(alpha = 0.8f), CircleShape)
                        .padding(8.dp)
                ) {
                    // Inner Orb Core with Real-time Waveform Bars
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color(0xFF090D22), CircleShape)
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 24.dp)
                        ) {
                            amplitudes.forEach { amp ->
                                Box(
                                    modifier = Modifier
                                        .width(4.dp)
                                        .height((amp * 70).coerceIn(8f, 75f).dp)
                                        .background(
                                            Brush.verticalGradient(listOf(NexusCyan, NexusPurple)),
                                            shape = RoundedCornerShape(2.dp)
                                        )
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Subtitle Live Transcript
            if (transcript.isNotBlank()) {
                Text(
                    text = "\"$transcript\"",
                    fontSize = 14.sp,
                    color = NexusTextSecondary,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
            }

            if (aiResponse.isNotBlank()) {
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = aiResponse,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = NexusTextPrimary,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .background(NexusCardBg, RoundedCornerShape(14.dp))
                        .border(1.dp, NexusBorder, RoundedCornerShape(14.dp))
                        .padding(14.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Center Control: Tap to pause / resume
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = if (isVoiceActive) "Tap to pause" else "Tap to resume",
                    fontSize = 13.sp,
                    color = NexusTextSecondary,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                IconButton(
                    onClick = {
                        if (isVoiceActive) viewModel.stopVoiceMode() else viewModel.startVoiceMode()
                    },
                    modifier = Modifier
                        .size(56.dp)
                        .background(
                            Brush.linearGradient(listOf(NexusGlowStart, NexusGlowMid)),
                            shape = CircleShape
                        )
                        .testTag("voice_toggle_button")
                ) {
                    Icon(
                        imageVector = if (isVoiceActive) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                        contentDescription = "Toggle Voice",
                        tint = Color.White,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }
        }

        // Bottom Action Pills
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            VoiceActionPill(
                label = "Summarize this",
                onClick = {
                    viewModel.sendChatMessage("Summarize our voice conversation.")
                    viewModel.navigateTo(AppScreen.CHAT)
                }
            )
            VoiceActionPill(
                label = "Translate",
                onClick = {
                    viewModel.sendChatMessage("Translate what was just spoken into Spanish and French.")
                    viewModel.navigateTo(AppScreen.CHAT)
                }
            )
            VoiceActionPill(
                label = "Quick note",
                onClick = {
                    viewModel.addNote(
                        title = "Voice Note (${System.currentTimeMillis()})",
                        content = transcript.ifBlank { "Quantum computing explanation and discussion." },
                        category = "Notes",
                        tags = "Voice, Auto-Generated"
                    )
                    viewModel.navigateTo(AppScreen.NOTES)
                }
            )
        }
    }
}

@Composable
private fun VoiceActionPill(
    label: String,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .background(NexusCardBg)
            .border(1.dp, NexusBorder, RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 10.dp)
    ) {
        Text(
            text = label,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            color = NexusTextSecondary
        )
    }
}
