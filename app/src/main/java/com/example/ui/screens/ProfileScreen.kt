package com.example.ui.screens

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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.NexusViewModel
import com.example.ui.components.AdMobBannerCard
import com.example.ui.components.NexusGlowLogo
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
fun ProfileScreen(
    viewModel: NexusViewModel,
    modifier: Modifier = Modifier
) {
    val userName by viewModel.userName.collectAsState()
    val userEmail by viewModel.userEmail.collectAsState()
    val userCredits by viewModel.userCredits.collectAsState()
    val selectedVoice by viewModel.selectedVoice.collectAsState()
    val isHighThinking by viewModel.isHighThinking.collectAsState()
    var showDialogInfo by remember { mutableStateOf<String?>(null) }
    var showEditProfileDialog by remember { mutableStateOf(false) }
    var tempName by remember { mutableStateOf(userName) }
    var tempEmail by remember { mutableStateOf(userEmail) }
    val scrollState = rememberScrollState()

    val voices = listOf("Kore", "Puck", "Fenrir", "Aoede", "Zephyr")

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(NexusBackground)
            .statusBarsPadding()
            .verticalScroll(scrollState)
            .padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        // Top Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Profile & Settings",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = NexusTextPrimary
            )

            // Firestore Sync Status
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .background(NexusEmerald.copy(alpha = 0.15f), RoundedCornerShape(12.dp))
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Icon(imageVector = Icons.Filled.CloudDone, contentDescription = null, tint = NexusEmerald, modifier = Modifier.size(12.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("Cloud Synced", fontSize = 11.sp, color = NexusEmerald, fontWeight = FontWeight.SemiBold)
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Account Profile Card
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(
                    Brush.verticalGradient(listOf(NexusSurface, NexusCardBg))
                )
                .border(1.dp, NexusBorder, RoundedCornerShape(20.dp))
                .padding(18.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Avatar with glowing gradient ring
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.sweepGradient(listOf(NexusCyan, NexusPurple, NexusPink, NexusCyan))
                        )
                        .padding(2.5.dp)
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
                            fontSize = 26.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = userName,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = NexusTextPrimary
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        IconButton(
                            onClick = {
                                tempName = userName
                                tempEmail = userEmail
                                showEditProfileDialog = true
                            },
                            modifier = Modifier.size(24.dp)
                        ) {
                            Icon(imageVector = Icons.Filled.Edit, contentDescription = "Edit Profile", tint = NexusCyan, modifier = Modifier.size(14.dp))
                        }
                    }

                    Text(
                        text = userEmail,
                        fontSize = 12.sp,
                        color = NexusTextSecondary
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    // Pro Badge & Credits
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .background(
                                    Brush.horizontalGradient(listOf(NexusGold, Color(0xFFFF8800))),
                                    RoundedCornerShape(8.dp)
                                )
                                .padding(horizontal = 8.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = "NEXUS PRO",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.Black
                            )
                        }

                        Box(
                            modifier = Modifier
                                .background(NexusGold.copy(alpha = 0.15f), RoundedCornerShape(8.dp))
                                .border(0.5.dp, NexusGold, RoundedCornerShape(8.dp))
                                .clickable { viewModel.openRewardedAd() }
                                .padding(horizontal = 8.dp, vertical = 2.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(imageVector = Icons.Filled.MonetizationOn, contentDescription = null, tint = NexusGold, modifier = Modifier.size(11.dp))
                                Spacer(modifier = Modifier.width(3.dp))
                                Text(
                                    text = "$userCredits pts",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = NexusGold
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // AdMob Rewarded Ad Promotion Card
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(
                    Brush.horizontalGradient(
                        listOf(NexusGold.copy(alpha = 0.2f), NexusPurple.copy(alpha = 0.2f))
                    )
                )
                .border(1.dp, NexusGold.copy(alpha = 0.6f), RoundedCornerShape(16.dp))
                .clickable { viewModel.openRewardedAd() }
                .padding(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .background(NexusGold.copy(alpha = 0.25f), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(imageVector = Icons.Filled.Star, contentDescription = null, tint = NexusGold, modifier = Modifier.size(20.dp))
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text("Get Free Pro Credits", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = NexusTextPrimary)
                        Text("Watch short AdMob video for +250 credits", fontSize = 11.sp, color = NexusTextSecondary)
                    }
                }
                Box(
                    modifier = Modifier
                        .background(NexusGold, RoundedCornerShape(8.dp))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text("+250", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // AI Long-Term Memory Hub Entry
        Text(
            text = "AI Intelligence & Memory",
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            color = NexusTextSecondary
        )
        Spacer(modifier = Modifier.height(8.dp))

        SettingsClickableItem(
            icon = Icons.Filled.Psychology,
            iconTint = NexusCyan,
            title = "AI Long-Term Core Memory",
            subtitle = "Manage personal facts & preferences remembered by NEXUS",
            onClick = { viewModel.openMemoryManager() }
        )

        Spacer(modifier = Modifier.height(18.dp))

        // AI Engine & Voice Preferences
        Text(
            text = "Voice & Reasoning Engine",
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            color = NexusTextSecondary
        )
        Spacer(modifier = Modifier.height(8.dp))

        // High Thinking Toggle
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .background(NexusCardBg)
                .border(0.8.dp, NexusBorder, RoundedCornerShape(14.dp))
                .padding(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = "High Thinking Mode (Reasoning)", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = NexusTextPrimary)
                    Text(text = "Engages deep multi-step logic & mathematical proofs with Gemini 3.1 Pro", fontSize = 11.sp, color = NexusTextSecondary)
                }
                Switch(
                    checked = isHighThinking,
                    onCheckedChange = { viewModel.toggleHighThinking() },
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = Color.White,
                        checkedTrackColor = NexusCyan,
                        uncheckedThumbColor = NexusTextMuted,
                        uncheckedTrackColor = NexusBackground
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Voice Selector
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .background(NexusCardBg)
                .border(0.8.dp, NexusBorder, RoundedCornerShape(14.dp))
                .padding(14.dp)
        ) {
            Column {
                Text(text = "Synthesized Voice ($selectedVoice)", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = NexusTextPrimary)
                Text(text = "Multimodal Gemini TTS neural voice model", fontSize = 11.sp, color = NexusTextSecondary)
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    voices.forEach { voice ->
                        val isSelected = selectedVoice == voice
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (isSelected) NexusCyan.copy(alpha = 0.2f) else NexusBackground)
                                .border(0.8.dp, if (isSelected) NexusCyan else NexusBorder, RoundedCornerShape(8.dp))
                                .clickable { viewModel.setSelectedVoice(voice) }
                                .padding(vertical = 6.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = voice,
                                fontSize = 11.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                color = if (isSelected) NexusCyan else NexusTextSecondary
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // App & Info
        Text(
            text = "System & Security",
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            color = NexusTextSecondary
        )
        Spacer(modifier = Modifier.height(8.dp))

        SettingsClickableItem(
            icon = Icons.Filled.Lock,
            iconTint = NexusPurple,
            title = "Privacy & Encryption",
            subtitle = "On-device biometric encryption and Firestore security rules",
            onClick = { showDialogInfo = "Privacy: All personal data and memories are protected with end-to-end cloud encryption." }
        )

        Spacer(modifier = Modifier.height(10.dp))

        SettingsClickableItem(
            icon = Icons.Filled.Info,
            iconTint = NexusBlue,
            title = "About NEXUS AI 2.0",
            subtitle = "Version 2.0.0 • Powered by Google Gemini 3.5 & Firebase",
            onClick = { showDialogInfo = "NEXUS AI 2.0\nBeyond Answers. Beyond Imagination.\n\nFeaturing multi-turn reasoning, voice synthesis, image generation, and Firestore synchronization." }
        )

        Spacer(modifier = Modifier.height(16.dp))

        AdMobBannerCard(
            modifier = Modifier.fillMaxWidth(),
            onAdClicked = { viewModel.openRewardedAd() }
        )

        Spacer(modifier = Modifier.height(60.dp))
    }

    // Edit Profile Dialog
    if (showEditProfileDialog) {
        AlertDialog(
            onDismissRequest = { showEditProfileDialog = false },
            title = {
                Text(text = "Edit Profile", fontWeight = FontWeight.Bold, color = NexusTextPrimary)
            },
            text = {
                Column {
                    Text(text = "Update your profile across NEXUS AI and synced devices:", fontSize = 13.sp, color = NexusTextSecondary)
                    Spacer(modifier = Modifier.height(12.dp))

                    Text(text = "User Name", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = NexusTextPrimary)
                    Spacer(modifier = Modifier.height(4.dp))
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
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(text = "Email Address", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = NexusTextPrimary)
                    Spacer(modifier = Modifier.height(4.dp))
                    OutlinedTextField(
                        value = tempEmail,
                        onValueChange = { tempEmail = it },
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = NexusCyan,
                            unfocusedBorderColor = NexusBorder,
                            focusedTextColor = NexusTextPrimary,
                            unfocusedTextColor = NexusTextPrimary,
                            focusedContainerColor = NexusCardBg,
                            unfocusedContainerColor = NexusCardBg
                        ),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.updateProfile(tempName, tempEmail)
                        showEditProfileDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = NexusCyan),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text("Save Changes", color = Color.Black, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                Button(
                    onClick = { showEditProfileDialog = false },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent)
                ) {
                    Text("Cancel", color = NexusTextMuted)
                }
            },
            containerColor = NexusSurface,
            shape = RoundedCornerShape(20.dp)
        )
    }

    // Info Alert Dialog
    if (showDialogInfo != null) {
        AlertDialog(
            onDismissRequest = { showDialogInfo = null },
            title = {
                Text(text = "Information", fontWeight = FontWeight.Bold, color = NexusTextPrimary)
            },
            text = {
                Text(text = showDialogInfo ?: "", fontSize = 13.sp, color = NexusTextSecondary, lineHeight = 18.sp)
            },
            confirmButton = {
                Button(
                    onClick = { showDialogInfo = null },
                    colors = ButtonDefaults.buttonColors(containerColor = NexusCyan),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text("Got it", color = Color.Black, fontWeight = FontWeight.Bold)
                }
            },
            containerColor = NexusSurface,
            shape = RoundedCornerShape(20.dp)
        )
    }
}

@Composable
fun SettingsClickableItem(
    icon: ImageVector,
    iconTint: Color,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(NexusCardBg)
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
                Text(
                    text = title,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = NexusTextPrimary
                )
                Text(
                    text = subtitle,
                    fontSize = 11.sp,
                    color = NexusTextSecondary,
                    modifier = Modifier.padding(top = 1.dp)
                )
            }

            Icon(
                imageVector = Icons.Filled.ChevronRight,
                contentDescription = null,
                tint = NexusTextMuted,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}
