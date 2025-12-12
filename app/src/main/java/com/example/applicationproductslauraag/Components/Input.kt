package com.example.applicationproductslauraag.Components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType

@Composable
fun Input(
    money: String,
    onMoneyChange: (String) -> Unit
) {
    TextField(
        value = money,
        onValueChange = onMoneyChange,
        placeholder = { Text("Ingrese su monto") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = Modifier.fillMaxWidth()
    )
}