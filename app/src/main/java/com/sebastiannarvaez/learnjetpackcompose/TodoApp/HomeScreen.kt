package com.sebastiannarvaez.learnjetpackcompose.TodoApp

import android.widget.Toast
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.sebastiannarvaez.learnjetpackcompose.LayoutContainer
import com.sebastiannarvaez.learnjetpackcompose.ui.theme.LearnJetpackComposeTheme

@Composable
fun HomeScreen() {
    var text by remember { mutableStateOf("") }
    val tasks = remember { mutableStateListOf<Task>() }
    var selectedTask by remember { mutableStateOf<Task?>(null) }
    val context = LocalContext.current


    LaunchedEffect(tasks) {
        snapshotFlow { tasks.toList() } // convierte a lista inmutable
            .collect {
                Toast.makeText(context, "Listado de tareas actualizado", Toast.LENGTH_SHORT).show()
            }
    }

    fun createTask(title: String) {
        if (title.isNotEmpty()) {
            val newTask: Task = Task(title = title, isReady = false)
            tasks.add(0, newTask)
            text = ""
        }
    }

    fun toggleTask(oldTask: Task) {
        val index = tasks.indexOf(oldTask)
        if (index != -1) {
            val updated = oldTask.copy(isReady = !oldTask.isReady)
            tasks.removeAt(index)
            tasks.add(index, updated)
        }
    }

    fun updateTask(oldTask: Task, title: String) {
        val index = tasks.indexOf(oldTask)
        if (index != -1) {
            val updated = oldTask.copy(title = title)
            tasks.removeAt(index)
            tasks.add(index, updated)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Column {
            CustomTextInput(
                text = text,
                placeholder = "Add item",
                rightIcon = {
                    IconButton(onClick = { createTask(text) }) {
                        Icon(
                            Icons.Filled.AddCircle,
                            contentDescription = "Add",
                            modifier = Modifier.size(40.dp),
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }) { value -> text = value }

            HorizontalDivider(Modifier.padding(vertical = 16.dp))

            TaskList(tasks = tasks, onLongPressTask = { task -> selectedTask = task }) { task ->
                toggleTask(task)
            }
        }

        selectedTask?.let {
            EditTaskDialog(
                selectedTask = it,
                onUpdateTask = { task, title -> updateTask(task, title) }) {
                selectedTask = null
            }
        }
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun HomeScreenPreview() {
    LearnJetpackComposeTheme {
        LayoutContainer {
            HomeScreen()
        }
    }
}