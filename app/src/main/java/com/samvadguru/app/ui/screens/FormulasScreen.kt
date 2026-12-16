package com.samvadguru.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.samvadguru.app.data.DataRepository
import com.samvadguru.app.ui.components.TipCard
import com.samvadguru.app.ui.theme.AmoledBackground
import com.samvadguru.app.ui.theme.TextPrimary
import com.samvadguru.app.ui.theme.TextSecondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormulasScreen(
    favoriteIds: Set<String>,
    onToggleFavorite: (String) -> Unit
) {
    val formulaTips = remember { DataRepository.getTipsByCategory("formulas") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AmoledBackground)
    ) {
        TopAppBar(
            title = {
                Column {
                    Text(
                        text = "१००% वर्किंग फॉर्म्युले",
                        style = MaterialTheme.typography.titleLarge,
                        color = TextPrimary
                    )
                    Text(
                        text = "संभाषण पुढे नेण्याची सिद्ध मानसशास्त्र तंत्रे",
                        style = MaterialTheme.typography.labelMedium,
                        color = TextSecondary
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = AmoledBackground)
        )

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(formulaTips, key = { it.id }) { tip ->
                TipCard(
                    tip = tip,
                    isFavorite = favoriteIds.contains(tip.id),
                    onToggleFavorite = onToggleFavorite
                )
            }
        }
    }
}
