package com.example.ui.screens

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
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.ChatBubble
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.AppScreen
import com.example.ui.NexusViewModel
import com.example.ui.components.AdMobBannerCard
import com.example.ui.components.NexusPillChip
import com.example.ui.theme.NexusBackground
import com.example.ui.theme.NexusBlue
import com.example.ui.theme.NexusBorder
import com.example.ui.theme.NexusCardBg
import com.example.ui.theme.NexusCyan
import com.example.ui.theme.NexusEmerald
import com.example.ui.theme.NexusGold
import com.example.ui.theme.NexusGlowMid
import com.example.ui.theme.NexusGlowStart
import com.example.ui.theme.NexusPink
import com.example.ui.theme.NexusPurple
import com.example.ui.theme.NexusSurface
import com.example.ui.theme.NexusTextMuted
import com.example.ui.theme.NexusTextPrimary
import com.example.ui.theme.NexusTextSecondary

@Composable
fun HomeScreen(
    viewModel: NexusViewModel,
    modifier: Modifier = Modifier
) {
    val userName by viewModel.userName.collectAsState()
    val userEmail by viewModel.userEmail.collectAsState()
    val userCredits by viewModel.userCredits.collectAsState()
    val selectedCategory by viewModel.selectedHomeCategory.collectAsState()
    val scrollState = rememberScrollState()

    var showNameEditDialog by remember { mutableStateOf(false) }
    var tempName by remember { mutableStateOf(userName) }

    // Pulsing subtle glow animation
    val infiniteTransition = rememberInfiniteTransition(label = "home_glow")
    val glowAlpha by infiniteTransition.animateFloat(
        initialValue = 0.4f,
        targetValue = 0.9f,
        animationSpec = infiniteRepeatable(
            animation = tween(1800, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glowAlpha"
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(NexusBackground)
            .statusBarsPadding()
            .verticalScroll(scrollState)
            .padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        // Top Header: Dynamic User Greeting & Profile Edit trigger
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .clickable {
                        tempName = userName
                        showNameEditDialog = true
                    }
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "Hello, $userName 👋",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = NexusTextPrimary
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(
                        imageVector = Icons.Filled.Edit,
                        contentDescription = "Edit Name",
                        tint = NexusTextMuted,
                        modifier = Modifier.size(16.dp)
                    )
                }
                Text(
                    text = "What would you like to create today?",
                    fontSize = 13.sp,
                    color = NexusTextSecondary,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }

            // Credits & Avatar Row
            Row(verticalAlignment = Alignment.CenterVertically) {
                // Rewarded Ad Credits Pill
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(NexusGold.copy(alpha = 0.15f))
                        .border(1.dp, NexusGold.copy(alpha = 0.6f), RoundedCornerShape(20.dp))
                        .clickable { viewModel.openRewardedAd() }
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                        .testTag("rewarded_ad_trigger_btn")
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Filled.MonetizationOn,
                            contentDescription = null,
                            tint = NexusGold,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "$userCredits pts",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = NexusGold
                        )
                    }
                }

                Spacer(modifier = Modifier.width(8.dp))

                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.sweepGradient(listOf(NexusCyan, NexusPurple, NexusPink, NexusCyan))
                        )
                        .clickable { viewModel.navigateTo(AppScreen.PROFILE) }
                        .padding(2.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(CircleShape)
                            .background(NexusBackground),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = userName.take(1).uppercase(),
                            color = NexusCyan,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // AI Memory Hub Quick Action Banner
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(
                    Brush.horizontalGradient(
                        listOf(
                            NexusPurple.copy(alpha = 0.25f),
                            NexusCyan.copy(alpha = 0.2f)
                        )
                    )
                )
                .border(
                    1.dp,
                    Brush.horizontalGradient(listOf(NexusPurple.copy(alpha = glowAlpha), NexusCyan.copy(alpha = glowAlpha))),
                    RoundedCornerShape(16.dp)
                )
                .clickable { viewModel.openMemoryManager() }
                .padding(14.dp)
                .testTag("memory_hub_banner")
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .background(NexusPurple.copy(alpha = 0.3f), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Psychology,
                            contentDescription = "Memory Hub",
                            tint = NexusCyan,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "AI Long-Term Memory",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = NexusTextPrimary
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Box(
                                modifier = Modifier
                                    .background(NexusEmerald.copy(alpha = 0.2f), RoundedCornerShape(4.dp))
                                    .padding(horizontal = 4.dp, vertical = 1.dp)
                            ) {
                                Text("Synced", fontSize = 9.sp, color = NexusEmerald, fontWeight = FontWeight.Bold)
                            }
                        }
                        Text(
                            text = "NEXUS AI retains your facts & preferences across sessions",
                            fontSize = 11.sp,
                            color = NexusTextSecondary
                        )
                    }
                }
                Icon(
                    imageVector = Icons.Filled.ChevronRight,
                    contentDescription = null,
                    tint = NexusCyan,
                    modifier = Modifier.size(20.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Search Bar with Voice Input
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(NexusSurface)
                .border(1.dp, NexusBorder, RoundedCornerShape(16.dp))
                .clickable { viewModel.navigateTo(AppScreen.CHAT) }
                .padding(horizontal = 16.dp, vertical = 13.dp)
                .testTag("home_search_bar")
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Filled.Search,
                        contentDescription = "Search",
                        tint = NexusTextMuted,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "Ask anything, brainstorm, solve...",
                        fontSize = 14.sp,
                        color = NexusTextMuted
                    )
                }

                IconButton(
                    onClick = { viewModel.navigateTo(AppScreen.VOICE) },
                    modifier = Modifier.size(32.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Mic,
                        contentDescription = "Voice Mode",
                        tint = NexusCyan,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Category Filter Chips
        val categories = listOf("All", "Work", "Study", "Life", "Create")
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            categories.forEach { category ->
                NexusPillChip(
                    text = category,
                    isSelected = selectedCategory == category,
                    onClick = { viewModel.setHomeCategory(category) }
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Quick Action 2x3 Grid
        Text(
            text = "Quick Actions",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = NexusTextPrimary
        )

        Spacer(modifier = Modifier.height(12.dp))

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                QuickActionCard(
                    title = "AI Chat",
                    subtitle = "Gemini 3.5 & Pro",
                    icon = Icons.Filled.ChatBubble,
                    glowColor = NexusCyan,
                    modifier = Modifier.weight(1f),
                    testTag = "quick_chat_card",
                    onClick = { viewModel.navigateTo(AppScreen.CHAT) }
                )

                QuickActionCard(
                    title = "AI Vision",
                    subtitle = "Multimodal Eye",
                    icon = Icons.Filled.Visibility,
                    glowColor = NexusPurple,
                    modifier = Modifier.weight(1f),
                    testTag = "quick_vision_card",
                    onClick = { viewModel.navigateTo(AppScreen.VISION) }
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                QuickActionCard(
                    title = "AI Writer",
                    subtitle = "Pro Copy & Posts",
                    icon = Icons.Filled.Create,
                    glowColor = NexusPink,
                    modifier = Modifier.weight(1f),
                    testTag = "quick_writer_card",
                    onClick = { viewModel.navigateTo(AppScreen.WRITER) }
                )

                QuickActionCard(
                    title = "AI Tools",
                    subtitle = "11+ Super Tools",
                    icon = Icons.Filled.GridView,
                    glowColor = NexusEmerald,
                    modifier = Modifier.weight(1f),
                    testTag = "quick_tools_card",
                    onClick = { viewModel.navigateTo(AppScreen.TOOLS) }
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                QuickActionCard(
                    title = "AI Images",
                    subtitle = "4K Art & Veo Video",
                    icon = Icons.Filled.Image,
                    glowColor = NexusGold,
                    modifier = Modifier.weight(1f),
                    testTag = "quick_images_card",
                    onClick = { viewModel.navigateTo(AppScreen.IMAGE_GEN) }
                )

                QuickActionCard(
                    title = "Voice Mode",
                    subtitle = "Live Speech & Audio",
                    icon = Icons.Filled.GraphicEq,
                    glowColor = NexusBlue,
                    modifier = Modifier.weight(1f),
                    testTag = "quick_voice_card",
                    onClick = { viewModel.navigateTo(AppScreen.VOICE) }
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Google AdMob Banner
        AdMobBannerCard(
            modifier = Modifier.fillMaxWidth(),
            onAdClicked = { viewModel.openRewardedAd() }
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Recent Activity Section
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Recent Activity",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = NexusTextPrimary
            )

            Text(
                text = "View all",
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = NexusCyan,
                modifier = Modifier.clickable { viewModel.navigateTo(AppScreen.NOTES) }
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Recent Activity Cards
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            RecentActivityItem(
                title = "Quantum Computing Exploration",
                snippet = "Superposition, Qubits & parallel quantum circuits explained with Gemini 3.5",
                timestamp = "2 hours ago",
                icon = Icons.Filled.ChatBubble,
                iconTint = NexusCyan,
                onClick = { viewModel.navigateTo(AppScreen.CHAT) }
            )

            RecentActivityItem(
                title = "5-Day Hypertrophy Workout Plan",
                snippet = "Upper & lower body muscle building split formatted and saved in Memory",
                timestamp = "Yesterday",
                icon = Icons.Filled.Create,
                iconTint = NexusPurple,
                onClick = { viewModel.navigateTo(AppScreen.NOTES) }
            )

            RecentActivityItem(
                title = "Cyberpunk Neo-Tokyo Art (4K)",
                snippet = "Rendered volumetric holographic city using Gemini Generative Studio",
                timestamp = "3 days ago",
                icon = Icons.Filled.Image,
                iconTint = NexusGold,
                onClick = { viewModel.navigateTo(AppScreen.IMAGE_GEN) }
            )
        }

        Spacer(modifier = Modifier.height(30.dp))
    }

    // Name Edit Dialog
    if (showNameEditDialog) {
        AlertDialog(
            onDismissRequest = { showNameEditDialog = false },
            title = {
                Text(text = "Edit User Name", fontWeight = FontWeight.Bold, color = NexusTextPrimary)
            },
            text = {
                Column {
                    Text(
                        text = "Customize your name across NEXUS AI 2.0 and cloud memories:",
                        fontSize = 13.sp,
                        color = NexusTextSecondary
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedTextField(
                        value = tempName,
                        onValueChange = { tempName = it },
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = NexusCyan,
                            unfocusedBorderColor = NexusBorder,
                            focusedTextColor = NexusTextPrimary,
                            unfocusedTextColor = NexusTextPrimary,
                            focusedContainerColor = NexusCardBg,
                            unfocusedContainerColor = NexusCardBg
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.updateProfile(tempName, userEmail)
                        showNameEditDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = NexusCyan),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text("Save", color = Color.Black, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                Button(
                    onClick = { showNameEditDialog = false },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent)
                ) {
                    Text("Cancel", color = NexusTextMuted)
                }
            },
            containerColor = NexusSurface,
            shape = RoundedCornerShape(20.dp)
        )
    }
}

@Composable
fun QuickActionCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    glowColor: Color,
    modifier: Modifier = Modifier,
    testTag: String,
    onClick: () -> Unit
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .background(NexusCardBg)
            .border(1.dp, NexusBorder, RoundedCornerShape(18.dp))
            .clickable { onClick() }
            .padding(16.dp)
            .testTag(testTag)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(glowColor.copy(alpha = 0.15f))
                    .border(1.dp, glowColor.copy(alpha = 0.4f), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = glowColor,
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = title,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = NexusTextPrimary
            )

            Text(
                text = subtitle,
                fontSize = 11.sp,
                color = NexusTextSecondary,
                modifier = Modifier.padding(top = 2.dp)
            )
        }
    }
}

@Composable
fun RecentActivityItem(
    title: String,
    snippet: String,
    timestamp: String,
    icon: ImageVector,
    iconTint: Color,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(NexusSurface)
            .border(0.8.dp, NexusBorder, RoundedCornerShape(14.dp))
            .clickable { onClick() }
            .padding(14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(iconTint.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconTint,
                    modifier = Modifier.size(18.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = title,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = NexusTextPrimary,
                        maxLines = 1
                    )
                    Text(
                        text = timestamp,
                        fontSize = 10.sp,
                        color = NexusTextMuted
                    )
                }

                Text(
                    text = snippet,
                    fontSize = 11.sp,
                    color = NexusTextSecondary,
                    maxLines = 1,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }
        }
    }
}
