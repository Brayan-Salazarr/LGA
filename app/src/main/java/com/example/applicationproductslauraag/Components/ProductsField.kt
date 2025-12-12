package com.example.applicationproductslauraag.Components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.applicationproductslauraag.Moduls.Product

@Composable
fun ProductItem(
    product: Product,
    onIncrease: () -> Unit,
    onDecrease: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // Cuadro para imagen
            Box(
                modifier = Modifier
                    .size(70.dp)
                    .background(Color.LightGray)
            )

            Spacer(Modifier.width(16.dp))

            Column(Modifier.weight(1f)) {
                Text("NOMBRE: ${product.name}", fontSize = 16.sp)
                Text("PRECIO: $${product.price}", fontSize = 14.sp)
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                TextButton(onClick = onIncrease) {
                    Text("+")
                }

                Text("${product.quantity}", fontSize = 22.sp)

                TextButton(onClick = onDecrease) {
                    Text("-")
                }
            }
        }
    }
}