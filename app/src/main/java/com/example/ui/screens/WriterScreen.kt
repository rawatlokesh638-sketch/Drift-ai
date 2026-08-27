package com.example.ui.screens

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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LibraryBooks
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.AppScreen
import com.example.ui.NexusViewModel
import com.example.ui.components.NexusPillChip
import com.example.ui.theme.NexusBackground
import com.example.ui.theme.NexusBorder
import com.example.ui.theme.NexusCardBg
import com.example.ui.theme.NexusCyan
import com.example.ui.theme.NexusEmerald
import com.example.ui.theme.NexusGlowMid
import com.example.ui.theme.NexusGlowStart
import com.example.ui.theme.NexusPink
import com.example.ui.theme.NexusPurple
import com.example.ui.theme.NexusSurface
import com.example.ui.theme.NexusTextMuted
import com.example.ui.theme.NexusTextPrimary
import com.example.ui.theme.NexusTextSecondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WriterScreen(
    viewModel: NexusViewModel,
    modifier: Modifier = Modifier
) {
    val selectedCategory by viewModel.writerCategory.collectAsState()
    val promptText by viewModel.writerPrompt.collectAsState()
    val writerResult by viewModel.writerResult.collectAsState()
    val isGenerating by viewModel.isWriterGenerating.collectAsState()
    var selectedTemplate by remember { mutableStateOf("Blog Post") }
    val clipboardManager = LocalClipboardManager.current
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(NexusBackground)
            .statusBarsPadding()
    ) {
        // Top Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(NexusSurface)
                .border(0.5.dp, NexusBorder)
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = { viewModel.navigateTo(AppScreen.HOME) },
                modifier = Modifier.size(36.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = NexusTextPrimary
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Text(
                text = "AI Writer",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = NexusTextPrimary
            )
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(scrollState)
                .padding(horizontal = 20.dp, vertical = 16.dp)
        ) {
            Text(
                text = "What would you like to write?",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = NexusTextPrimary
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Categories
            val categories = listOf("All", "Blog", "Email", "Story", "Social Media")
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                categories.forEach { cat ->
                    NexusPillChip(
                        text = cat,
                        isSelected = selectedCategory == cat,
                        onClick = { viewModel.setWriterCategory(cat) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Template Cards
            WriterTemplateCard(
                icon = Icons.Filled.Description,
                title = "Blog Post",
                subtitle = "Write engaging, SEO-optimized blog posts.",
                isSelected = selectedTemplate == "Blog Post",
                onClick = { selectedTemplate = "Blog Post" }
            )

            Spacer(modifier = Modifier.height(10.dp))

            WriterTemplateCard(
                icon = Icons.Filled.Email,
                title = "Email",
                subtitle = "Write persuasive and professional emails.",
                isSelected = selectedTemplate == "Email",
                onClick = { selectedTemplate = "Email" }
            )

            Spacer(modifier = Modifier.height(10.dp))

            WriterTemplateCard(
                icon = Icons.Filled.AutoAwesome,
                title = "Story",
                subtitle = "Create captivating creative stories & plots.",
                isSelected = selectedTemplate == "Story",
                onClick = { selectedTemplate = "Story" }
            )

            Spacer(modifier = Modifier.height(10.dp))

            WriterTemplateCard(
                icon = Icons.Filled.LibraryBooks,
                title = "Essay",
                subtitle = "Write research essays on any academic topic.",
                isSelected = selectedTemplate == "Essay",
                onClick = { selectedTemplate = "Essay" }
            )

            Spacer(modifier = Modifier.height(10.dp))

            WriterTemplateCard(
                icon = Icons.Filled.ShoppingBag,
                title = "Product Description",
                subtitle = "High-converting product copy and value props.",
                isSelected = selectedTemplate == "Product Description",
                onClick = { selectedTemplate = "Product Description" }
            )

            // Result Preview Area
            if (writerResult.isNotBlank() || isGenerating) {
                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Generated Draft",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = NexusCyan
                    )

                    if (writerResult.isNotBlank()) {
                        Row {
                            IconButton(
                                onClick = {
                                    clipboardManager.setText(AnnotatedString(writerResult))
                                },
                                modifier = Modifier.size(32.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.ContentCopy,
                                    contentDescription = "Copy",
                                    tint = NexusTextSecondary
                                )
                            }
                            IconButton(
                                onClick = {
                                    viewModel.addNote(
                                        title = "$selectedTemplate Draft",
                                        content = writerResult,
                                        category = "Notes",
                                        tags = "AI Writer, $selectedTemplate"
                                    )
                                    viewModel.navigateTo(AppScreen.NOTES)
                                },
                                modifier = Modifier.size(32.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Save,
                                    contentDescription = "Save to Notes",
                                    tint = NexusEmerald
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(NexusCardBg, RoundedCornerShape(16.dp))
                        .border(1.dp, NexusBorder, RoundedCornerShape(16.dp))
                        .padding(16.dp)
                ) {
                    if (isGenerating) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(18.dp),
                                strokeWidth = 2.dp,
                                color = NexusCyan
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = "NEXUS AI is crafting your $selectedTemplate...",
                                fontSize = 13.sp,
                                color = NexusTextSecondary
                            )
                        }
                    } else {
                        Text(
                            text = writerResult,
                            fontSize = 14.sp,
                            color = NexusTextPrimary,
                            lineHeight = 22.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(40.dp))
        }

        // Bottom Input Row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(NexusSurface)
                .border(0.5.dp, NexusBorder)
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = promptText,
                onValueChange = { viewModel.setWriterPrompt(it) },
                placeholder = { Text("Describe what you want to write...", color = NexusTextMuted, fontSize = 13.sp) },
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
                    .testTag("writer_prompt_input")
            )

            Spacer(modifier = Modifier.width(8.dp))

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

            IconButton(
                onClick = {
                    if (promptText.isNotBlank()) {
                        viewModel.generateWriterContent(selectedTemplate, promptText)
                    }
                },
                modifier = Modifier
                    .size(44.dp)
                    .background(
                        Brush.linearGradient(listOf(NexusGlowStart, NexusGlowMid)),
                        CircleShape
                    )
                    .testTag("writer_send_btn")
            ) {
                Icon(
                    imageVector = Icons.Filled.Send,
                    contentDescription = "Generate",
                    tint = Color.White,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

@Composable
private fun WriterTemplateCard(
    icon: ImageVector,
    title: String,
    subtitle: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(if (isSelected) NexusPurple.copy(alpha = 0.15f) else NexusCardBg)
            .border(
                1.dp,
                if (isSelected) NexusCyan else NexusBorder,
                RoundedCornerShape(14.dp)
            )
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(NexusPurple.copy(alpha = 0.2f), RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = NexusCyan,
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column {
                Text(
                    text = title,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = NexusTextPrimary
                )
                Text(
                    text = subtitle,
                    fontSize = 12.sp,
                    color = NexusTextSecondary,
                    modifier = Modifier.padding(top = 2.dp)
                )
            }
        }

        Icon(
            imageVector = Icons.Filled.ChevronRight,
            contentDescription = null,
            tint = if (isSelected) NexusCyan else NexusTextMuted,
            modifier = Modifier.size(20.dp)
        )
    }
}
