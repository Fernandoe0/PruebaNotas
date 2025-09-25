package com.example.notas.model.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.notas.model.Nota
import com.example.notas.model.NotaViewModel


@Composable
fun MainScreen(vm: NotaViewModel) {
    //Observar la lista de notas desde el ViewModel
    val notes by vm.notas.collectAsStateWithLifecycle()

    //Estado local para el texto de entrada
    var input by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Notas (Compose + MVVM)",
            style = MaterialTheme.typography.titleLarge
        )

        //Campo de texto para escribir la nota
        OutlinedTextField(
            value = input,
            onValueChange = { input = it }, //validar largo/dígitos si aplica
            label = { Text("Escribe una nota") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        //Botón Agregar
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Spacer(Modifier.weight(1f))
            Button(
                onClick = {
                    vm.addNota(input)
                    input = ""
                }
            ) {
                Text("Agregar")
            }
        }

        Divider()

        //Lista de notas
        if (notes.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Sin notas. Agrega la primera 👇")
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(notes, key = { it.id }) { note ->
                    NoteItem(
                        note = note,
                        onDelete = { vm.removeNota(note.id)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun NoteItem(
    note: Nota,
    onDelete: () -> Unit
) {
    //Tarjeta simple con texto y botón Eliminar
    Surface(
        shape = MaterialTheme.shapes.medium,
        tonalElevation = 1.dp,
        shadowElevation = 0.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = note.text,
                modifier = Modifier.weight(1f),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.width(12.dp))
            OutlinedButton(onClick = {
                onDelete()
            }) {
                Text("Eliminar")
            }
        }
    }
}
