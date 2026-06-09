package com.example.myapplication.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.ShopViewModel
import com.example.myapplication.UserState
import com.example.myapplication.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(viewModel: ShopViewModel, userState: UserState) {
    FurnitureBackground(backgroundImage = R.drawable.bg_profile) {
        LazyColumn(Modifier.fillMaxSize().padding(16.dp)) {
            item {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(bottom = 24.dp)
                ) {
                    Box(Modifier.size(64.dp).padding(end = 16.dp)) {
                        Surface(
                            shape = MaterialTheme.shapes.medium,
                            color = MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Box(Modifier.fillMaxSize()) {
                                Text(
                                    userState.name.firstOrNull()?.toString() ?: "?",
                                    modifier = Modifier.align(Alignment.Center),
                                    style = MaterialTheme.typography.headlineMedium
                                )
                            }
                        }
                    }
                    Column {
                        Text(userState.name, style = MaterialTheme.typography.titleLarge)
                        Text(
                            userState.email,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Divider()
                Spacer(Modifier.height(16.dp))
            }

            item {
                Text(
                    "Мои заказы",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }

            // ✅ ИСПРАВЛЕНО: убран параметр count=
            items(listOf("Платье «Весна» - В доставке", "Туфли Лоферы «Офис» - Доставлен")) { order ->
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp)) {
                    Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Default.LocalShipping,
                            null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(end = 12.dp)
                        )
                        Text(order, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }

            item {
                Spacer(Modifier.height(24.dp))
                OutlinedButton(
                    onClick = { viewModel.logout() },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error)
                ) {
                    Text("Выйти из профиля")
                }
                Spacer(Modifier.height(16.dp))
            }
        }
    }
}