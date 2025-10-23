package com.sebastiannarvaez.learnjetpackcompose.TodoApp

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sebastiannarvaez.learnjetpackcompose.ui.theme.LearnJetpackComposeTheme

@Composable
fun TaskCard(task: Task, onLongPress: (task: Task) -> Unit, onPress: (task: Task) -> Unit) {
    Row(
        Modifier
            .shadow(2.dp, RoundedCornerShape(5.dp))
            .background(MaterialTheme.colorScheme.onSurface)
//            .clickable() { onPress(task) } // se remplazo por el pointerInput detectTapGestures
            .pointerInput(task) {
                detectTapGestures(
                    onTap = { onPress(task) },
                    onLongPress = { onLongPress(task) }
                )
            }
            .padding(vertical = 12.dp)
            .padding(end = 16.dp)
            .then(
                if (task.isReady) Modifier.alpha(0.5f)
                else Modifier.alpha(1f)
            ),

        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            task.isReady,
            onCheckedChange = { onPress(task) })

        Text(
            task.title,
            fontWeight = FontWeight.SemiBold,
            fontSize = 18.sp,
            textDecoration = if (task.isReady) TextDecoration.LineThrough else TextDecoration.None
        )

        Spacer(Modifier.weight(1f))

        Icon(Icons.Filled.DateRange, contentDescription = "Calendar")
    }
}

@Preview()
@Composable
private fun TaskCardPreview() {
    LearnJetpackComposeTheme() {
        TaskCard(Task(title = "hola", isReady = true), onPress = {}, onLongPress = {})
    }
}