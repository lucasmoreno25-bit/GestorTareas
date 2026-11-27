package com.example.gestortareas.model

data class Task(
    val id: Long = 0,
    val title: String,
    val description: String,
    val priority: Priority,
    val completed: Boolean = false
)
