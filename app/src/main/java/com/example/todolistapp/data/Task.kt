package com.example.todolistapp.data

import android.app.ActivityManager.TaskDescription

data class Task (
    var name: String,
    var description: String,
    var isCompleted: Boolean = false,
    var isImportant: Boolean = false,
    val taskId: Long = System.currentTimeMillis()
)
