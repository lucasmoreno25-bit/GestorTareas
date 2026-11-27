package com.example.gestortareas.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.gestortareas.model.Priority
import com.example.gestortareas.model.Task

@Entity(tableName = "tasks")
data class TaskEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val description: String,
    val priority: String,   // se guarda el nombre del enum
    val completed: Boolean
)

fun TaskEntity.toTask() = Task(
    id = id,
    title = title,
    description = description,
    priority = Priority.fromName(priority) ?: Priority.MEDIUM,
    completed = completed
)

fun Task.toEntity() = TaskEntity(
    id = id,
    title = title,
    description = description,
    priority = priority.name,
    completed = completed
)
