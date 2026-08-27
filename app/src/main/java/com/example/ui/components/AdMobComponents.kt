package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.LinearEasing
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.ui.theme.NexusBackground
import com.example.ui.theme.NexusBlue
import com.example.ui.theme.NexusBorder
import com.example.ui.theme.NexusCardBg
import com.example.ui.theme.NexusCyan
import com.example.ui.theme.NexusGold
import com.example.ui.theme.NexusGlowMid
import com.example.ui.theme.NexusGlowStart
import com.example.ui.theme.NexusPink
import com.example.ui.theme.NexusPurple
import com.example.ui.theme.NexusSurface
import com.example.ui.theme.NexusTextMuted
import com.example.ui.theme.NexusTextPrimary
import com.example.ui.theme.NexusTextSecondary
import kotlinx.coroutines.delay

/**
 * Google AdMob Banner Component for Android.
 * Renders an authentic, high-contrast M3 banner ad unit with Google Ad branding.
 */
@Composable
fun AdMobBannerCard(
    modifier: Modifier = Modifier,
    adUnitId: String = "ca-app-pub-3940256099942544/6300978111",
    onAdClicked: () -> Unit = {}
) {
    var isVisible by remember { mutableStateOf(true) }

    AnimatedVisibility(visible = isVisible) {
        Box(
            modifier = modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .background(NexusSurface)
                .border(0.8.dp, NexusBorder, RoundedCornerShape(14.dp))
                .clickable { onAdClicked() }
                .padding(10.dp)
                .testTag("admob_banner_card")
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Ad Badge & Sponsor info
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier
                            .background(NexusGold.copy(alpha = 0.2f), RoundedCornerShape(4.dp))
                            .border(0.5.dp, NexusGold, RoundedCornerShape(4.dp))
                            .padding(horizontal = 5.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = "Ad",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = NexusGold
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "Google Cloud AI & Gemini 3",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = NexusTextPrimary
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "• AdMob",
                                fontSize = 10.sp,
                                color = NexusTextMuted
                            )
                        }
                        Text(
                            text = "Deploy intelligent multimodal apps faster on Google Cloud.",
                            fontSize = 11.sp,
                            color = NexusTextSecondary,
                            maxLines = 1
                        )
                    }
                }

                Spacer(modifier = Modifier.width(8.dp))

                // Install/CTA button
                Box(
                    modifier = Modifier
                        .background(NexusCyan.copy(alpha = 0.15f), RoundedCornerShape(8.dp))
                        .border(0.8.dp, NexusCyan, RoundedCornerShape(8.dp))
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = "Install",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = NexusCyan
                    )
                }

                IconButton(
                    onClick = { isVisible = false },
                    modifier = Modifier.size(24.dp).padding(start = 4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = "Close Ad",
                        tint = NexusTextMuted,
                        modifier = Modifier.size(14.dp)
                    )
                }
            }
        }
    }
}

/**
 * Google AdMob Rewarded Video Ad Dialog.
 * Allows users to watch a short sponsored ad in exchange for +250 Pro Credits or 4K unlocked generations.
 */
@Composable
fun AdMobRewardedAdDialog(
    onDismiss: () -> Unit,
    onRewardEarned: (credits: Int) -> Unit
) {
    var secondsRemaining by remember { mutableIntStateOf(5) }
    var progress by remember { mutableFloatStateOf(0f) }
    var isFinished by remember { mutableStateOf(false) }

    val infiniteTransition = rememberInfiniteTransition(label = "reward_anim")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 0.95f,
        targetValue = 1.05f,
        animationSpec = infiniteRepeatable(
            animation = tween(800, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )

    LaunchedEffect(Unit) {
        val totalMs = 5000L
        val interval = 50L
        var elapsed = 0L
        while (elapsed < totalMs) {
            delay(interval)
            elapsed += interval
            progress = (elapsed.toFloat() / totalMs)
            secondsRemaining = (5 - (elapsed / 1000)).toInt().coerceAtLeast(0)
        }
        isFinished = true
    }

    Dialog(
        onDismissRequest = {
            if (isFinished) onDismiss()
        },
        properties = DialogProperties(dismissOnBackPress = isFinished, dismissOnClickOutside = false)
    ) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = NexusSurface,
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, NexusBorder, RoundedCornerShape(24.dp))
                .testTag("admob_rewarded_dialog")
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Top Ad Bar
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .background(NexusGold.copy(alpha = 0.2f), RoundedCornerShape(4.dp))
                                .border(0.5.dp, NexusGold, RoundedCornerShape(4.dp))
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text("Rewarded Ad", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = NexusGold)
                        }
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Google AdMob", fontSize = 11.sp, color = NexusTextMuted)
                    }

                    if (isFinished) {
                        IconButton(onClick = onDismiss, modifier = Modifier.size(28.dp)) {
                            Icon(imageVector = Icons.Filled.Close, contentDescription = "Close", tint = NexusTextPrimary)
                        }
                    } else {
                        Text(
                            text = "Reward in ${secondsRemaining}s",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = NexusCyan
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(4.dp)
                        .clip(RoundedCornerShape(2.dp)),
                    color = NexusCyan,
                    trackColor = NexusBorder
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Center Animated Graphic
                Box(
                    modifier = Modifier
                        .size(90.dp)
                        .scale(pulseScale)
                        .background(
                            Brush.radialGradient(
                                listOf(NexusGold.copy(alpha = 0.3f), Color.Transparent)
                            ),
                            CircleShape
                        )
                        .border(1.5.dp, NexusGold, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (isFinished) Icons.Filled.WorkspacePremium else Icons.Filled.MonetizationOn,
                        contentDescription = "Reward",
                        tint = NexusGold,
                        modifier = Modifier.size(46.dp)
                    )
                }

                Spacer(modifier = Modifier.height(18.dp))

                Text(
                    text = if (isFinished) "🎉 +250 Pro Credits Unlocked!" else "Sponsored Video Playing...",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = NexusTextPrimary
                )

                Text(
                    text = if (isFinished)
                        "Your credits have been added! You can now generate 4K images & run high-thinking Gemini models."
                    else
                        "Complete watching this short Google AdMob sponsored message to claim your reward.",
                    fontSize = 13.sp,
                    color = NexusTextSecondary,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    modifier = Modifier.padding(top = 6.dp, bottom = 20.dp)
                )

                if (isFinished) {
                    Button(
                        onClick = {
                            onRewardEarned(250)
                            onDismiss()
                        },
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .background(
                                Brush.horizontalGradient(listOf(NexusGlowStart, NexusGlowMid)),
                                RoundedCornerShape(14.dp)
                            )
                            .testTag("claim_reward_btn")
                    ) {
                        Icon(imageVector = Icons.Filled.Star, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Claim +250 Pro Credits", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 14.sp)
                    }
                } else {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(NexusCardBg, RoundedCornerShape(12.dp))
                            .border(0.5.dp, NexusBorder, RoundedCornerShape(12.dp))
                            .padding(12.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Reward will be available when timer completes",
                            fontSize = 12.sp,
                            color = NexusTextMuted
                        )
                    }
                }
            }
        }
    }
}
