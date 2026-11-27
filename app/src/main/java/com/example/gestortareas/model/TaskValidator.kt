package com.example.gestortareas.model

/** Validaciones del formulario. Devuelven null si el valor es correcto, o el mensaje de error. */
object TaskValidator {

    fun validateTitle(title: String): String? {
        val clean = title.trim()
        return when {
            clean.isEmpty() -> "El título no puede estar vacío"
            clean.length < 3 -> "El título debe tener al menos 3 caracteres"
            else -> null
        }
    }

    fun validatePriority(priorityName: String): String? =
        if (Priority.fromName(priorityName) == null) "Selecciona una prioridad válida" else null
}
