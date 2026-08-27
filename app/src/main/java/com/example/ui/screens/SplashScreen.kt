package com.example.ui.screens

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
import com.example.ui.components.NexusGlowLogo
import com.example.ui.theme.NexusBackground
import com.example.ui.theme.NexusBorder
import com.example.ui.theme.NexusCardBg
import com.example.ui.theme.NexusCyan
import com.example.ui.theme.NexusGlowMid
import com.example.ui.theme.NexusGlowStart
import com.example.ui.theme.NexusPurple
import com.example.ui.theme.NexusTextPrimary
import com.example.ui.theme.NexusTextSecondary

@Composable
fun SplashScreen(
    onGetStarted: () -> Unit,
    onExploreFeatures: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(NexusBackground)
    ) {
        // Background illustration
        Image(
            painter = painterResource(id = R.drawable.nexus_splash_bg),
            contentDescription = "Nexus Cosmic Background",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
            alpha = 0.55f
        )

        // Gradient overlay
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            NexusBackground.copy(alpha = 0.3f),
                            NexusBackground.copy(alpha = 0.75f),
                            NexusBackground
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
            Spacer(modifier = Modifier.height(20.dp))

            // Center Cosmic Logo & Titles
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                NexusGlowLogo(size = 120)

                Spacer(modifier = Modifier.height(28.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "NEXUS ",
                        fontSize = 32.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = NexusTextPrimary,
                        letterSpacing = 2.sp
                    )
                    Text(
                        text = "AI 2.0",
                        fontSize = 32.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = NexusCyan,
                        letterSpacing = 2.sp
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Beyond Answers. Beyond Imagination.",
                    fontSize = 16.sp,
                    color = NexusTextSecondary,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(32.dp))

                // Feature Highlights Pill Badges
                SplashFeatureBadge(
                    icon = Icons.Filled.AutoAwesome,
                    title = "Next-Gen AI Assistant"
                )
                Spacer(modifier = Modifier.height(10.dp))
                SplashFeatureBadge(
                    icon = Icons.Filled.Security,
                    title = "All-in-One Productivity Hub"
                )
                Spacer(modifier = Modifier.height(10.dp))
                SplashFeatureBadge(
                    icon = Icons.Filled.GraphicEq,
                    title = "Voice • Vision • Intelligence"
                )
            }

            // Bottom Actions
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Button(
                    onClick = onGetStarted,
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("splash_get_started_btn")
                        .background(
                            Brush.horizontalGradient(listOf(NexusGlowStart, NexusGlowMid, NexusCyan)),
                            shape = RoundedCornerShape(16.dp)
                        )
                ) {
                    Text(
                        text = "Get Started",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedButton(
                    onClick = onExploreFeatures,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("splash_explore_btn")
                        .border(1.dp, NexusBorder, RoundedCornerShape(16.dp)),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = NexusTextSecondary)
                ) {
                    Text(
                        text = "Explore Features",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium,
                        color = NexusTextSecondary
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun SplashFeatureBadge(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .background(NexusCardBg.copy(alpha = 0.8f), RoundedCornerShape(14.dp))
            .border(1.dp, NexusBorder, RoundedCornerShape(14.dp))
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = NexusCyan,
            modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.height(0.dp))
        Text(
            text = title,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            color = NexusTextPrimary,
            modifier = Modifier.padding(start = 12.dp)
        )
    }
}
