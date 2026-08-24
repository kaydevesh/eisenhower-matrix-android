package com.example.eisenhower.data

import android.content.Context

class AppContainer(context: Context) {
    private val database = AppDatabase.getInstance(context)
    val repository = TaskRepository(database.taskDao())
}