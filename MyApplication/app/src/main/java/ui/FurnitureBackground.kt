package com.example.myapplication.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.example.myapplication.R

@Composable
fun FurnitureBackground(
    backgroundImage: Int? = null,
    content: @Composable () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize()) {
        // 🖼️ Фоновое изображение (СДЕЛАЛ ЯРЧЕ!)
        backgroundImage?.let { imageRes ->
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
                alpha = 0.65f // ✅ Было 0.25 → стало 0.65 (намного ярче!)
            )
        }

        // 🌫️ Подложка (СДЕЛАЛ ПРОЗРАЧНЕЕ)
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF8F4E8).copy(alpha = 0.2f)) // ✅ Было 0.75 → стало 0.2
        )

        // Контент
        content()
    }
}