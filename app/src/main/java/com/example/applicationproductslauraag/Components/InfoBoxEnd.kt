package com.example.applicationproductslauraag.Components

import androidx.compose.foundation.layout.offset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun InputFooter(
    selectedCount: Int,
    totalPrice: Double,
    userMoney: Double?
) {
    val color =
        if (userMoney == null) Color.Black
        else if (totalPrice > userMoney) Color.Red
        else Color.Green

    Text("Productos seleccionados: $selectedCount", fontSize = 16.sp, modifier = Modifier.offset(y = (-20).dp))

    Text(
        text = "Precio de productos: $${"%.1f".format(totalPrice)}",
        fontSize = 16.sp,
        color = color, modifier = Modifier.offset(y = (-20).dp)
    )
}