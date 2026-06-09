package com.example.myapplication.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import com.example.myapplication.Product
import com.example.myapplication.R
import com.example.myapplication.ShopViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailScreen(
    viewModel: ShopViewModel,
    productId: String,
    onBack: () -> Unit,
    onCartClick: () -> Unit
) {
    val product = viewModel.getProductById(productId) ?: return

    FurnitureBackground(backgroundImage = R.drawable.bg_catalog) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(product.name) },
                    navigationIcon = {
                        IconButton(onClick = onBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, "Назад")
                        }
                    },
                    actions = {
                        IconButton(onClick = onCartClick) {
                            Icon(Icons.Default.ShoppingCart, "Корзина")
                        }
                    }
                )
            }
        ) { padding ->
            androidx.compose.foundation.lazy.LazyColumn(
                Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // 🖼️ Картинка
                item {
                    AsyncImage(
                        model = LocalContext.current.resources.getIdentifier(
                            product.imageRes, "drawable", LocalContext.current.packageName
                        ),
                        contentDescription = product.name,
                        modifier = Modifier.height(280.dp).fillMaxWidth()
                    )
                }

                // 📝 Описание
                item {
                    Text(
                        text = "Описание",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(product.description, style = MaterialTheme.typography.bodyMedium)
                }

                // 📊 Характеристики
                if (product.specifications.isNotEmpty()) {
                    item {
                        Text(
                            text = "Характеристики",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(8.dp))
                    }

                    items(product.specifications.toList()) { (key, value) ->
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = key,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.weight(1f)
                            )
                            Text(
                                text = value,
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Medium,
                                modifier = Modifier.weight(1f)
                            )
                        }
                        Divider()
                    }
                }

                // 💰 Цена и кнопка
                item {
                    Spacer(Modifier.height(16.dp))

                    if (product.discount > 0) {
                        val discountedPrice = product.price * (1 - product.discount / 100.0)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "${String.format("%,.0f", product.price)} ₽",
                                style = MaterialTheme.typography.bodyLarge,
                                textDecoration = androidx.compose.ui.text.style.TextDecoration.LineThrough,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(Modifier.width(12.dp))
                            Text(
                                text = "${String.format("%,.0f", discountedPrice)} ₽",
                                style = MaterialTheme.typography.headlineMedium,
                                color = MaterialTheme.colorScheme.error,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.width(12.dp))
                            Badge(
                                containerColor = MaterialTheme.colorScheme.error,
                                contentColor = MaterialTheme.colorScheme.onError
                            ) {
                                Text("-${product.discount}%")
                            }
                        }
                        Spacer(Modifier.height(12.dp))
                    } else {
                        Text(
                            text = "${String.format("%,.0f", product.price)} ₽",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(12.dp))
                    }

                    Button(
                        onClick = { viewModel.addToCart(product) },
                        modifier = Modifier.fillMaxWidth().height(56.dp),
                        enabled = !viewModel.cart.contains(product)
                    ) {
                        Text(
                            text = if (viewModel.cart.contains(product)) "В корзине" else "Добавить в корзину",
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                }
            }
        }
    }
}