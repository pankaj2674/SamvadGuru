package com.samvadguru.app.data

import android.content.Context
import android.content.SharedPreferences

class FavoritesManager(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("samvadguru_prefs", Context.MODE_PRIVATE)

    companion object {
        private const val KEY_FAVORITES = "favorite_tip_ids"
    }

    fun getFavoriteIds(): Set<String> {
        return prefs.getStringSet(KEY_FAVORITES, emptySet())?.toSet() ?: emptySet()
    }

    fun toggleFavorite(tipId: String): Set<String> {
        val current = getFavoriteIds().toMutableSet()
        if (current.contains(tipId)) {
            current.remove(tipId)
        } else {
            current.add(tipId)
        }
        prefs.edit().putStringSet(KEY_FAVORITES, current).apply()
        return current
    }
}
