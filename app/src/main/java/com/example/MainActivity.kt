package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ui.AppScreen
import com.example.ui.NexusViewModel
import com.example.ui.components.AdMobRewardedAdDialog
import com.example.ui.components.MemoryManagerDialog
import com.example.ui.components.NexusBottomNavBar
import com.example.ui.screens.ChatScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ImageGenScreen
import com.example.ui.screens.NotesScreen
import com.example.ui.screens.OnboardingScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.screens.ToolsScreen
import com.example.ui.screens.VisionScreen
import com.example.ui.screens.VoiceModeScreen
import com.example.ui.screens.WriterScreen
import com.example.ui.theme.NexusAITheme
import com.example.ui.theme.NexusBackground

class MainActivity : ComponentActivity() {

    private val viewModel: NexusViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NexusAITheme {
                NexusMainApp(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun NexusMainApp(viewModel: NexusViewModel) {
    val currentScreen by viewModel.currentScreen.collectAsState()
    val selectedTab by viewModel.selectedTab.collectAsState()
    val showRewardedAd by viewModel.showRewardedAdDialog.collectAsState()
    val showMemoryDialog by viewModel.showMemoryDialog.collectAsState()

    // Determine if bottom navigation should be visible
    val showBottomBar = currentScreen in listOf(
        AppScreen.HOME,
        AppScreen.CHAT,
        AppScreen.TOOLS,
        AppScreen.NOTES,
        AppScreen.PROFILE
    )

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NexusBottomNavBar(
                    selectedTab = selectedTab,
                    onTabSelected = { tab -> viewModel.selectBottomTab(tab) }
                )
            }
        },
        containerColor = NexusBackground,
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(NexusBackground)
                .padding(
                    bottom = if (showBottomBar) innerPadding.calculateBottomPadding() else 0.dp
                )
        ) {
            AnimatedContent(
                targetState = currentScreen,
                transitionSpec = { fadeIn() togetherWith fadeOut() },
                label = "screen_transition"
            ) { targetScreen ->
                when (targetScreen) {
                    AppScreen.SPLASH -> SplashScreen(
                        onGetStarted = { viewModel.navigateTo(AppScreen.ONBOARDING) },
                        onExploreFeatures = { viewModel.navigateTo(AppScreen.HOME) }
                    )
                    AppScreen.ONBOARDING -> OnboardingScreen(
                        onContinue = { viewModel.navigateTo(AppScreen.HOME) }
                    )
                    AppScreen.HOME -> HomeScreen(viewModel = viewModel)
                    AppScreen.CHAT -> ChatScreen(viewModel = viewModel)
                    AppScreen.VOICE -> VoiceModeScreen(viewModel = viewModel)
                    AppScreen.VISION -> VisionScreen(viewModel = viewModel)
                    AppScreen.WRITER -> WriterScreen(viewModel = viewModel)
                    AppScreen.TOOLS -> ToolsScreen(viewModel = viewModel)
                    AppScreen.NOTES -> NotesScreen(viewModel = viewModel)
                    AppScreen.PROFILE -> ProfileScreen(viewModel = viewModel)
                    AppScreen.IMAGE_GEN -> ImageGenScreen(viewModel = viewModel)
                }
            }

            // Global AdMob Rewarded Ad Overlay
            if (showRewardedAd) {
                AdMobRewardedAdDialog(
                    onDismiss = { viewModel.closeRewardedAd() },
                    onRewardEarned = { credits -> viewModel.claimAdReward(credits) }
                )
            }

            // Global AI Memory Hub Overlay
            if (showMemoryDialog) {
                MemoryManagerDialog(
                    viewModel = viewModel,
                    onDismiss = { viewModel.closeMemoryManager() }
                )
            }
        }
    }
}
