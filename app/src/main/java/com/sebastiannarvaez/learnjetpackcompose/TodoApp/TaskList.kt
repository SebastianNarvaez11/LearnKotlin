package com.sebastiannarvaez.learnjetpackcompose.TodoApp

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

@Composable
fun TaskList(
    tasks: List<Task>,
    onLongPressTask: (task: Task) -> Unit,
    toggleTask: (task: Task) -> Unit,
) {

    val listState = rememberLazyListState()

    val showUpButton by remember(listState) {
        derivedStateOf {
            listState.firstVisibleItemIndex > 5
        }
    }

    val scope = rememberCoroutineScope()

    Column {
        Text(
            text = "TO DO",
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        LazyColumn(
            contentPadding = PaddingValues(vertical = 5.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.weight(1f),
            state = listState
        ) {
            items(
                items = tasks.filter { it -> !it.isReady },
                key = { it -> it.id }) { task ->
                TaskCard(
                    task = task,
                    onLongPress = { task -> onLongPressTask(task) }) { task ->
                    toggleTask(task)
                }
            }
        }

        AnimatedVisibility(visible = showUpButton) {
            TextButton(
                onClick = {
                    scope.launch {
                        listState.animateScrollToItem(0)
                    }
                }) {
                Text("Subir")
            }
        }


        Text(
            text = "COMPLETED",
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(vertical = 16.dp)
        )

        LazyColumn(
            contentPadding = PaddingValues(vertical = 5.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.weight(1f),

            ) {
            items(
                items = tasks.filter { it -> it.isReady },
                key = { it -> it.id }) { task ->
                TaskCard(
                    task = task,
                    onLongPress = { task -> onLongPressTask(task) }) { task ->
                    toggleTask(task)
                }
            }
        }
    }
}