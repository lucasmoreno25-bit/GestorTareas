package com.example.gestortareas.data

import com.example.gestortareas.model.Task
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/** Comunica Room con el resto de la app. Las funciones suspend de Room son seguras desde el hilo principal. */
class TaskRepository(private val dao: TaskDao) {

    val tasks: Flow<List<Task>> = dao.observeAll().map { list -> list.map { it.toTask() } }

    suspend fun getById(id: Long): Task? = dao.getById(id)?.toTask()

    suspend fun add(task: Task) {
        dao.insert(task.toEntity().copy(id = 0))
    }

    suspend fun update(task: Task) = dao.update(task.toEntity())

    suspend fun setCompleted(id: Long, completed: Boolean) = dao.setCompleted(id, completed)

    suspend fun delete(task: Task) = dao.delete(task.toEntity())
}
