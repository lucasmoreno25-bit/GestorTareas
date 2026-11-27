package com.example.gestortareas.model

enum class Priority(val label: String) {
    LOW("Baja"),
    MEDIUM("Media"),
    HIGH("Alta");

    companion object {
        /** Devuelve la prioridad cuyo nombre coincide, o null si no es válida. */
        fun fromName(name: String): Priority? = entries.firstOrNull { it.name == name }
    }
}
