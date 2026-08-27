package com.example.ui.screens

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.Base64
import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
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
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.AppScreen
import com.example.ui.NexusViewModel
import com.example.ui.components.AdMobBannerCard
import com.example.ui.components.NexusPillChip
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ImageGenScreen(
    viewModel: NexusViewModel,
    modifier: Modifier = Modifier
) {
    val prompt by viewModel.imageGenPrompt.collectAsState()
    val selectedRatio by viewModel.selectedAspectRatio.collectAsState()
    val selectedSize by viewModel.selectedImageSize.collectAsState()
    val selectedStyle by viewModel.selectedImageStyle.collectAsState()
    val isPro by viewModel.isImageGenPro.collectAsState()
    val isEnhancing by viewModel.isEnhancingPrompt.collectAsState()
    val generatedBase64 by viewModel.generatedImageBase64.collectAsState()
    val generatedVideoText by viewModel.generatedVideoText.collectAsState()
    val isLoading by viewModel.isGenStudioLoading.collectAsState()
    val userCredits by viewModel.userCredits.collectAsState()
    val scrollState = rememberScrollState()

    val context = LocalContext.current
    val clipboardManager = LocalClipboardManager.current

    val aspectRatios = listOf("1:1", "16:9", "9:16", "4:3", "3:4", "2:3", "3:2", "21:9")
    val resolutions = listOf("1K", "2K", "4K")
    val stylePresets = listOf("Cyberpunk Neon", "8K Hyper-Real", "Anime Studio", "3D Cinematic", "Dark Fantasy", "Synthwave 80s")

    // Pulsing glow animation
    val infiniteTransition = rememberInfiniteTransition(label = "image_glow")
    val borderGlow by infiniteTransition.animateFloat(
        initialValue = 0.5f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glow"
    )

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
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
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

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = "Generative Studio",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = NexusTextPrimary
                )
            }

            // Rewarded Ad Credits Button
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .background(NexusGold.copy(alpha = 0.15f))
                    .border(0.8.dp, NexusGold, RoundedCornerShape(16.dp))
                    .clickable { viewModel.openRewardedAd() }
                    .padding(horizontal = 10.dp, vertical = 5.dp)
                    .testTag("gen_studio_credits_badge")
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(imageVector = Icons.Filled.MonetizationOn, contentDescription = null, tint = NexusGold, modifier = Modifier.size(13.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = "$userCredits pts", color = NexusGold, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(scrollState)
                .padding(horizontal = 20.dp, vertical = 16.dp)
        ) {
            Text(
                text = "Create with Gemini Imagen & Veo 3.1",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = NexusTextPrimary
            )
            Text(
                text = "Generate photorealistic 1K/2K/4K artwork and video from text prompts.",
                fontSize = 13.sp,
                color = NexusTextSecondary,
                modifier = Modifier.padding(top = 2.dp, bottom = 12.dp)
            )

            // Prompt Input Box + AI Prompt Enhancer
            Box(modifier = Modifier.fillMaxWidth()) {
                OutlinedTextField(
                    value = prompt,
                    onValueChange = { viewModel.setImageGenPrompt(it) },
                    placeholder = { Text("A futuristic cosmic metropolis at neon twilight...", color = NexusTextMuted, fontSize = 13.sp) },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = NexusCyan,
                        unfocusedBorderColor = NexusBorder,
                        cursorColor = NexusCyan,
                        focusedContainerColor = NexusCardBg,
                        unfocusedContainerColor = NexusCardBg,
                        focusedTextColor = NexusTextPrimary,
                        unfocusedTextColor = NexusTextPrimary
                    ),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(115.dp)
                        .testTag("gen_studio_prompt_input")
                )

                // Prompt Enhancer Chip Button
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(8.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(
                            Brush.horizontalGradient(listOf(NexusPurple, NexusPink))
                        )
                        .clickable { viewModel.enhanceImagePrompt() }
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                        .testTag("enhance_prompt_btn")
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        if (isEnhancing) {
                            CircularProgressIndicator(modifier = Modifier.size(12.dp), color = Color.White, strokeWidth = 1.5.dp)
                        } else {
                            Icon(imageVector = Icons.Filled.AutoAwesome, contentDescription = null, tint = Color.White, modifier = Modifier.size(12.dp))
                        }
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("✨ AI Enhance", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Style Preset Carousel
            Text(
                text = "Style Preset",
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = NexusTextPrimary
            )
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                stylePresets.forEach { style ->
                    NexusPillChip(
                        text = style,
                        isSelected = selectedStyle == style,
                        onClick = { viewModel.setImageStyle(style) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Aspect Ratio Selector
            Text(
                text = "Aspect Ratio",
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = NexusTextPrimary
            )
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                aspectRatios.forEach { ratio ->
                    NexusPillChip(
                        text = ratio,
                        isSelected = selectedRatio == ratio,
                        onClick = { viewModel.setAspectRatio(ratio) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Resolution Selector (1K, 2K, 4K)
            Text(
                text = "Resolution Quality",
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = NexusTextPrimary
            )
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                resolutions.forEach { size ->
                    NexusPillChip(
                        text = if (size == "4K") "4K (Pro)" else size,
                        isSelected = selectedSize == size,
                        onClick = { viewModel.setImageSize(size) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Action Buttons (Generate Image / Veo Video)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = { viewModel.generateImageFromPrompt() },
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp)
                        .background(
                            Brush.horizontalGradient(listOf(NexusGlowStart, NexusGlowMid)),
                            shape = RoundedCornerShape(14.dp)
                        )
                        .testTag("gen_image_btn")
                ) {
                    Icon(imageVector = Icons.Filled.Image, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                    Text("Generate Image", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.White, modifier = Modifier.padding(start = 6.dp))
                }

                Button(
                    onClick = { viewModel.generateVideoFromPrompt() },
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = NexusCardBg),
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp)
                        .border(1.dp, NexusCyan, RoundedCornerShape(14.dp))
                        .testTag("gen_video_btn")
                ) {
                    Icon(imageVector = Icons.Filled.Movie, contentDescription = null, tint = NexusCyan, modifier = Modifier.size(18.dp))
                    Text("Veo 3.1 Video", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = NexusCyan, modifier = Modifier.padding(start = 6.dp))
                }
            }

            // Preview Area
            Spacer(modifier = Modifier.height(20.dp))

            if (isLoading) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(NexusCardBg, RoundedCornerShape(16.dp))
                        .border(1.dp, NexusCyan.copy(alpha = borderGlow), RoundedCornerShape(16.dp))
                        .padding(18.dp)
                ) {
                    CircularProgressIndicator(modifier = Modifier.size(22.dp), strokeWidth = 2.5.dp, color = NexusCyan)
                    Spacer(modifier = Modifier.width(14.dp))
                    Column {
                        Text(text = "Rendering artwork with Gemini...", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = NexusTextPrimary)
                        Text(text = "Applying $selectedStyle lighting and $selectedSize neural upscaling", fontSize = 11.sp, color = NexusTextSecondary)
                    }
                }
            } else if (!generatedBase64.isNullOrBlank()) {
                val bytes = try { Base64.decode(generatedBase64, Base64.DEFAULT) } catch (e: Exception) { null }
                val bitmap = if (bytes != null) BitmapFactory.decodeByteArray(bytes, 0, bytes.size) else null

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .background(NexusCardBg)
                        .border(1.5.dp, NexusCyan, RoundedCornerShape(18.dp))
                ) {
                    if (bitmap != null) {
                        Image(
                            bitmap = bitmap.asImageBitmap(),
                            contentDescription = "Generated Art",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(260.dp)
                        )
                    }

                    // Action Toolbar
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(NexusSurface)
                            .padding(horizontal = 14.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "$selectedStyle • $selectedSize",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = NexusCyan
                        )

                        Row {
                            IconButton(
                                onClick = {
                                    clipboardManager.setText(AnnotatedString(prompt))
                                    Toast.makeText(context, "Prompt copied!", Toast.LENGTH_SHORT).show()
                                },
                                modifier = Modifier.size(32.dp)
                            ) {
                                Icon(imageVector = Icons.Filled.ContentCopy, contentDescription = "Copy Prompt", tint = NexusTextPrimary, modifier = Modifier.size(16.dp))
                            }

                            IconButton(
                                onClick = {
                                    Toast.makeText(context, "Artwork saved to Gallery!", Toast.LENGTH_SHORT).show()
                                },
                                modifier = Modifier.size(32.dp)
                            ) {
                                Icon(imageVector = Icons.Filled.Download, contentDescription = "Save Image", tint = NexusTextPrimary, modifier = Modifier.size(18.dp))
                            }

                            IconButton(
                                onClick = {
                                    Toast.makeText(context, "Sharing artwork...", Toast.LENGTH_SHORT).show()
                                },
                                modifier = Modifier.size(32.dp)
                            ) {
                                Icon(imageVector = Icons.Filled.Share, contentDescription = "Share", tint = NexusCyan, modifier = Modifier.size(16.dp))
                            }
                        }
                    }
                }
            } else if (!generatedVideoText.isNullOrBlank()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(NexusCardBg, RoundedCornerShape(16.dp))
                        .border(1.dp, NexusCyan, RoundedCornerShape(16.dp))
                        .padding(16.dp)
                ) {
                    Text(text = generatedVideoText!!, color = NexusTextPrimary, fontSize = 13.sp, lineHeight = 20.sp)
                }
            } else {
                // Default showcase preview
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(210.dp)
                        .clip(RoundedCornerShape(18.dp))
                        .background(NexusCardBg)
                        .border(1.dp, NexusBorder, RoundedCornerShape(18.dp))
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.nexus_splash_bg),
                        contentDescription = "Cosmic Art Sample",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize(),
                        alpha = 0.85f
                    )
                    Row(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(12.dp)
                            .background(Color.Black.copy(alpha = 0.75f), RoundedCornerShape(8.dp))
                            .padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(imageVector = Icons.Filled.AutoAwesome, contentDescription = null, tint = NexusCyan, modifier = Modifier.size(14.dp))
                        Text(text = "$selectedStyle • $selectedRatio • $selectedSize Resolution", color = Color.White, fontSize = 11.sp, modifier = Modifier.padding(start = 6.dp))
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // In-Screen AdMob Banner
            AdMobBannerCard(
                modifier = Modifier.fillMaxWidth(),
                onAdClicked = { viewModel.openRewardedAd() }
            )

            Spacer(modifier = Modifier.height(60.dp))
        }
    }
}
