package com.example.gestortareas.ui

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

/** Navegación sencilla basada en estado (sin biblioteca de navegación). */
enum class Screen { LIST, FORM, API }

@Composable
fun GestorTareasApp(
    viewModel: TaskViewModel = viewModel(factory = TaskViewModel.Factory)
) {
    val context = LocalContext.current
    val state by viewModel.listState.collectAsStateWithLifecycle()

    var screen by rememberSaveable { mutableStateOf(Screen.LIST) }
    var editingId by rememberSaveable { mutableStateOf<Long?>(null) }

    BackHandler(enabled = screen != Screen.LIST) { screen = Screen.LIST }

    when (screen) {
        Screen.LIST -> TaskListScreen(
            state = state,
            onAdd = {
                editingId = null
                screen = Screen.FORM
            },
            onEdit = { task ->
                editingId = task.id
                screen = Screen.FORM
            },
            onToggleCompleted = { task, completed -> viewModel.setCompleted(task, completed) },
            onDelete = { task -> viewModel.deleteTask(task) },
            onShare = { task ->
                if (!shareTask(context, task)) {
                    Toast.makeText(
                        context,
                        "No hay ninguna aplicación compatible para compartir",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            },
            onShowOnlyPendingChange = { viewModel.setShowOnlyPending(it) },
            onOpenApi = { screen = Screen.API }
        )

        Screen.FORM -> {
            val id = editingId
            val task = (state as? TaskListState.Data)?.allTasks?.firstOrNull { it.id == id }
            when {
                id != null && state is TaskListState.Loading ->
                    Box(Modifier.fillMaxSize(), Alignment.Center) { CircularProgressIndicator() }

                id != null && task == null ->
                    LaunchedEffect(Unit) { screen = Screen.LIST }   // la tarea ya no existe

                else -> TaskFormScreen(
                    task = task,
                    onSave = { title, description, priority ->
                        viewModel.saveTask(id, title, description, priority)
                        screen = Screen.LIST
                    },
                    onCancel = { screen = Screen.LIST }
                )
            }
        }

        Screen.API -> ApiScreen(onBack = { screen = Screen.LIST })
    }
}
