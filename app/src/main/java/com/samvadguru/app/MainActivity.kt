package com.samvadguru.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import com.samvadguru.app.data.FavoritesManager
import com.samvadguru.app.model.Category
import com.samvadguru.app.ui.screens.CategoryDetailScreen
import com.samvadguru.app.ui.screens.FavoritesScreen
import com.samvadguru.app.ui.screens.FormulasScreen
import com.samvadguru.app.ui.screens.HomeScreen
import com.samvadguru.app.ui.theme.AmoledBackground
import com.samvadguru.app.ui.theme.CardSurface
import com.samvadguru.app.ui.theme.RoseCoral
import com.samvadguru.app.ui.theme.SamvadGuruTheme
import com.samvadguru.app.ui.theme.TextPrimary
import com.samvadguru.app.ui.theme.TextSecondary

private data class NavTab(
    val label: String,
    val icon: ImageVector
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val favoritesManager = FavoritesManager(applicationContext)

        setContent {
            SamvadGuruTheme {
                SamvadGuruApp(favoritesManager = favoritesManager)
            }
        }
    }
}

@Composable
private fun SamvadGuruApp(favoritesManager: FavoritesManager) {
    var selectedTab by remember { mutableIntStateOf(0) }
    var selectedCategory by remember { mutableStateOf<Category?>(null) }
    var favoriteIds by remember { mutableStateOf(favoritesManager.getFavoriteIds()) }

    val tabs = remember {
        listOf(
            NavTab("मुख्य", Icons.Rounded.Home),
            NavTab("फॉर्म्युले", Icons.Rounded.Psychology),
            NavTab("आवडते", Icons.Rounded.Bookmark)
        )
    }

    val onToggleFavorite: (String) -> Unit = { tipId ->
        favoriteIds = favoritesManager.toggleFavorite(tipId)
    }

    BackHandler(enabled = selectedCategory != null) {
        selectedCategory = null
    }

    Scaffold(
        containerColor = AmoledBackground,
        bottomBar = {
            if (selectedCategory == null) {
                NavigationBar(containerColor = CardSurface) {
                    tabs.forEachIndexed { index, tab ->
                        NavigationBarItem(
                            selected = selectedTab == index,
                            onClick = { selectedTab = index },
                            icon = {
                                Icon(
                                    imageVector = tab.icon,
                                    contentDescription = tab.label
                                )
                            },
                            label = { Text(text = tab.label) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = RoseCoral,
                                selectedTextColor = RoseCoral,
                                unselectedIconColor = TextSecondary,
                                unselectedTextColor = TextSecondary,
                                indicatorColor = RoseCoral.copy(alpha = 0.14f)
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            val category = selectedCategory
            if (category != null) {
                CategoryDetailScreen(
                    category = category,
                    favoriteIds = favoriteIds,
                    onToggleFavorite = onToggleFavorite,
                    onBack = { selectedCategory = null }
                )
            } else {
                when (selectedTab) {
                    0 -> HomeScreen(
                        favoriteIds = favoriteIds,
                        onToggleFavorite = onToggleFavorite,
                        onCategoryClick = { selectedCategory = it }
                    )
                    1 -> FormulasScreen(
                        favoriteIds = favoriteIds,
                        onToggleFavorite = onToggleFavorite
                    )
                    2 -> FavoritesScreen(
                        favoriteIds = favoriteIds,
                        onToggleFavorite = onToggleFavorite
                    )
                }
            }
        }
    }
}
