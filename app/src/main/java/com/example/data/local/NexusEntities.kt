package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notes")
data class NoteEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val content: String,
    val category: String = "Notes", // "Notes", "Reminders", "Bookmarks", "Ideas", "Memories"
    val tags: String = "",
    val timestamp: Long = System.currentTimeMillis(),
    val isPinned: Boolean = false,
    val colorHex: String = "#11172E",
    val firestoreId: String? = null
)

@Entity(tableName = "chat_messages")
data class ChatMessageEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val sessionId: String,
    val sender: String, // "user" or "model"
    val message: String,
    val modelUsed: String = "gemini-3.5-flash",
    val timestamp: Long = System.currentTimeMillis(),
    val thinkingText: String? = null,
    val imageUri: String? = null,
    val audioBase64: String? = null
)

@Entity(tableName = "ai_memories")
data class MemoryEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val factKey: String, // e.g. "Profession", "Name", "Preferred Tech", "Hobby", "Tone Preference"
    val factValue: String, // e.g. "Senior Android Engineer", "Alex", "Kotlin & Compose", "Fast concise responses"
    val category: String = "General", // "Personal", "Work", "Preferences", "Skills"
    val isActive: Boolean = true,
    val timestamp: Long = System.currentTimeMillis(),
    val firestoreId: String? = null
)
