package com.example.ui

import android.app.Application
import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.R
import com.example.data.local.ChatMessageEntity
import com.example.data.local.MemoryEntity
import com.example.data.local.NexusDatabase
import com.example.data.local.NoteEntity
import com.example.data.repository.FirestoreRepository
import com.example.data.repository.GeminiRepository
import com.example.data.repository.VisionAnalysisResult
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.UUID

enum class AppScreen {
    SPLASH,
    ONBOARDING,
    HOME,
    CHAT,
    VOICE,
    VISION,
    WRITER,
    TOOLS,
    NOTES,
    PROFILE,
    IMAGE_GEN
}

enum class BottomNavTab {
    HOME,
    CHAT,
    TOOLS,
    NOTES,
    PROFILE
}

class NexusViewModel(application: Application) : AndroidViewModel(application) {

    private val prefs = application.getSharedPreferences("nexus_user_prefs", Context.MODE_PRIVATE)
    private val db = NexusDatabase.getInstance(application)
    private val dao = db.nexusDao()
    private val repository = GeminiRepository()
    private val firestoreRepository = FirestoreRepository()

    // Navigation State
    private val _currentScreen = MutableStateFlow(AppScreen.HOME)
    val currentScreen: StateFlow<AppScreen> = _currentScreen.asStateFlow()

    private val _selectedTab = MutableStateFlow(BottomNavTab.HOME)
    val selectedTab: StateFlow<BottomNavTab> = _selectedTab.asStateFlow()

    // User Profile State (Dynamic & Persistent)
    val userId: String = prefs.getString("user_id", null) ?: run {
        val newId = UUID.randomUUID().toString()
        prefs.edit().putString("user_id", newId).apply()
        newId
    }

    private val _userName = MutableStateFlow(prefs.getString("user_name", "Explorer") ?: "Explorer")
    val userName: StateFlow<String> = _userName.asStateFlow()

    private val _userEmail = MutableStateFlow(prefs.getString("user_email", "explorer@nexus.ai") ?: "explorer@nexus.ai")
    val userEmail: StateFlow<String> = _userEmail.asStateFlow()

    private val _userCredits = MutableStateFlow(prefs.getInt("user_credits", 1500))
    val userCredits: StateFlow<Int> = _userCredits.asStateFlow()

    private val _isProUser = MutableStateFlow(prefs.getBoolean("is_pro", true))
    val isProUser: StateFlow<Boolean> = _isProUser.asStateFlow()

    private val _selectedVoice = MutableStateFlow(prefs.getString("selected_voice", "Kore") ?: "Kore")
    val selectedVoice: StateFlow<String> = _selectedVoice.asStateFlow()

    // Dialogs & Overlays
    private val _showRewardedAdDialog = MutableStateFlow(false)
    val showRewardedAdDialog: StateFlow<Boolean> = _showRewardedAdDialog.asStateFlow()

    private val _showMemoryDialog = MutableStateFlow(false)
    val showMemoryDialog: StateFlow<Boolean> = _showMemoryDialog.asStateFlow()

    private val _showEditProfileDialog = MutableStateFlow(false)
    val showEditProfileDialog: StateFlow<Boolean> = _showEditProfileDialog.asStateFlow()

    // Home State
    private val _selectedHomeCategory = MutableStateFlow("All")
    val selectedHomeCategory: StateFlow<String> = _selectedHomeCategory.asStateFlow()

    // Chat State
    private val _sessionId = MutableStateFlow(UUID.randomUUID().toString())
    val sessionId: StateFlow<String> = _sessionId.asStateFlow()

    val chatMessages: StateFlow<List<ChatMessageEntity>> = _sessionId
        .combine(dao.getAllNotes()) { sid, _ -> sid }
        .combine(dao.getMessagesForSession(_sessionId.value)) { _, msgs -> msgs }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _isChatLoading = MutableStateFlow(false)
    val isChatLoading: StateFlow<Boolean> = _isChatLoading.asStateFlow()

    private val _selectedModel = MutableStateFlow("gemini-3.5-flash")
    val selectedModel: StateFlow<String> = _selectedModel.asStateFlow()

    private val _isHighThinking = MutableStateFlow(false)
    val isHighThinking: StateFlow<Boolean> = _isHighThinking.asStateFlow()

    private val _isSearchGrounded = MutableStateFlow(false)
    val isSearchGrounded: StateFlow<Boolean> = _isSearchGrounded.asStateFlow()

