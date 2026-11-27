package com.example.gestortareas.ui

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.gestortareas.data.AppDatabase
import com.example.gestortareas.data.TaskRepository
import com.example.gestortareas.model.Priority
import com.example.gestortareas.model.Task
import com.example.gestortareas.prefs.UserPreferences
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface TaskListState {
    data object Loading : TaskListState
    data class Data(
        val allTasks: List<Task>,
        val visibleTasks: List<Task>,
        val showOnlyPending: Boolean
    ) : TaskListState
}

class TaskViewModel(
    private val repository: TaskRepository,
    private val preferences: UserPreferences
) : ViewModel() {

    /** Combina las tareas de Room con la preferencia de DataStore. */
    val listState: StateFlow<TaskListState> =
        combine<List<Task>, Boolean, TaskListState>(
            repository.tasks,
            preferences.showOnlyPending
        ) { all, onlyPending ->
            TaskListState.Data(
                allTasks = all,
                visibleTasks = if (onlyPending) all.filter { !it.completed } else all,
                showOnlyPending = onlyPending
            )
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), TaskListState.Loading)

    /** id == null → crear; id != null → editar. */
    fun saveTask(id: Long?, title: String, description: String, priority: Priority) {
        viewModelScope.launch {
            if (id == null) {
                repository.add(
                    Task(title = title.trim(), description = description.trim(), priority = priority)
                )
            } else {
                repository.getById(id)?.let { current ->
                    repository.update(
                        current.copy(
                            title = title.trim(),
                            description = description.trim(),
                            priority = priority
                        )
                    )
                }
            }
        }
    }

    fun setCompleted(task: Task, completed: Boolean) {
        viewModelScope.launch { repository.setCompleted(task.id, completed) }
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch { repository.delete(task) }
    }

    fun setShowOnlyPending(value: Boolean) {
        viewModelScope.launch { preferences.setShowOnlyPending(value) }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as Application
                TaskViewModel(
                    repository = TaskRepository(AppDatabase.get(app).taskDao()),
                    preferences = UserPreferences(app)
                )
            }
        }
    }
}
