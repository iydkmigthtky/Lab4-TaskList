package com.example.tasklist.ui.screens.tasks

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.tasklist.data.database.TaskEntity
import com.example.tasklist.data.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class TaskViewModel(
    private val repository: TaskRepository
) : ViewModel() {

    // Поток всех задач
    val tasks: Flow<List<TaskEntity>> = repository.allTasks

    fun addTask(title: String) {
        viewModelScope.launch {
            repository.insert(
                TaskEntity(title = title)
            )
        }
    }

    fun toggleDone(task: TaskEntity) {
        viewModelScope.launch {
            repository.update(task.copy(isDone = !task.isDone))
        }
    }

    fun delete(task: TaskEntity) {
        viewModelScope.launch {
            repository.delete(task)
        }
    }

    companion object {
        fun factory(repository: TaskRepository) = viewModelFactory {
            initializer { TaskViewModel(repository) }
        }
    }
}