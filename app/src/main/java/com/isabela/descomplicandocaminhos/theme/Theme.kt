package com.isabela.descomplicandocaminhos.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
  primary = GoldYellow,
  secondary = LightBlueBg,
  tertiary = AlertOrange,
  background = DeepNavy,
  surface = DarkCharcoal,
  onPrimary = DeepNavy,
  onSecondary = DeepNavy,
  onTertiary = DeepNavy,
  onBackground = SoftCream,
  onSurface = SoftCream
)

private val LightColorScheme = lightColorScheme(
  primary = PrimaryBlue,
  secondary = PrimaryLightBlue,
  tertiary = GoldYellow,
  background = SoftCream,
  surface = Color.White,
  onPrimary = Color.White,
  onSecondary = Color.White,
  onTertiary = DeepNavy,
  onBackground = DeepNavy,
  onSurface = DeepNavy
)

@Composable
fun DescomplicandoCaminhosTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  // Disable dynamic color by default to guarantee high-contrast accessible colors
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  val colorScheme =
    when {
      dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
        val context = LocalContext.current
        if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
      }
      darkTheme -> DarkColorScheme
      else -> LightColorScheme
    }

  MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}
