package com.example.tasklist

import android.app.Application
import com.example.tasklist.data.database.AppDatabase
import com.example.tasklist.data.repository.TaskRepository

class TaskApplication : Application() {

    // Создаем Repository один раз при запуске приложения
    val repository by lazy {
        TaskRepository(
            AppDatabase.getDatabase(this).taskDao()
        )
    }
}