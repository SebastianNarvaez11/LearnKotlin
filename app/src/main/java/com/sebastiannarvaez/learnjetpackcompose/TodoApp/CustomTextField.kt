package com.sebastiannarvaez.learnjetpackcompose.TodoApp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sebastiannarvaez.learnjetpackcompose.ui.theme.LearnJetpackComposeTheme

@Composable
fun CustomTextInput(
    text: String,
    placeholder: String = "",
    rightIcon: @Composable (() -> Unit)? = null,
    onTextChange: (value: String) -> Unit
) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(24.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .padding(start = 16.dp, top = 2.dp, bottom = 2.dp),
        verticalAlignment = Alignment.CenterVertically

    ) {
        Box(Modifier.weight(1f), contentAlignment = Alignment.CenterStart) {
            BasicTextField(
                value = text,
                onValueChange = { value -> onTextChange(value) },
                textStyle = TextStyle(
                    fontSize = 20.sp,
                    color = MaterialTheme.colorScheme.onBackground
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)

            )

            if (text.isEmpty()) {
                Text(placeholder, fontSize = 20.sp, color = Color.Gray)
            }
        }

        if (rightIcon != null) rightIcon()
    }
}

@Preview()
@Composable
private fun CustomTextFieldPreview() {
    LearnJetpackComposeTheme() {
        CustomTextInput("", "Add item") { }
    }
}