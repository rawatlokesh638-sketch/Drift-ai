package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [NoteEntity::class, ChatMessageEntity::class, MemoryEntity::class],
    version = 2,
    exportSchema = false
)
abstract class NexusDatabase : RoomDatabase() {
    abstract fun nexusDao(): NexusDao

    companion object {
        @Volatile
        private var INSTANCE: NexusDatabase? = null

        fun getInstance(context: Context): NexusDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    NexusDatabase::class.java,
                    "nexus_ai_database"
                )
                    .fallbackToDestructiveMigration()
                    .addCallback(object : Callback() {
                        override fun onCreate(db: SupportSQLiteDatabase) {
                            super.onCreate(db)
                            // Pre-populate with starter notes & memory
                            CoroutineScope(Dispatchers.IO).launch {
                                val dao = getInstance(context).nexusDao()
                                val currentTime = System.currentTimeMillis()
                                
                                // Starter Notes
                                dao.insertNote(
                                    NoteEntity(
                                        title = "Study Notes",
                                        content = "Quantum physics: Understanding quantum superposition and qubits. Unlike classical bits (0 or 1), qubits can exist in linear combinations of states, allowing exponential parallel computation.",
                                        category = "Notes",
                                        tags = "Quantum, Physics, Science",
                                        timestamp = currentTime - 3600000 * 2,
                                        isPinned = true
                                    )
                                )
                                dao.insertNote(
                                    NoteEntity(
                                        title = "Workout Plan",
                                        content = "5-Day Muscle Hypertrophy Split:\n- Day 1: Upper Body (Chest & Back focus)\n- Day 2: Lower Body (Quads & Calves)\n- Day 3: Active Rest & Cardio\n- Day 4: Push & Shoulders\n- Day 5: Pull & Hamstrings",
                                        category = "Reminders",
                                        tags = "Fitness, Health, 5 days",
                                        timestamp = currentTime - 86400000
                                    )
                                )
                                dao.insertNote(
                                    NoteEntity(
                                        title = "Book Summary",
                                        content = "Atomic Habits by James Clear:\n1. 1% better every day adds up to 37x in a year.\n2. Focus on systems rather than goals.\n3. Make cues obvious, attractive, easy, and satisfying.",
                                        category = "Bookmarks",
                                        tags = "Atomic Habits, Productivity",
                                        timestamp = currentTime - 86400000 * 2
                                    )
                                )
                                dao.insertNote(
                                    NoteEntity(
                                        title = "Travel Plan",
                                        content = "Manali Trip Itinerary (4 Days):\n- Day 1: Old Manali cafes & Hadimba Temple\n- Day 2: Solang Valley paragliding & adventure\n- Day 3: Rohtang Pass snow point\n- Day 4: Naggar Castle and local trout dining",
                                        category = "Notes",
                                        tags = "Travel, Manali, Vacation",
                                        timestamp = currentTime - 86400000 * 3
                                    )
                                )

                                // Starter AI Long-term Core Memories
                                dao.insertMemory(
                                    MemoryEntity(
                                        factKey = "Preferred Response Style",
                                        factValue = "Concise, structured with clear bullet points and actionable code examples.",
                                        category = "Preferences",
                                        isActive = true
                                    )
                                )
                                dao.insertMemory(
                                    MemoryEntity(
                                        factKey = "Primary Tech Stack",
                                        factValue = "Android Jetpack Compose, Kotlin Coroutines, Gemini AI, and Modern Cloud Architecture.",
                                        category = "Skills",
                                        isActive = true
                                    )
                                )
                                dao.insertMemory(
                                    MemoryEntity(
                                        factKey = "AI Persona",
                                        factValue = "NEXUS Core - High intelligence, supportive, futuristic, and proactive.",
                                        category = "Personality",
                                        isActive = true
                                    )
                                )
                            }
                        }
                    })
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
