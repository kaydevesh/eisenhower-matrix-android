package com.example.eisenhower.data

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class Quadrant {
    DO_FIRST,
    SCHEDULE,
    DELEGATE,
    ELIMINATE
}

@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val notes: String = "",
    val quadrant: Quadrant,
    val isDone: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)