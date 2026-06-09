package com.example.myapplication.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import androidx.compose.ui.platform.LocalContext
import com.example.myapplication.Category
import com.example.myapplication.R
import com.example.myapplication.ShopViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoriesScreen(
    viewModel: ShopViewModel,
    onCategoryClick: (String) -> Unit,
    onCartClick: () -> Unit
) {
    FurnitureBackground(backgroundImage = R.drawable.bg_catalog) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Каталог") },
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
            Column(
                modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp)
            ) {
                Text("Выберите категорию", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(16.dp))

                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(viewModel.categories) { category ->
                        val count = viewModel.getProductsByCategory(category.name).size
                        CategoryCard(
                            category = category,
                            productsCount = count,
                            onClick = { onCategoryClick(category.name) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun CategoryCard(category: Category, productsCount: Int, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().height(160.dp),
        onClick = onClick,
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // 🖼️ Картинка категории (УБРАЛ затемнение!)
            AsyncImage(
                model = LocalContext.current.resources.getIdentifier(
                    category.icon, "drawable", LocalContext.current.packageName
                ),
                contentDescription = category.name,
                modifier = Modifier.fillMaxSize(),
                alpha = 1f // ✅ Полная яркость!
            )

            // 🌫️ Лёгкий градиент снизу для читаемости текста
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
                    .align(Alignment.BottomCenter)
                    .background(
                        androidx.compose.ui.graphics.Brush.verticalGradient(
                            colors = listOf(
                                androidx.compose.ui.graphics.Color.Transparent,
                                androidx.compose.ui.graphics.Color.Black.copy(alpha = 0.4f)
                            )
                        )
                    )
            )

            // 📝 Название и количество товаров
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(12.dp)
            ) {
                Text(
                    text = category.name,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimary
                )
                Text(
                    text = "$productsCount товаров",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }
    }
}