    private val _isMapsGrounded = MutableStateFlow(false)
    val isMapsGrounded: StateFlow<Boolean> = _isMapsGrounded.asStateFlow()

    private val _chatInputText = MutableStateFlow("")
    val chatInputText: StateFlow<String> = _chatInputText.asStateFlow()

    private val _attachedImage = MutableStateFlow<Bitmap?>(null)
    val attachedImage: StateFlow<Bitmap?> = _attachedImage.asStateFlow()

    // Voice Mode State
    private val _voiceStatus = MutableStateFlow("Listening...")
    val voiceStatus: StateFlow<String> = _voiceStatus.asStateFlow()

    private val _isVoiceActive = MutableStateFlow(false)
    val isVoiceActive: StateFlow<Boolean> = _isVoiceActive.asStateFlow()

    private val _voiceTranscript = MutableStateFlow("")
    val voiceTranscript: StateFlow<String> = _voiceTranscript.asStateFlow()

    private val _voiceAiResponse = MutableStateFlow("")
    val voiceAiResponse: StateFlow<String> = _voiceAiResponse.asStateFlow()

    private val _voiceAmplitudes = MutableStateFlow(List(16) { 0.2f })
    val voiceAmplitudes: StateFlow<List<Float>> = _voiceAmplitudes.asStateFlow()

    // Vision State
    private val _visionImage = MutableStateFlow<Bitmap?>(null)
    val visionImage: StateFlow<Bitmap?> = _visionImage.asStateFlow()

    private val _visionResult = MutableStateFlow<VisionAnalysisResult?>(null)
    val visionResult: StateFlow<VisionAnalysisResult?> = _visionResult.asStateFlow()

    private val _isVisionAnalyzing = MutableStateFlow(false)
    val isVisionAnalyzing: StateFlow<Boolean> = _isVisionAnalyzing.asStateFlow()

    // AI Writer State
    private val _writerCategory = MutableStateFlow("All")
    val writerCategory: StateFlow<String> = _writerCategory.asStateFlow()

    private val _writerPrompt = MutableStateFlow("")
    val writerPrompt: StateFlow<String> = _writerPrompt.asStateFlow()

    private val _writerResult = MutableStateFlow("")
    val writerResult: StateFlow<String> = _writerResult.asStateFlow()

    private val _isWriterGenerating = MutableStateFlow(false)
    val isWriterGenerating: StateFlow<Boolean> = _isWriterGenerating.asStateFlow()

    // AI Tools State
    private val _toolTab = MutableStateFlow("All Tools")
    val toolTab: StateFlow<String> = _toolTab.asStateFlow()

    private val _activeToolName = MutableStateFlow<String?>(null)
    val activeToolName: StateFlow<String?> = _activeToolName.asStateFlow()

    private val _toolInput = MutableStateFlow("")
    val toolInput: StateFlow<String> = _toolInput.asStateFlow()

    private val _toolOutput = MutableStateFlow("")
    val toolOutput: StateFlow<String> = _toolOutput.asStateFlow()

    private val _isToolRunning = MutableStateFlow(false)
    val isToolRunning: StateFlow<Boolean> = _isToolRunning.asStateFlow()

    // Image & Video Gen State
    private val _imageGenPrompt = MutableStateFlow("")
    val imageGenPrompt: StateFlow<String> = _imageGenPrompt.asStateFlow()

    private val _selectedAspectRatio = MutableStateFlow("1:1")
    val selectedAspectRatio: StateFlow<String> = _selectedAspectRatio.asStateFlow()

    private val _selectedImageSize = MutableStateFlow("1K")
    val selectedImageSize: StateFlow<String> = _selectedImageSize.asStateFlow()

    private val _selectedImageStyle = MutableStateFlow("Cyberpunk Neon")
    val selectedImageStyle: StateFlow<String> = _selectedImageStyle.asStateFlow()

    private val _isImageGenPro = MutableStateFlow(false)
    val isImageGenPro: StateFlow<Boolean> = _isImageGenPro.asStateFlow()

    private val _isEnhancingPrompt = MutableStateFlow(false)
    val isEnhancingPrompt: StateFlow<Boolean> = _isEnhancingPrompt.asStateFlow()

    private val _generatedImageBase64 = MutableStateFlow<String?>(null)
    val generatedImageBase64: StateFlow<String?> = _generatedImageBase64.asStateFlow()

