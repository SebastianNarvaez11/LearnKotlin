package com.sebastiannarvaez.learnjetpackcompose.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import com.sebastiannarvaez.learnjetpackcompose.ui.theme.Blue10

private val DarkColorScheme = darkColorScheme(
    primary = Blue10,
    secondary = PurpleGrey80,
    tertiary = Pink80,
    surfaceVariant = Purple10,
    background = Purple0,
    onBackground = Gray100,
    onSurface = Purple30,
    surface = Purple30,
    onSurfaceVariant = Gray30
)

private val LightColorScheme = lightColorScheme(
    primary = Blue10,
    secondary = PurpleGrey40,
    tertiary = Pink40,
    surfaceVariant = Gray50,
    background = Gray90,
    onBackground = Gray10,
    onSurface = Gray100,
    surface = Gray100,
    onSurfaceVariant = Gray30


    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */
)

@Composable
fun LearnJetpackComposeTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}