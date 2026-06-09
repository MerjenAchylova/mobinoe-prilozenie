package com.example.myapplication.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.Alignment
import com.example.myapplication.Product
import com.example.myapplication.R
import com.example.myapplication.ShopViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatalogScreen(
    viewModel: ShopViewModel,
    category: String,
    onBack: () -> Unit,
    onProductClick: (String) -> Unit,
    onCartClick: () -> Unit
) {
    val products = viewModel.getProductsByCategory(category)

    FurnitureBackground(backgroundImage = R.drawable.bg_catalog) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(category) },
                    navigationIcon = {
                        IconButton(onClick = onBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, "Назад")
                        }
                    },
                    actions = {
                        IconButton(onClick = onCartClick) {
                            Icon(Icons.Default.ShoppingCart, "Корзина")
                            if (viewModel.cart.isNotEmpty()) {
                                Text(
                                    text = "${viewModel.cart.size}",
                                    modifier = Modifier.padding(end = 8.dp)
                                )
                            }
                        }
                    }
                )
            }
        ) { padding ->
            if (products.isEmpty()) {
                Box(
                    modifier = Modifier.padding(padding).fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("В этой категории пока нет товаров")
                }
            } else {
                LazyColumn(
                    contentPadding = padding,
                    verticalArrangement = Arrangement.spacedBy(20.dp) // ✅ Больше отступов
                ) {
                    items(products) { product ->
                        LargeProductCard(
                            product = product,
                            onClick = { onProductClick(product.id) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun LargeProductCard(product: Product, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(260.dp), // ✅ Было 320.dp → стало 260.dp
        onClick = onClick,
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(Modifier.padding(12.dp)) { // ✅ Было 16.dp → 12.dp
            // 🖼️ Изображение
            AsyncImage(
                model = LocalContext.current.resources.getIdentifier(
                    product.imageRes, "drawable", LocalContext.current.packageName
                ),
                contentDescription = product.name,
                modifier = Modifier
                    .height(150.dp) // ✅ Было 200.dp → стало 150.dp
                    .fillMaxWidth(),
                contentScale = androidx.compose.ui.layout.ContentScale.Crop
            )

            Spacer(Modifier.height(8.dp)) // ✅ Было 12.dp → 8.dp

            // 📝 Название товара
            Text(
                text = product.name,
                style = MaterialTheme.typography.titleMedium, // ✅ Было titleLarge → titleMedium
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(2.dp)) // ✅ Было 4.dp → 2.dp

            // 📝 Описание (короткое)
            if (product.description.isNotEmpty()) {
                Text(
                    text = product.description.take(50) + if (product.description.length > 50) "..." else "",
                    style = MaterialTheme.typography.bodySmall, // ✅ Было bodyMedium → bodySmall
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1
                )
                Spacer(Modifier.height(4.dp))
            }

            // 💰 Цена и бейдж
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (product.discount > 0) {
                    val discountedPrice = product.price * (1 - product.discount / 100.0)
                    Column {
                        Text(
                            text = "${String.format("%,.0f", product.price)} ₽",
                            style = MaterialTheme.typography.bodySmall,
                            textDecoration = androidx.compose.ui.text.style.TextDecoration.LineThrough,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "${String.format("%,.0f", discountedPrice)} ₽",
                            style = MaterialTheme.typography.titleMedium, // ✅ Было headlineSmall → titleMedium
                            color = MaterialTheme.colorScheme.error,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Badge(
                        containerColor = MaterialTheme.colorScheme.error,
                        contentColor = MaterialTheme.colorScheme.onError
                    ) {
                        Text("-${product.discount}%")
                    }
                } else {
                    Text(
                        text = "${String.format("%,.0f", product.price)} ₽",
                        style = MaterialTheme.typography.titleMedium, // ✅ Было headlineSmall → titleMedium
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                }

                //  Бейдж "Новинка"
                if (product.isNew) {
                    AssistChip(
                        onClick = { },
                        label = { Text("NEW", style = MaterialTheme.typography.labelSmall) }
                    )
                }
            }
        }
    }
}