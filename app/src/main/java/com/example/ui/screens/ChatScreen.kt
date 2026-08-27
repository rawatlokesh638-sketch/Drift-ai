package com.example.ui.screens

import android.graphics.Bitmap
import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.ChatMessageEntity
import com.example.ui.AppScreen
import com.example.ui.NexusViewModel
import com.example.ui.components.NexusGlowLogo
import com.example.ui.theme.NexusBackground
import com.example.ui.theme.NexusBlue
import com.example.ui.theme.NexusBorder
import com.example.ui.theme.NexusBorderGlow
import com.example.ui.theme.NexusCardBg
import com.example.ui.theme.NexusCyan
import com.example.ui.theme.NexusEmerald
import com.example.ui.theme.NexusGlowMid
import com.example.ui.theme.NexusGlowStart
import com.example.ui.theme.NexusPink
import com.example.ui.theme.NexusPurple
import com.example.ui.theme.NexusPurpleDark
import com.example.ui.theme.NexusPurpleLight
import com.example.ui.theme.NexusSurface
import com.example.ui.theme.NexusTextMuted
import com.example.ui.theme.NexusTextPrimary
import com.example.ui.theme.NexusTextSecondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatScreen(
    viewModel: NexusViewModel,
    modifier: Modifier = Modifier
) {
    val messages by viewModel.chatMessages.collectAsState()
    val isLoading by viewModel.isChatLoading.collectAsState()
    val inputText by viewModel.chatInputText.collectAsState()
    val selectedModel by viewModel.selectedModel.collectAsState()
    val isHighThinking by viewModel.isHighThinking.collectAsState()
    val isSearchGrounded by viewModel.isSearchGrounded.collectAsState()
    val isMapsGrounded by viewModel.isMapsGrounded.collectAsState()
    val clipboardManager = LocalClipboardManager.current

    val listState = rememberLazyListState()
    var showModelMenu by remember { mutableStateOf(false) }

    LaunchedEffect(messages.size, isLoading) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.size - 1)
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(NexusBackground)
            .statusBarsPadding()
    ) {
        // Chat Header Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(NexusSurface)
                .border(width = 0.5.dp, color = NexusBorder)
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.clickable { showModelMenu = true }
            ) {
                Box(contentAlignment = Alignment.Center) {
                    NexusGlowLogo(size = 36)
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .align(Alignment.BottomEnd)
                            .background(NexusEmerald, CircleShape)
                            .border(1.5.dp, NexusBackground, CircleShape)
                    )
                }

                Spacer(modifier = Modifier.width(10.dp))

                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "NEXUS AI 2.0",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = NexusTextPrimary
                        )
                        Icon(
                            imageVector = Icons.Filled.AutoAwesome,
                            contentDescription = null,
                            tint = NexusCyan,
                            modifier = Modifier
                                .size(14.dp)
                                .padding(start = 4.dp)
                        )
                    }
                    Text(
                        text = when {
                            isHighThinking -> "Thinking Mode (High)"
                            isSearchGrounded -> "Google Search Grounded"
                            isMapsGrounded -> "Google Maps Grounded"
                            selectedModel.contains("lite") -> "Gemini 3.1 Flash Lite"
                            selectedModel.contains("pro") -> "Gemini 3.1 Pro"
                            else -> "Gemini 3.5 Flash"
                        },
                        fontSize = 11.sp,
                        color = NexusCyan
                    )
                }

                // Model Selector Dropdown
                DropdownMenu(
                    expanded = showModelMenu,
                    onDismissRequest = { showModelMenu = false },
                    modifier = Modifier.background(NexusCardBg)
                ) {
                    DropdownMenuItem(
                        text = { Text("Gemini 3.5 Flash (Default)", color = NexusTextPrimary) },
                        onClick = {
                            viewModel.setSelectedModel("gemini-3.5-flash")
                            showModelMenu = false
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("Gemini 3.1 Pro (Advanced)", color = NexusTextPrimary) },
                        onClick = {
                            viewModel.setSelectedModel("gemini-3.1-pro-preview")
                            showModelMenu = false
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("Gemini 3.1 Flash Lite (Fastest)", color = NexusTextPrimary) },
                        onClick = {
                            viewModel.setSelectedModel("gemini-3.1-flash-lite-preview")
                            showModelMenu = false
                        }
                    )
                }
            }

            // Header Action Buttons (Memory, Thinking, Search, Maps, Clear)
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                    onClick = { viewModel.openMemoryManager() },
                    modifier = Modifier.size(34.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Psychology,
                        contentDescription = "AI Memory Hub",
                        tint = NexusCyan
                    )
                }

                IconButton(
                    onClick = { viewModel.toggleHighThinking() },
                    modifier = Modifier.size(34.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.AutoAwesome,
                        contentDescription = "Thinking Mode",
                        tint = if (isHighThinking) NexusPurpleLight else NexusTextMuted
                    )
                }

                IconButton(
                    onClick = { viewModel.toggleSearchGrounded() },
                    modifier = Modifier.size(36.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Search,
                        contentDescription = "Search Grounding",
                        tint = if (isSearchGrounded) NexusCyan else NexusTextMuted
                    )
                }

                IconButton(
                    onClick = { viewModel.toggleMapsGrounded() },
                    modifier = Modifier.size(36.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.LocationOn,
                        contentDescription = "Maps Grounding",
                        tint = if (isMapsGrounded) NexusEmerald else NexusTextMuted
                    )
                }

                IconButton(
                    onClick = { viewModel.clearChat() },
                    modifier = Modifier.size(36.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Delete,
                        contentDescription = "Clear Chat",
                        tint = NexusTextMuted
                    )
                }
            }
        }

        // Chat Message Thread
        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // If empty, show welcome banner
            if (messages.isEmpty()) {
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 40.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        NexusGlowLogo(size = 80)
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "Welcome to NEXUS Chat",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = NexusTextPrimary
                        )
                        Text(
                            text = "Ask questions, analyze concepts, run code, or explore ideas with Gemini 3.5 & Pro.",
                            fontSize = 13.sp,
                            color = NexusTextSecondary,
                            modifier = Modifier.padding(horizontal = 24.dp, vertical = 6.dp)
                        )
                    }
                }
            }

            items(messages) { message ->
                ChatBubble(
                    message = message,
                    onCopy = {
                        clipboardManager.setText(AnnotatedString(message.message))
                    },
                    onSpeak = {
                        viewModel.sendChatMessage("Speak aloud: ${message.message}")
                    }
                )
            }

            if (isLoading) {
                item {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .background(NexusCardBg, RoundedCornerShape(16.dp))
                            .border(1.dp, NexusBorder, RoundedCornerShape(16.dp))
                            .padding(horizontal = 16.dp, vertical = 12.dp)
                    ) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(18.dp),
                            strokeWidth = 2.dp,
                            color = NexusCyan
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = if (isHighThinking) "NEXUS Thinking deeply..." else "NEXUS is generating response...",
                            fontSize = 13.sp,
                            color = NexusTextSecondary
                        )
                    }
                }
            }
        }

        // Quick Suggestion Chips
        val suggestions = listOf("Explain more", "Examples", "Use in real life", "Summarize in 3 bullets", "Generate Code")
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            suggestions.forEach { suggestion ->
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(16.dp))
                        .background(NexusCardBg)
                        .border(1.dp, NexusBorder, RoundedCornerShape(16.dp))
                        .clickable { viewModel.sendChatMessage(suggestion) }
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = suggestion,
                        fontSize = 12.sp,
                        color = NexusTextSecondary
                    )
                }
            }
        }

        // Bottom Input Row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(NexusSurface)
                .border(width = 0.5.dp, color = NexusBorder)
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = inputText,
                onValueChange = { viewModel.setChatInput(it) },
                placeholder = { Text("Ask anything...", color = NexusTextMuted, fontSize = 14.sp) },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = NexusCyan,
                    unfocusedBorderColor = NexusBorder,
                    cursorColor = NexusCyan,
                    focusedContainerColor = NexusCardBg,
                    unfocusedContainerColor = NexusCardBg,
                    focusedTextColor = NexusTextPrimary,
                    unfocusedTextColor = NexusTextPrimary
                ),
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier
                    .weight(1f)
                    .testTag("chat_text_input")
            )

            Spacer(modifier = Modifier.width(8.dp))

            // Mic action for Voice Mode
            IconButton(
                onClick = { viewModel.navigateTo(AppScreen.VOICE) },
                modifier = Modifier
                    .size(44.dp)
                    .background(NexusCardBg, CircleShape)
                    .border(1.dp, NexusBorder, CircleShape)
            ) {
                Icon(
                    imageVector = Icons.Filled.Mic,
                    contentDescription = "Voice Input",
                    tint = NexusCyan,
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.width(6.dp))

            // Send Button
            IconButton(
                onClick = { viewModel.sendChatMessage() },
                modifier = Modifier
                    .size(44.dp)
                    .background(
                        Brush.linearGradient(listOf(NexusGlowStart, NexusGlowMid)),
                        shape = CircleShape
                    )
                    .testTag("chat_send_button")
            ) {
                Icon(
                    imageVector = Icons.Filled.Send,
                    contentDescription = "Send",
                    tint = Color.White,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

@Composable
private fun ChatBubble(
    message: ChatMessageEntity,
    onCopy: () -> Unit,
    onSpeak: () -> Unit
) {
    val isUser = message.sender == "user"

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = if (isUser) Alignment.End else Alignment.Start
    ) {
        // Thinking Process Accordion (if present)
        if (!message.thinkingText.isNullOrBlank()) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .padding(bottom = 6.dp)
                    .background(NexusPurple.copy(alpha = 0.15f), RoundedCornerShape(12.dp))
                    .border(1.dp, NexusPurple.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
                    .padding(horizontal = 10.dp, vertical = 6.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.Psychology,
                    contentDescription = null,
                    tint = NexusPurpleLight,
                    modifier = Modifier.size(16.dp)
                )
                Text(
                    text = "Thinking Process (High Depth)",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = NexusPurpleLight,
                    modifier = Modifier.padding(start = 6.dp)
                )
            }
        }

        Box(
            modifier = Modifier
                .clip(
                    RoundedCornerShape(
                        topStart = 18.dp,
                        topEnd = 18.dp,
                        bottomStart = if (isUser) 18.dp else 4.dp,
                        bottomEnd = if (isUser) 4.dp else 18.dp
                    )
                )
                .background(
                    if (isUser) {
                        Brush.horizontalGradient(listOf(NexusPurpleDark, NexusPurple))
                    } else {
                        Brush.horizontalGradient(listOf(NexusCardBg, NexusCardBg))
                    }
                )
                .border(
                    width = 1.dp,
                    color = if (isUser) NexusPurpleLight.copy(alpha = 0.5f) else NexusBorder,
                    shape = RoundedCornerShape(18.dp)
                )
                .padding(14.dp)
        ) {
            Column {
                Text(
                    text = message.message,
                    color = NexusTextPrimary,
                    fontSize = 14.sp,
                    lineHeight = 20.sp
                )

                // Assistant message quick actions: Audio TTS & Copy
                if (!isUser) {
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.End,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        IconButton(
                            onClick = onSpeak,
                            modifier = Modifier.size(28.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.VolumeUp,
                                contentDescription = "Listen with TTS",
                                tint = NexusCyan,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                        IconButton(
                            onClick = onCopy,
                            modifier = Modifier.size(28.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.ContentCopy,
                                contentDescription = "Copy Text",
                                tint = NexusTextMuted,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
