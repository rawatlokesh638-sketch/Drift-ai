package com.example.ui.screens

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
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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
fun OnboardingScreen(
    onContinue: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(NexusBackground)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(24.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Meet",
                fontSize = 18.sp,
                color = NexusTextSecondary,
                fontWeight = FontWeight.Medium
            )

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "NEXUS ",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = NexusTextPrimary
                )
                Text(
                    text = "AI 2.0",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = NexusCyan
                )
            }

            Text(
                text = "The Next Evolution of AI Intelligence.",
                fontSize = 15.sp,
                color = NexusTextSecondary,
                modifier = Modifier.padding(top = 4.dp, bottom = 28.dp)
            )

            // 3 Key Feature Cards
            OnboardingFeatureCard(
                icon = Icons.Filled.ChatBubbleOutline,
                iconColor = NexusPurple,
                title = "Smarter Conversations",
                subtitle = "Context-aware, multimodal & human-like interactions."
            )

            Spacer(modifier = Modifier.height(16.dp))

            OnboardingFeatureCard(
                icon = Icons.Filled.Visibility,
                iconColor = NexusCyan,
                title = "See & Understand",
                subtitle = "Image, video, document understanding & visual reasoning."
            )

            Spacer(modifier = Modifier.height(16.dp))

            OnboardingFeatureCard(
                icon = Icons.Filled.Bolt,
                iconColor = NexusPink,
                title = "Do More For You",
                subtitle = "20+ tasks, research, image & music generation and automation."
            )
        }

        // Bottom Carousel Dots + Continue
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            // Pagination Dots
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(bottom = 24.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(NexusCyan, CircleShape)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(NexusBorder, CircleShape)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(NexusBorder, CircleShape)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(NexusBorder, CircleShape)
                )
            }

            Button(
                onClick = onContinue,
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .testTag("onboarding_continue_btn")
                    .background(
                        Brush.horizontalGradient(listOf(NexusGlowStart, NexusGlowMid, NexusCyan)),
                        shape = RoundedCornerShape(16.dp)
                    )
            ) {
                Text(
                    text = "Continue",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
    }
}

@Composable
private fun OnboardingFeatureCard(
    icon: ImageVector,
    iconColor: Color,
    title: String,
    subtitle: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(NexusCardBg, RoundedCornerShape(16.dp))
            .border(1.dp, NexusBorder, RoundedCornerShape(16.dp))
            .padding(18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .background(iconColor.copy(alpha = 0.15f), RoundedCornerShape(12.dp))
                .border(1.dp, iconColor.copy(alpha = 0.4f), RoundedCornerShape(12.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconColor,
                modifier = Modifier.size(24.dp)
            )
        }

        Spacer(modifier = Modifier.width(16.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = NexusTextPrimary
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = subtitle,
                fontSize = 13.sp,
                color = NexusTextSecondary,
                lineHeight = 18.sp
            )
        }
    }
}
