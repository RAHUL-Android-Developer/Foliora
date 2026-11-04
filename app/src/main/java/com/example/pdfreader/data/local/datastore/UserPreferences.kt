package com.example.pdfreader.data.local.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import com.example.pdfreader.domain.model.LastRead
import com.example.pdfreader.presentation.screen.profile.ReadingStats
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import javax.inject.Inject

class UserPreferences @Inject constructor(
    private val dataStore: DataStore<Preferences>
) {
    companion object {
        private val ONBOARDING_COMPLETED = booleanPreferencesKey("onboarding_completed")
        private val IS_LOGGED_IN = booleanPreferencesKey("is_logged_in")

        private val LAST_READ_PATH = stringPreferencesKey("last_read_path")
        private val LAST_READ_PAGE = intPreferencesKey("last_read_page")
        private val LAST_READ_COUNT = intPreferencesKey("last_read_count")

        // Stats
        private val TOTAL_SECONDS = intPreferencesKey("total_reading_seconds")
        private val COMPLETED_BOOKS = stringSetPreferencesKey("completed_books")
        private const val VISITED_PREFIX = "visited_"
        private const val DAY_PREFIX = "day_"
        private const val MIN_STREAK_SECONDS = 60

        private fun pageKey(path: String) = intPreferencesKey("page_$path")
        private fun visitedKey(path: String) = stringSetPreferencesKey("$VISITED_PREFIX$path")
        private fun dayKey(date: String) = intPreferencesKey("$DAY_PREFIX$date")

        private fun dateString(cal: Calendar): String =
            SimpleDateFormat("yyyy-MM-dd", Locale.US).format(cal.time)
    }

    val onboardingCompleted: Flow<Boolean> =
        dataStore.data.map { it[ONBOARDING_COMPLETED] ?: false }

    val isLoggedIn: Flow<Boolean> =
        dataStore.data.map { it[IS_LOGGED_IN] ?: false }

    suspend fun setOnboardingCompleted() {
        dataStore.edit { it[ONBOARDING_COMPLETED] = true }
    }

    suspend fun setLoginState(value: Boolean) {
        dataStore.edit { it[IS_LOGGED_IN] = value }
    }

    // ---------- Reading progress ----------

    val lastRead: Flow<LastRead?> = dataStore.data.map { prefs ->
        val path = prefs[LAST_READ_PATH] ?: return@map null
        LastRead(
            path = path,
            page = prefs[LAST_READ_PAGE] ?: 0,
            pageCount = prefs[LAST_READ_COUNT] ?: 0
        )
    }

    suspend fun getSavedPage(path: String): Int =
        dataStore.data.first()[pageKey(path)] ?: 0

    suspend fun saveReadingProgress(path: String, page: Int, pageCount: Int) {
        dataStore.edit { prefs ->
            prefs[pageKey(path)] = page
            prefs[LAST_READ_PATH] = path
            prefs[LAST_READ_PAGE] = page
            prefs[LAST_READ_COUNT] = pageCount

            // Alag-alag pages jo padhe gaye (wapas-aage karne se double count nahi hoga)
            val visited = (prefs[visitedKey(path)] ?: emptySet()) + page.toString()
            prefs[visitedKey(path)] = visited

            // Book complete: last page tak pahunche aur 80% pages dekhe
            if (pageCount > 0 && page >= pageCount - 1 && visited.size * 5 >= pageCount * 4) {
                prefs[COMPLETED_BOOKS] = (prefs[COMPLETED_BOOKS] ?: emptySet()) + path
            }
        }
    }

    // ---------- Reading time ----------

    suspend fun addReadingSeconds(seconds: Int) {
        if (seconds <= 0) return
        val today = dateString(Calendar.getInstance())
        dataStore.edit { prefs ->
            prefs[TOTAL_SECONDS] = (prefs[TOTAL_SECONDS] ?: 0) + seconds
            val key = dayKey(today)
            prefs[key] = (prefs[key] ?: 0) + seconds
        }
    }

    // ---------- Stats for Profile ----------

    val readingStats: Flow<ReadingStats> = dataStore.data.map { prefs ->
        val pagesRead = prefs.asMap().entries
            .filter { it.key.name.startsWith(VISITED_PREFIX) }
            .sumOf { (it.value as? Set<*>)?.size ?: 0 }

        val week = Calendar.getInstance().apply {
            firstDayOfWeek = Calendar.MONDAY
            set(Calendar.DAY_OF_WEEK, Calendar.MONDAY)
        }
        val weeklyMinutes = List(7) {
            val minutes = (prefs[dayKey(dateString(week))] ?: 0) / 60
            week.add(Calendar.DAY_OF_YEAR, 1)
            minutes
        }

        val cal = Calendar.getInstance()
        fun secondsOn(c: Calendar) = prefs[dayKey(dateString(c))] ?: 0
        if (secondsOn(cal) < MIN_STREAK_SECONDS) cal.add(Calendar.DAY_OF_YEAR, -1) // aaj abhi nahi padha to kal se gino
        var streak = 0
        while (streak < 3650 && secondsOn(cal) >= MIN_STREAK_SECONDS) {
            streak++
            cal.add(Calendar.DAY_OF_YEAR, -1)
        }

        ReadingStats(
            totalMinutes = (prefs[TOTAL_SECONDS] ?: 0) / 60,
            booksCompleted = prefs[COMPLETED_BOOKS]?.size ?: 0,
            currentStreak = streak,
            pagesRead = pagesRead,
            weeklyMinutes = weeklyMinutes
        )
    }
}