    private val _generatedVideoText = MutableStateFlow<String?>(null)
    val generatedVideoText: StateFlow<String?> = _generatedVideoText.asStateFlow()

    private val _isGenStudioLoading = MutableStateFlow(false)
    val isGenStudioLoading: StateFlow<Boolean> = _isGenStudioLoading.asStateFlow()

    // Notes State
    private val _notesSearchQuery = MutableStateFlow("")
    val notesSearchQuery: StateFlow<String> = _notesSearchQuery.asStateFlow()

    private val _notesCategoryFilter = MutableStateFlow("All")
    val notesCategoryFilter: StateFlow<String> = _notesCategoryFilter.asStateFlow()

    val allNotes: StateFlow<List<NoteEntity>> = dao.getAllNotes()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // AI Core Memories State
    val allMemories: StateFlow<List<MemoryEntity>> = dao.getAllMemories()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        viewModelScope.launch {
            // Load vision starter image
            try {
                val context = getApplication<Application>()
                val resId = R.drawable.demo_golden_puppy
                val bitmap = BitmapFactory.decodeResource(context.resources, resId)
                _visionImage.value = bitmap
                analyzeCurrentVisionImage()
            } catch (e: Exception) {
                // Fallback
            }

            // Sync user profile to Firestore
            firestoreRepository.saveUserProfile(
                userId = userId,
                name = _userName.value,
                email = _userEmail.value,
                proStatus = _isProUser.value,
                credits = _userCredits.value,
                selectedVoice = _selectedVoice.value
            )
        }
    }

    // --- User Profile & Preferences Actions ---
    fun updateProfile(name: String, email: String) {
        val trimmedName = name.trim().ifBlank { "Explorer" }
        val trimmedEmail = email.trim().ifBlank { "explorer@nexus.ai" }
        _userName.value = trimmedName
        _userEmail.value = trimmedEmail

        prefs.edit()
            .putString("user_name", trimmedName)
            .putString("user_email", trimmedEmail)
            .apply()

        viewModelScope.launch {
            firestoreRepository.saveUserProfile(
                userId = userId,
                name = trimmedName,
                email = trimmedEmail,
                proStatus = _isProUser.value,
                credits = _userCredits.value,
                selectedVoice = _selectedVoice.value
            )
        }
    }

    fun setSelectedVoice(voice: String) {
        _selectedVoice.value = voice
        prefs.edit().putString("selected_voice", voice).apply()
    }

    fun setShowEditProfileDialog(show: Boolean) {
        _showEditProfileDialog.value = show
    }

    // --- Rewarded Ad & Credits ---
    fun openRewardedAd() {
        _showRewardedAdDialog.value = true
    }

    fun closeRewardedAd() {
        _showRewardedAdDialog.value = false
    }

    fun claimAdReward(credits: Int) {
        val newCredits = _userCredits.value + credits
        _userCredits.value = newCredits
        prefs.edit().putInt("user_credits", newCredits).apply()

        viewModelScope.launch {
            firestoreRepository.saveUserProfile(
                userId = userId,
                name = _userName.value,
                email = _userEmail.value,
                proStatus = _isProUser.value,
                credits = newCredits,
                selectedVoice = _selectedVoice.value
            )
        }
    }

    // --- AI Long-Term Memory Hub Actions ---
    fun openMemoryManager() {
        _showMemoryDialog.value = true
    }

    fun closeMemoryManager() {
        _showMemoryDialog.value = false
    }

    fun addMemory(factKey: String, factValue: String, category: String = "Preferences") {
        viewModelScope.launch {
            val memory = MemoryEntity(
                factKey = factKey,
                factValue = factValue,
                category = category,
                isActive = true
            )
            val id = dao.insertMemory(memory)
            // Sync to Firestore
            val firestoreId = firestoreRepository.saveMemory(userId, memory)
            if (firestoreId != null) {
                dao.updateMemory(memory.copy(id = id, firestoreId = firestoreId))
            }
        }
    }

    fun toggleMemory(memory: MemoryEntity) {
        viewModelScope.launch {
            val updated = memory.copy(isActive = !memory.isActive)
            dao.updateMemory(updated)
            firestoreRepository.saveMemory(userId, updated)
        }
    }

    fun deleteMemory(memory: MemoryEntity) {
        viewModelScope.launch {
            dao.deleteMemory(memory)
            memory.firestoreId?.let { fid ->
                firestoreRepository.deleteMemory(userId, fid)
            }
        }
    }

    // --- Navigation Actions ---
    fun navigateTo(screen: AppScreen) {
        _currentScreen.value = screen
        when (screen) {
            AppScreen.HOME -> _selectedTab.value = BottomNavTab.HOME
            AppScreen.CHAT -> _selectedTab.value = BottomNavTab.CHAT
            AppScreen.TOOLS -> _selectedTab.value = BottomNavTab.TOOLS
            AppScreen.NOTES -> _selectedTab.value = BottomNavTab.NOTES
            AppScreen.PROFILE -> _selectedTab.value = BottomNavTab.PROFILE
            else -> {}
        }
    }

    fun selectBottomTab(tab: BottomNavTab) {
        _selectedTab.value = tab
        when (tab) {
            BottomNavTab.HOME -> _currentScreen.value = AppScreen.HOME
            BottomNavTab.CHAT -> _currentScreen.value = AppScreen.CHAT
            BottomNavTab.TOOLS -> _currentScreen.value = AppScreen.TOOLS
            BottomNavTab.NOTES -> _currentScreen.value = AppScreen.NOTES
            BottomNavTab.PROFILE -> _currentScreen.value = AppScreen.PROFILE
        }
    }

    fun setHomeCategory(cat: String) {
        _selectedHomeCategory.value = cat
    }

    // --- Chat Actions ---
    fun setChatInput(text: String) {
        _chatInputText.value = text
    }

    fun setAttachedImage(bitmap: Bitmap?) {
        _attachedImage.value = bitmap
    }

    fun setSelectedModel(model: String) {
        _selectedModel.value = model
    }

    fun toggleHighThinking() {
        _isHighThinking.value = !_isHighThinking.value
    }

    fun toggleSearchGrounded() {
        _isSearchGrounded.value = !_isSearchGrounded.value
    }

    fun toggleMapsGrounded() {
        _isMapsGrounded.value = !_isMapsGrounded.value
    }

    fun sendChatMessage(customPrompt: String? = null) {
        val prompt = (customPrompt ?: _chatInputText.value).trim()
        if (prompt.isBlank() && _attachedImage.value == null) return

        val userMessage = ChatMessageEntity(
            sessionId = _sessionId.value,
            sender = "user",
            message = prompt,
            modelUsed = _selectedModel.value
        )

        viewModelScope.launch {
            dao.insertChatMessage(userMessage)
            firestoreRepository.saveChatMessage(userId, userMessage)

            _chatInputText.value = ""
            val imageToAnalyze = _attachedImage.value
            _attachedImage.value = null
            _isChatLoading.value = true

            // Retrieve active memories to personalize AI response
            val activeMemoriesList = dao.getActiveMemoriesList()

            val result = repository.generateChatResponse(
                prompt = prompt,
                history = emptyList(),
                activeMemories = activeMemoriesList,
                userName = _userName.value,
                model = _selectedModel.value,
                isThinkingHigh = _isHighThinking.value,
                useSearch = _isSearchGrounded.value,
                useMaps = _isMapsGrounded.value,
                imageBitmap = imageToAnalyze
            )

            val modelMessage = ChatMessageEntity(
                sessionId = _sessionId.value,
                sender = "model",
                message = result.responseText,
                modelUsed = _selectedModel.value,
                thinkingText = result.thinkingText,
                audioBase64 = result.audioBase64
            )
            dao.insertChatMessage(modelMessage)
            firestoreRepository.saveChatMessage(userId, modelMessage)

            _isChatLoading.value = false
        }
    }

    fun clearChat() {
        viewModelScope.launch {
            dao.clearSession(_sessionId.value)
            _sessionId.value = UUID.randomUUID().toString()
        }
    }

    // --- Voice Actions ---
    fun startVoiceMode() {
        _isVoiceActive.value = true
        _voiceStatus.value = "Listening..."
        _voiceTranscript.value = ""
        _voiceAiResponse.value = ""

        viewModelScope.launch {
            while (_isVoiceActive.value) {
                _voiceAmplitudes.value = List(16) { (0.15f + Math.random().toFloat() * 0.85f) }
                delay(120)
            }
        }

        viewModelScope.launch {
            delay(2400)
            if (_isVoiceActive.value) {
                _voiceStatus.value = "Processing Voice..."
                _voiceTranscript.value = "Explain quantum computing in simple words."
                delay(1000)
                _voiceStatus.value = "Speaking..."
                _voiceAiResponse.value = "Quantum computing uses quantum bits or qubits that exist in multiple states at once, allowing exponential parallel computation."
                repository.generateTextToSpeech(_voiceAiResponse.value, _selectedVoice.value)
            }
        }
    }

    fun stopVoiceMode() {
        _isVoiceActive.value = false
        _voiceStatus.value = "Paused"
    }

    // --- Vision Actions ---
    fun setVisionImage(bitmap: Bitmap) {
        _visionImage.value = bitmap
        analyzeCurrentVisionImage()
    }

    fun analyzeCurrentVisionImage(prompt: String = "Analyze this image in detail and identify objects") {
        val bitmap = _visionImage.value ?: return
        viewModelScope.launch {
            _isVisionAnalyzing.value = true
            val result = repository.analyzeImageWithGemini(bitmap, prompt)
            _visionResult.value = result
            _isVisionAnalyzing.value = false
        }
    }

    // --- AI Writer Actions ---
    fun setWriterCategory(cat: String) {
        _writerCategory.value = cat
    }

    fun setWriterPrompt(text: String) {
        _writerPrompt.value = text
    }

    fun generateWriterContent(type: String, prompt: String) {
        viewModelScope.launch {
            _isWriterGenerating.value = true
            val activeMemoriesList = dao.getActiveMemoriesList()
            val fullPrompt = "Write a comprehensive $type: $prompt. Format with engaging headings, clean bullet points, and high conversion copy."
            val result = repository.generateChatResponse(
                prompt = fullPrompt,
                activeMemories = activeMemoriesList,
                userName = _userName.value,
                model = "gemini-3.5-flash"
            )
            _writerResult.value = result.responseText
            _isWriterGenerating.value = false
        }
    }

    // --- AI Tools Actions ---
    fun setToolTab(tab: String) {
        _toolTab.value = tab
    }

    fun openTool(name: String) {
        _activeToolName.value = name
        _toolInput.value = ""
        _toolOutput.value = ""
    }

    fun closeTool() {
        _activeToolName.value = null
    }

    fun setToolInput(text: String) {
        _toolInput.value = text
    }

    fun executeTool(toolName: String) {
        val input = _toolInput.value.trim()
        if (input.isBlank()) return

        viewModelScope.launch {
            _isToolRunning.value = true
            when (toolName) {
                "Summarizer" -> {
                    val res = repository.generateChatResponse("Summarize the following text concisely with 3 bullet takeaways:\n$input", userName = _userName.value)
                    _toolOutput.value = res.responseText
                }
                "Translator" -> {
                    val res = repository.generateChatResponse("Translate the following text into English, Spanish, French, Japanese, and Hindi:\n$input", userName = _userName.value)
                    _toolOutput.value = res.responseText
                }
                "Grammar" -> {
                    val res = repository.generateChatResponse("Fix all grammar, punctuation, and style issues in this text and show corrections:\n$input", userName = _userName.value)
                    _toolOutput.value = res.responseText
                }
                "Calculator" -> {
                    val res = repository.generateChatResponse("Act as an advanced STEM scientific calculator. Solve step-by-step:\n$input", userName = _userName.value, isThinkingHigh = true)
                    _toolOutput.value = res.responseText
                }
                "Code Assistant" -> {
                    val res = repository.generateChatResponse("Write, explain, and optimize code for:\n$input\nProvide clean code blocks and complexity analysis.", userName = _userName.value)
                    _toolOutput.value = res.responseText
                }
                "PDF Analyzer" -> {
                    val res = repository.generateChatResponse("Extract key insights, executive summary, and action items from this document text:\n$input", userName = _userName.value)
                    _toolOutput.value = res.responseText
                }
                "Mind Map" -> {
                    val res = repository.generateChatResponse("Generate a structured hierarchical ASCII mind map with nodes and sub-branches for topic: $input", userName = _userName.value)
                    _toolOutput.value = res.responseText
                }
                "Plagiarism" -> {
                    val res = repository.generateChatResponse("Analyze originality, sentence structure, and suggest unique human rewrites for:\n$input", userName = _userName.value)
                    _toolOutput.value = res.responseText
                }
                "Speech to Text" -> {
                    val res = repository.generateChatResponse("Transcribe and format this simulated audio recording transcription: $input", userName = _userName.value)
                    _toolOutput.value = res.responseText
                }
                "Music Studio" -> {
                    val res = repository.generateMusicTrack(input)
                    _toolOutput.value = res.responseText
                }
                "Veo Video Studio" -> {
                    val res = repository.generateVeoVideo(input, aspectRatio = _selectedAspectRatio.value)
                    _toolOutput.value = res
                }
                else -> {
                    val res = repository.generateChatResponse("Custom AI Tool ($toolName) execution for: $input", userName = _userName.value)
                    _toolOutput.value = res.responseText
                }
            }
            _isToolRunning.value = false
        }
    }

    // --- Image & Video Gen Actions ---
    fun setImageGenPrompt(prompt: String) {
        _imageGenPrompt.value = prompt
    }

    fun setAspectRatio(ratio: String) {
        _selectedAspectRatio.value = ratio
    }

    fun setImageSize(size: String) {
        _selectedImageSize.value = size
    }

    fun setImageStyle(style: String) {
        _selectedImageStyle.value = style
    }

    fun toggleImageGenPro() {
        _isImageGenPro.value = !_isImageGenPro.value
    }

    fun enhanceImagePrompt() {
        val prompt = _imageGenPrompt.value.trim()
        if (prompt.isBlank()) return

        viewModelScope.launch {
            _isEnhancingPrompt.value = true
            val enhanced = repository.enhancePrompt(prompt, _selectedImageStyle.value)
            _imageGenPrompt.value = enhanced
            _isEnhancingPrompt.value = false
        }
    }

    fun generateImageFromPrompt() {
        val prompt = _imageGenPrompt.value.trim()
        if (prompt.isBlank()) return

        viewModelScope.launch {
            _isGenStudioLoading.value = true
            val base64 = repository.generateImage(
                prompt = "$prompt, ${_selectedImageStyle.value} style",
                aspectRatio = _selectedAspectRatio.value,
                imageSize = _selectedImageSize.value,
                isPro = _isImageGenPro.value
            )
            _generatedImageBase64.value = base64
            
            // Sync creation to Firestore
            firestoreRepository.saveCreation(
                userId = userId,
                type = "IMAGE",
                prompt = prompt,
                aspectRatio = _selectedAspectRatio.value,
                resolution = _selectedImageSize.value,
                metadata = "Style: ${_selectedImageStyle.value}"
            )
            _isGenStudioLoading.value = false
        }
    }

    fun generateVideoFromPrompt() {
        val prompt = _imageGenPrompt.value.trim()
        if (prompt.isBlank()) return

        viewModelScope.launch {
            _isGenStudioLoading.value = true
            val res = repository.generateVeoVideo(prompt, aspectRatio = _selectedAspectRatio.value)
            _generatedVideoText.value = res

            // Sync video creation to Firestore
            firestoreRepository.saveCreation(
                userId = userId,
                type = "VIDEO",
                prompt = prompt,
                aspectRatio = _selectedAspectRatio.value,
                resolution = "1080p",
                metadata = "Veo 3.1"
            )
            _isGenStudioLoading.value = false
        }
    }

    // --- Notes Actions ---
    fun setNotesSearchQuery(query: String) {
        _notesSearchQuery.value = query
    }

    fun setNotesCategoryFilter(cat: String) {
        _notesCategoryFilter.value = cat
    }

    fun addNote(title: String, content: String, category: String, tags: String = "") {
        viewModelScope.launch {
            val note = NoteEntity(
                title = title,
                content = content,
                category = category,
                tags = tags
            )
            val localId = dao.insertNote(note)
            val firestoreId = firestoreRepository.saveNote(userId, note)
            if (firestoreId != null) {
                dao.updateNote(note.copy(id = localId, firestoreId = firestoreId))
            }
        }
    }

    fun deleteNote(note: NoteEntity) {
        viewModelScope.launch {
            dao.deleteNote(note)
            note.firestoreId?.let { fid ->
                firestoreRepository.deleteNote(userId, fid)
            }
        }
    }

    fun togglePinNote(note: NoteEntity) {
        viewModelScope.launch {
            val updated = note.copy(isPinned = !note.isPinned)
            dao.updateNote(updated)
            firestoreRepository.saveNote(userId, updated)
        }
    }
}
