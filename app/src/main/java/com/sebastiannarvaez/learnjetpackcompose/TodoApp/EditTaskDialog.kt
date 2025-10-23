package com.sebastiannarvaez.learnjetpackcompose.TodoApp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog

@Composable
fun EditTaskDialog(
    selectedTask: Task,
    onUpdateTask: (task: Task, title: String) -> Unit,
    onDismissRequest: () -> Unit
) {
    var text by remember { mutableStateOf(selectedTask.title) }


    Dialog(onDismissRequest = { onDismissRequest() }) {
        Card() {
            Column(
                Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.background)
                    .padding(16.dp)
            ) {
                Text("Edit task", color = MaterialTheme.colorScheme.onBackground)

                CustomTextInput(text, "Add item") { value ->
                    text = value
                }

                Button(
                    onClick = {
                        onUpdateTask(selectedTask, text)
                        onDismissRequest()
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Update")
                }
            }
        }
    }
}
