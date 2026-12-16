package com.example.tasklist.data.repository

import com.example.tasklist.data.database.TaskDao
import com.example.tasklist.data.database.TaskEntity

class TaskRepository(
    private val taskDao: TaskDao
) {
    // Поток всех задач
    val allTasks = taskDao.getAllTasks()

    suspend fun insert(task: TaskEntity) {
        taskDao.insert(task)
    }

    suspend fun update(task: TaskEntity) {
        taskDao.update(task)
    }

    suspend fun delete(task: TaskEntity) {
        taskDao.delete(task)
    }
}