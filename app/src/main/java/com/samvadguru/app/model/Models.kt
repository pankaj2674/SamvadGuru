package com.samvadguru.app.model

import androidx.compose.ui.graphics.vector.ImageVector

data class TipItem(
    val id: String,
    val categoryId: String,
    val title: String,
    val explanation: String,
    val example: String
)

data class Category(
    val id: String,
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val accentHex: Long
)
