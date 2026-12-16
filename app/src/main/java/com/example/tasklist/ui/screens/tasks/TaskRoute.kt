package com.example.tasklist.ui.screens.tasks

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tasklist.TaskApplication

@Composable
fun TaskRoute() {
    val context = LocalContext.current
    val application = context.applicationContext as TaskApplication

    val factory = remember(application) {
        TaskViewModel.factory(application.repository)
    }

    val viewModel: TaskViewModel = viewModel(factory = factory)

    // Подписываемся на Flow из базы → превращаем в состояние Compose
    val tasks by viewModel.tasks.collectAsStateWithLifecycle(
        initialValue = emptyList()
    )

    // Локальное состояние поля ввода (оно не нужно в базе, живёт на экране)
    var title by remember { mutableStateOf("") }

    TaskScreen(
        tasks = tasks,
        newTaskTitle = title,
        onTitleChange = { title = it },
        onAdd = {
            if (title.isNotBlank()) {
                viewModel.addTask(title)
                title = ""
            }
        },
        onToggle = viewModel::toggleDone,
        onDelete = viewModel::delete
    )
}