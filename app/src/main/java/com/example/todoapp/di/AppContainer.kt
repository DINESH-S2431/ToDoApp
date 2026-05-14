package com.example.todoapp.di

import android.content.Context
import androidx.room.Room
import com.example.todoapp.data.local.database.AppDatabase
import com.example.todoapp.data.repository.TaskRepository

class AppContainer(context: Context) {
    private val db= Room.databaseBuilder(
        context,
        AppDatabase::class.java,
        "todo_db"
    ).build()

    val repository: TaskRepository = TaskRepository(db.taskDao())
}