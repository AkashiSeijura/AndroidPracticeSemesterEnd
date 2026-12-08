package ru.urfu.android.practice_semester_end

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.core.view.WindowCompat
import ru.urfu.android.practice_semester_end.presentation.MainScreen
import ru.urfu.android.practice_semester_end.ui.theme.PracticeSemesterEndTheme

private const val DARK_THEME_KEY = "dark_theme"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val preferences = getPreferences(MODE_PRIVATE)

        setContent {
            var preferredDarkTheme by remember {
                mutableStateOf(
                    if (preferences.contains(DARK_THEME_KEY)) {
                        preferences.getBoolean(DARK_THEME_KEY, false)
                    } else {
                        null
                    }
                )
            }
            val darkTheme = preferredDarkTheme ?: isSystemInDarkTheme()

            SideEffect {
                WindowCompat.getInsetsController(window, window.decorView).apply {
                    isAppearanceLightStatusBars = !darkTheme
                    isAppearanceLightNavigationBars = !darkTheme
                }
            }

            PracticeSemesterEndTheme(darkTheme = darkTheme) {
                MainScreen(
                    darkTheme = darkTheme,
                    onDarkThemeChange = { enabled ->
                        preferences.edit().putBoolean(DARK_THEME_KEY, enabled).apply()
                        preferredDarkTheme = enabled
                    },
                )
            }
        }
    }
}
