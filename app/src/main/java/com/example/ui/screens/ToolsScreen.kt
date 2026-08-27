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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.FindInPage
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Spellcheck
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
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
import com.example.ui.theme.NexusBackground
import com.example.ui.theme.NexusBlue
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

data class ToolItem(
    val name: String,
    val description: String,
    val icon: ImageVector,
    val color: Color
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ToolsScreen(
    viewModel: NexusViewModel,
    modifier: Modifier = Modifier
) {
    val toolTab by viewModel.toolTab.collectAsState()
    val activeToolName by viewModel.activeToolName.collectAsState()
    val toolInput by viewModel.toolInput.collectAsState()
    val toolOutput by viewModel.toolOutput.collectAsState()
    val isRunning by viewModel.isToolRunning.collectAsState()
    val clipboardManager = LocalClipboardManager.current
    var showCustomToolDialog by remember { mutableStateOf(false) }

    val tools = listOf(
        ToolItem("Summarizer", "Summarize long texts.", Icons.Filled.EditNote, NexusBlue),
        ToolItem("Translator", "Translate in 100+ languages.", Icons.Filled.Language, NexusEmerald),
        ToolItem("Grammar", "Check & fix grammar.", Icons.Filled.Spellcheck, NexusPink),
        ToolItem("Calculator", "Smart calculations.", Icons.Filled.Calculate, Color(0xFFEF4444)),
        ToolItem("Code Assistant", "Write & explain code.", Icons.Filled.Code, NexusCyan),
        ToolItem("PDF Analyzer", "Analyze any PDF & doc.", Icons.Filled.PictureAsPdf, NexusEmerald),
        ToolItem("Mind Map", "Generate mind maps.", Icons.Filled.Psychology, NexusPurple),
        ToolItem("Plagiarism", "Check content originality.", Icons.Filled.FindInPage, Color(0xFFF97316)),
        ToolItem("Speech to Text", "Convert speech to text.", Icons.Filled.Mic, Color(0xFFEAB308)),
        ToolItem("Music Studio", "Lyria 3 Music Generator", Icons.Filled.MusicNote, NexusPink),
        ToolItem("Veo Video Studio", "Veo 3.1 Video Generator", Icons.Filled.Movie, NexusCyan)
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(NexusBackground)
            .statusBarsPadding()
            .padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        // Top Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Filled.Tune,
                contentDescription = null,
                tint = NexusCyan,
                modifier = Modifier.size(22.dp)
            )

            Text(
                text = "AI Tools",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = NexusTextPrimary
            )

            Spacer(modifier = Modifier.size(22.dp))
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Tabs: All Tools / My Tools
        val tabs = listOf("All Tools", "My Tools")
        val selectedTabIndex = if (toolTab == "All Tools") 0 else 1

        TabRow(
            selectedTabIndex = selectedTabIndex,
            containerColor = NexusCardBg,
            contentColor = NexusCyan,
            indicator = { tabPositions ->
                TabRowDefaults.Indicator(
                    modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTabIndex]),
                    color = NexusCyan,
                    height = 3.dp
                )
            },
            modifier = Modifier
                .clip(RoundedCornerShape(12.dp))
                .border(1.dp, NexusBorder, RoundedCornerShape(12.dp))
        ) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTabIndex == index,
                    onClick = { viewModel.setToolTab(title) },
                    text = {
                        Text(
                            text = title,
                            fontWeight = if (selectedTabIndex == index) FontWeight.Bold else FontWeight.Medium,
                            fontSize = 14.sp,
                            color = if (selectedTabIndex == index) Color.White else NexusTextSecondary
                        )
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Tools Grid (3 columns)
        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(tools) { tool ->
                ToolGridCard(
                    tool = tool,
                    onClick = { viewModel.openTool(tool.name) }
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Add Custom Tool Button
        Button(
            onClick = { showCustomToolDialog = true },
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = NexusCardBg),
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .border(1.dp, NexusBorder, RoundedCornerShape(16.dp))
                .testTag("tools_add_custom_btn")
        ) {
            Icon(
                imageVector = Icons.Filled.Add,
                contentDescription = null,
                tint = NexusCyan,
                modifier = Modifier.size(18.dp)
            )
            Text(
                text = "Add Custom Tool",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = NexusTextPrimary,
                modifier = Modifier.padding(start = 8.dp)
            )
        }

        Spacer(modifier = Modifier.height(80.dp))
    }

    // Active Tool Runner Dialog
    if (activeToolName != null) {
        AlertDialog(
            onDismissRequest = { viewModel.closeTool() },
            containerColor = NexusCardBg,
            shape = RoundedCornerShape(20.dp),
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .background(NexusPurple.copy(alpha = 0.2f), RoundedCornerShape(8.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Tune,
                            contentDescription = null,
                            tint = NexusCyan,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Text(
                        text = activeToolName!!,
                        color = NexusTextPrimary,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(start = 10.dp)
                    )
                }
            },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                ) {
                    OutlinedTextField(
                        value = toolInput,
                        onValueChange = { viewModel.setToolInput(it) },
                        placeholder = { Text("Enter prompt or input data...", color = NexusTextMuted, fontSize = 13.sp) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = NexusCyan,
                            unfocusedBorderColor = NexusBorder,
                            cursorColor = NexusCyan,
                            focusedContainerColor = NexusBackground,
                            unfocusedContainerColor = NexusBackground,
                            focusedTextColor = NexusTextPrimary,
                            unfocusedTextColor = NexusTextPrimary
                        ),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(110.dp)
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    if (isRunning) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(18.dp),
                                strokeWidth = 2.dp,
                                color = NexusCyan
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = "Running with Gemini...",
                                fontSize = 13.sp,
                                color = NexusTextSecondary
                            )
                        }
                    } else if (toolOutput.isNotBlank()) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(NexusBackground, RoundedCornerShape(14.dp))
                                .border(1.dp, NexusBorder, RoundedCornerShape(14.dp))
                                .padding(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Output",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = NexusCyan
                                )
                                Row {
                                    IconButton(
                                        onClick = {
                                            clipboardManager.setText(AnnotatedString(toolOutput))
                                        },
                                        modifier = Modifier.size(24.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.ContentCopy,
                                            contentDescription = "Copy",
                                            tint = NexusTextSecondary,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                    IconButton(
                                        onClick = {
                                            viewModel.addNote(
                                                title = "$activeToolName Output",
                                                content = toolOutput,
                                                category = "Notes",
                                                tags = "Tools, $activeToolName"
                                            )
                                        },
                                        modifier = Modifier.size(24.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.Save,
                                            contentDescription = "Save",
                                            tint = NexusEmerald,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                }
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = toolOutput,
                                fontSize = 13.sp,
                                color = NexusTextPrimary,
                                lineHeight = 19.sp
                            )
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = { viewModel.executeTool(activeToolName!!) },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                    modifier = Modifier.background(
                        Brush.horizontalGradient(listOf(NexusGlowStart, NexusGlowMid)),
                        shape = RoundedCornerShape(12.dp)
                    )
                ) {
                    Text("Execute", color = Color.White, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                Button(
                    onClick = { viewModel.closeTool() },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent)
                ) {
                    Text("Close", color = NexusTextSecondary)
                }
            }
        )
    }

    // Custom Tool Creator Modal
    if (showCustomToolDialog) {
        var customName by remember { mutableStateOf("") }
        var customPrompt by remember { mutableStateOf("") }

        AlertDialog(
            onDismissRequest = { showCustomToolDialog = false },
            containerColor = NexusCardBg,
            shape = RoundedCornerShape(20.dp),
            title = {
                Text(
                    text = "Create Custom AI Tool",
                    color = NexusTextPrimary,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Column {
                    OutlinedTextField(
                        value = customName,
                        onValueChange = { customName = it },
                        placeholder = { Text("Tool Name (e.g. Resume Polisher)", color = NexusTextMuted) },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedTextField(
                        value = customPrompt,
                        onValueChange = { customPrompt = it },
                        placeholder = { Text("System Instructions for Tool...", color = NexusTextMuted) },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(100.dp)
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (customName.isNotBlank()) {
                            viewModel.openTool(customName)
                            showCustomToolDialog = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = NexusCyan)
                ) {
                    Text("Create", color = Color.Black, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                Button(
                    onClick = { showCustomToolDialog = false },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent)
                ) {
                    Text("Cancel", color = NexusTextSecondary)
                }
            }
        )
    }
}

@Composable
private fun ToolGridCard(
    tool: ToolItem,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .background(NexusCardBg)
            .border(1.dp, NexusBorder, RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .padding(12.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .background(tool.color.copy(alpha = 0.16f), RoundedCornerShape(10.dp))
                .border(1.dp, tool.color.copy(alpha = 0.35f), RoundedCornerShape(10.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = tool.icon,
                contentDescription = tool.name,
                tint = tool.color,
                modifier = Modifier.size(18.dp)
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = tool.name,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = NexusTextPrimary,
            maxLines = 1
        )

        Text(
            text = tool.description,
            fontSize = 10.sp,
            color = NexusTextSecondary,
            lineHeight = 13.sp,
            maxLines = 2,
            modifier = Modifier.padding(top = 2.dp)
        )
    }
}
