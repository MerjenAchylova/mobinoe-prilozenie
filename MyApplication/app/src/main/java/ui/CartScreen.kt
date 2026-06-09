package com.example.myapplication.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.ShopViewModel
import com.example.myapplication.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(viewModel: ShopViewModel, onBack: () -> Unit) {
    // ✅ ОБЁРТКА С ФОНОМ
    FurnitureBackground(backgroundImage = R.drawable.bg_home) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Корзина (${viewModel.cart.size})") },
                    navigationIcon = {
                        IconButton(onClick = onBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, "Назад")
                        }
                    }
                )
            },
            bottomBar = {
                if (viewModel.cart.isNotEmpty()) {
                    Card(Modifier.fillMaxWidth()) {
                        Row(
                            Modifier.padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Итого:", style = MaterialTheme.typography.titleMedium)
                            Text(
                                text = "${String.format("%,.0f", viewModel.cartTotal)} ₽",
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Button(
                            onClick = { /* Оформление заказа */ },
                            modifier = Modifier.fillMaxWidth().padding(16.dp)
                        ) {
                            Text("Оформить заказ")
                        }
                    }
                }
            }
        ) { padding ->
            if (viewModel.cart.isEmpty()) {
                Box(
                    modifier = Modifier.padding(padding).fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Корзина пуста")
                }
            } else {
                LazyColumn(contentPadding = padding) {
                    items(viewModel.cart) { item ->
                        Card(
                            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)
                        ) {
                            Row(
                                Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(Modifier.weight(1f)) {
                                    Text(item.name, style = MaterialTheme.typography.titleMedium)
                                    Text("${String.format("%,.0f", item.price)} ₽")
                                }
                                TextButton(onClick = { viewModel.removeFromCart(item) }) {
                                    Text("Удалить", color = MaterialTheme.colorScheme.error)
                                }
                            }
                        }
                    }
                }
            }
        }
    } // ✅ КОНЕЦ FurnitureBackground
}