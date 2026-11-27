package com.example.gestortareas.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ApiScreen(
    onBack: () -> Unit,
    viewModel: ApiViewModel = viewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tareas de ejemplo") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier.widthIn(max = 640.dp).fillMaxSize().padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Estas tareas proceden de JSONPlaceholder. Son datos de ejemplo: " +
                            "no son tus tareas personales y no se guardan en la base de datos.",
                    style = MaterialTheme.typography.bodyMedium
                )

                Button(
                    onClick = { viewModel.loadTodos() },
                    enabled = state !is ApiUiState.Loading,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Cargar tareas de ejemplo")
                }

                when (val current = state) {
                    ApiUiState.Idle -> Text("Pulsa el botón para consultar el servidor.")

                    ApiUiState.Loading -> Box(Modifier.fillMaxWidth().padding(24.dp), Alignment.Center) {
                        CircularProgressIndicator()
                    }

                    is ApiUiState.Error -> Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = current.message,
                            color = MaterialTheme.colorScheme.error
                        )
                        Button(onClick = { viewModel.loadTodos() }) { Text("Reintentar") }
                    }

                    is ApiUiState.Success -> {
                        if (current.todos.isEmpty()) {
                            Text("El servidor no devolvió ninguna tarea.")
                        } else {
                            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                items(current.todos, key = { it.id }) { todo ->
                                    Card(
                                        modifier = Modifier.fillMaxWidth(),
                                        colors = CardDefaults.cardColors(
                                            containerColor = MaterialTheme.colorScheme.secondaryContainer
                                        )
                                    ) {
                                        Column(Modifier.padding(12.dp)) {
                                            Text(
                                                text = "Ejemplo #${todo.id}",
                                                style = MaterialTheme.typography.labelMedium
                                            )
                                            Text(todo.title, style = MaterialTheme.typography.titleMedium)
                                            Text(
                                                text = if (todo.completed) "Completada" else "Pendiente",
                                                style = MaterialTheme.typography.bodySmall
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
