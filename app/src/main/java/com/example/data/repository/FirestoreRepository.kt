package com.example.data.repository

import android.util.Log
import com.example.data.local.ChatMessageEntity
import com.example.data.local.MemoryEntity
import com.example.data.local.NoteEntity
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.SetOptions
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

/**
 * Repository for managing cloud document persistence in Google Cloud Firebase Firestore.
 * Handles user profiles, AI long-term memories, notes, and chat conversations.
 */
class FirestoreRepository {

    private val TAG = "FirestoreRepository"

    private val firestore: FirebaseFirestore? by lazy {
        try {
            FirebaseFirestore.getInstance()
        } catch (e: Exception) {
            Log.e(TAG, "Firestore initialization fallback: ${e.message}")
            null
        }
    }

    // --- User Profile Document Storage ---
    suspend fun saveUserProfile(
        userId: String,
        name: String,
        email: String,
        proStatus: Boolean,
        credits: Int,
        selectedVoice: String
    ): Boolean {
        return try {
            val db = firestore ?: return false
            val data = hashMapOf(
                "name" to name,
                "email" to email,
                "isPro" to proStatus,
                "credits" to credits,
                "selectedVoice" to selectedVoice,
                "updatedAt" to System.currentTimeMillis()
            )
            db.collection("users").document(userId)
                .set(data, SetOptions.merge())
                .await()
            true
        } catch (e: Exception) {
            Log.e(TAG, "Failed to save user profile to Firestore: ${e.message}")
            false
        }
    }

    suspend fun getUserProfile(userId: String): Map<String, Any>? {
        return try {
            val db = firestore ?: return null
            val snapshot = db.collection("users").document(userId).get().await()
            if (snapshot.exists()) snapshot.data else null
        } catch (e: Exception) {
            Log.e(TAG, "Failed to fetch user profile from Firestore: ${e.message}")
            null
        }
    }

    // --- AI Long-Term Memories Document Storage ---
    suspend fun saveMemory(userId: String, memory: MemoryEntity): String? {
        return try {
            val db = firestore ?: return null
            val docRef = if (memory.firestoreId.isNullOrBlank()) {
                db.collection("users").document(userId).collection("memories").document()
            } else {
                db.collection("users").document(userId).collection("memories").document(memory.firestoreId)
            }

            val data = hashMapOf(
                "factKey" to memory.factKey,
                "factValue" to memory.factValue,
                "category" to memory.category,
                "isActive" to memory.isActive,
                "timestamp" to memory.timestamp
            )
            docRef.set(data, SetOptions.merge()).await()
            docRef.id
        } catch (e: Exception) {
            Log.e(TAG, "Failed to save memory to Firestore: ${e.message}")
            null
        }
    }

    suspend fun deleteMemory(userId: String, firestoreId: String): Boolean {
        return try {
            val db = firestore ?: return false
            db.collection("users").document(userId).collection("memories").document(firestoreId).delete().await()
            true
        } catch (e: Exception) {
            Log.e(TAG, "Failed to delete memory from Firestore: ${e.message}")
            false
        }
    }

    // --- Notes Document Storage ---
    suspend fun saveNote(userId: String, note: NoteEntity): String? {
        return try {
            val db = firestore ?: return null
            val docRef = if (note.firestoreId.isNullOrBlank()) {
                db.collection("users").document(userId).collection("notes").document()
            } else {
                db.collection("users").document(userId).collection("notes").document(note.firestoreId)
            }

            val data = hashMapOf(
                "title" to note.title,
                "content" to note.content,
                "category" to note.category,
                "tags" to note.tags,
                "isPinned" to note.isPinned,
                "colorHex" to note.colorHex,
                "timestamp" to note.timestamp
            )
            docRef.set(data, SetOptions.merge()).await()
            docRef.id
        } catch (e: Exception) {
            Log.e(TAG, "Failed to save note to Firestore: ${e.message}")
            null
        }
    }

    suspend fun deleteNote(userId: String, firestoreId: String): Boolean {
        return try {
            val db = firestore ?: return false
            db.collection("users").document(userId).collection("notes").document(firestoreId).delete().await()
            true
        } catch (e: Exception) {
            Log.e(TAG, "Failed to delete note from Firestore: ${e.message}")
            false
        }
    }

    // --- Chat Conversations Document Storage ---
    suspend fun saveChatMessage(userId: String, message: ChatMessageEntity): String? {
        return try {
            val db = firestore ?: return null
            val docRef = db.collection("users")
                .document(userId)
                .collection("chats")
                .document(message.sessionId)
                .collection("messages")
                .document()

            val data = hashMapOf(
                "sender" to message.sender,
                "message" to message.message,
                "modelUsed" to message.modelUsed,
                "timestamp" to message.timestamp,
                "thinkingText" to message.thinkingText
            )
            docRef.set(data).await()
            docRef.id
        } catch (e: Exception) {
            Log.e(TAG, "Failed to save chat message to Firestore: ${e.message}")
            null
        }
    }

    // --- Generative Studio Creations Document Storage ---
    suspend fun saveCreation(
        userId: String,
        type: String, // "IMAGE" or "VIDEO"
        prompt: String,
        aspectRatio: String,
        resolution: String,
        metadata: String
    ): String? {
        return try {
            val db = firestore ?: return null
            val docRef = db.collection("users").document(userId).collection("creations").document()
            val data = hashMapOf(
                "type" to type,
                "prompt" to prompt,
                "aspectRatio" to aspectRatio,
                "resolution" to resolution,
                "metadata" to metadata,
                "createdAt" to System.currentTimeMillis()
            )
            docRef.set(data).await()
            docRef.id
        } catch (e: Exception) {
            Log.e(TAG, "Failed to save creation to Firestore: ${e.message}")
            null
        }
    }
}
