package com.xcube.construction.dashboard.setting.contact

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview


@Preview(showBackground = true)
@Composable
fun PreviewContactUs() {
    contactUsField()
}

@Composable
fun contactUsField() {
    val text = remember { mutableStateOf("") }
    Text(text = "Full name")
    OutlinedTextField(
        value = text.value,
        onValueChange = { text.value = it },
        placeholder = { Text("Enter ") },
        readOnly = true,
        modifier = Modifier
            .fillMaxSize(),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            focusedIndicatorColor = Color.LightGray,
            unfocusedIndicatorColor = Color.LightGray,
            cursorColor = Color.Black
        ),
        textStyle = TextStyle(color = Color.Black)
    )
}



