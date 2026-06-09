package com.example.myapplication.ui

import androidx.compose.foundation.border
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.R
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onFinished: () -> Unit) {
    LaunchedEffect(Unit) {
        delay(5000) // 5 секунд
        onFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0F0F0F)), // Глубокий чёрный
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // 🦁 Логотип в премиум-рамке
            Box(
                modifier = Modifier
                    .size(200.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color(0xFF1A1A1A)) // Тёмная подложка
                    .border(1.5.dp, Color(0xFFD4AF37).copy(alpha = 0.4f), RoundedCornerShape(20.dp)),
                contentAlignment = Alignment.Center
            ) {
                androidx.compose.foundation.Image(
                    painter = painterResource(id = R.drawable.logo_fashion),
                    contentDescription = "Logo",
                    modifier = Modifier.size(160.dp)
                )
            }

            Spacer(modifier = Modifier.height(40.dp))

            // 🔄 Золотой спиннер
            CircularProgressIndicator(
                modifier = Modifier.size(48.dp),
                color = Color(0xFFD4AF37),
                strokeWidth = 4.dp
            )

            Spacer(modifier = Modifier.height(20.dp))

            // 📝 Текст
            Text(
                text = "Загрузка премиум каталога...",
                color = Color(0xFFD4AF37).copy(alpha = 0.8f),
                letterSpacing = 0.5.sp
            )
        }
    }
}