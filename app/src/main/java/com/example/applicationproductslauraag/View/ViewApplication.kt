package com.example.applicationproductslauraag.View

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.applicationproductslauraag.Components.Input
import com.example.applicationproductslauraag.Components.InputFooter
import com.example.applicationproductslauraag.Components.ProductItem
import com.example.applicationproductslauraag.Moduls.Product

@Composable
fun ViewApplication() {

    var money by remember { mutableStateOf("0") }

    var products by remember {
        mutableStateOf(
            listOf(
                Product("Base líquida", 45000.0),
                Product("Polvo compacto", 32000.0),
                Product("Rubor compacto", 28000.0),
                Product("Iluminador", 38000.0),
                Product("Sombras de ojos", 55000.0),
                Product("Delineador líquido", 22000.0),
                Product("Pestañina", 24000.0),
                Product("Labial mate", 30000.0),
                Product("Gloss", 25000.0),
                Product("Corrector líquido", 18000.0),
                Product("Primer facial", 29000.0),
                Product("Fijador de maquillaje", 40000.0),
                Product("Brocha para base", 36000.0),
                Product("Brocha para rubor", 20000.0),
                Product("Esponja de maquillaje", 18000.0),
                Product("Cejas – pomada", 10000.0),
                Product("Cejas – lápiz", 26000.0),
                Product("Sombras glitter", 15000.0),
                Product("Removedor de maquillaje", 14000.0)
             )
        )
    }

    val userMoney = money.toDoubleOrNull()
    val totalPrice = products.sumOf { it.price * it.quantity }
    val selectedCount = products.sumOf { it.quantity }

    Column(modifier = Modifier.fillMaxSize()) {

        // === HEADER FIJO ARRIBA ===
        Input(
            money = money,
            onMoneyChange = { money = it }
        )

        Spacer(Modifier.height(25.dp))

        // === LISTA CON SCROLL (SOLO LOS PRODUCTOS) ===
        LazyColumn(
            modifier = Modifier
                .weight(1f)      // ← da scroll solo a la lista
                .fillMaxWidth()
        ) {
            items(products.size) { index ->
                ProductItem(
                    product = products[index],
                    onIncrease = {
                        products = products.toMutableList().also {
                            it[index] = it[index].copy(quantity = it[index].quantity + 1)
                        }
                    },
                    onDecrease = {
                        if (products[index].quantity > 0) {
                            products = products.toMutableList().also {
                                it[index] = it[index].copy(quantity = it[index].quantity - 1)
                            }
                        }
                    }
                )
            }
        }

        Spacer(Modifier.height(25.dp))

        // === FOOTER FIJO ABAJO ===
        InputFooter(
            selectedCount = selectedCount,
            totalPrice = totalPrice,
            userMoney = userMoney
        )
    }
}
