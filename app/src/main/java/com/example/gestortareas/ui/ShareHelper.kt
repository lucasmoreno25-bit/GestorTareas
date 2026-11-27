package com.example.gestortareas.ui

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import com.example.gestortareas.model.Task

/**
 * Abre el selector de aplicaciones para compartir la tarea.
 * Devuelve false si no hay ninguna app compatible. Que devuelva true NO significa
 * que el usuario haya llegado a compartir nada: solo que se abrió el selector.
 */
fun shareTask(context: Context, task: Task): Boolean {
    val text = buildString {
        appendLine("Tarea: ${task.title}")
        appendLine("Prioridad: ${task.priority.label}")
        append("Descripción: ${task.description.ifBlank { "(sin descripción)" }}")
    }
    val sendIntent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_SUBJECT, task.title)
        putExtra(Intent.EXTRA_TEXT, text)
    }
    if (sendIntent.resolveActivity(context.packageManager) == null) return false
    return try {
        context.startActivity(Intent.createChooser(sendIntent, "Compartir tarea"))
        true
    } catch (e: ActivityNotFoundException) {
        false
    }
}
