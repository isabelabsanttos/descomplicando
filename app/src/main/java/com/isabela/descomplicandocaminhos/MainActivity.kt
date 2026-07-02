package com.isabela.descomplicandocaminhos

import android.content.pm.ActivityInfo
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.isabela.descomplicandocaminhos.theme.DescomplicandoCaminhosTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)

    // Force portrait orientation for elderly visual stability
    requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT

    enableEdgeToEdge()
    setContent {
      DescomplicandoCaminhosTheme { Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) { MainNavigation() } }
    }
  }
}
