package com.isabela.descomplicandocaminhos

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.isabela.descomplicandocaminhos.ui.main.MainScreen
import com.isabela.descomplicandocaminhos.ui.screens.CameraCallsTutorialScreen
import com.isabela.descomplicandocaminhos.ui.screens.KeyboardTutorialScreen
import com.isabela.descomplicandocaminhos.ui.screens.PhoneSettingsTutorialScreen
import com.isabela.descomplicandocaminhos.ui.screens.SecurityAlertScreen
import com.isabela.descomplicandocaminhos.ui.screens.WhatsAppMessagingTutorialScreen
import com.isabela.descomplicandocaminhos.ui.screens.WhatsAppVideoCallTutorialScreen

@Composable
fun MainNavigation() {
  val backStack = rememberNavBackStack(Main)

  NavDisplay(
    backStack = backStack,
    onBack = { backStack.removeLastOrNull() },
    entryProvider =
      entryProvider {
        entry<Main> {
          MainScreen(
            onItemClick = { navKey -> backStack.add(navKey) },
            modifier = Modifier.safeDrawingPadding().padding(16.dp)
          )
        }
        entry<KeyboardTutorial> {
          KeyboardTutorialScreen(onBackClick = { backStack.removeLastOrNull() })
        }
        entry<PhoneSettingsTutorial> {
          PhoneSettingsTutorialScreen(onBackClick = { backStack.removeLastOrNull() })
        }
        entry<CameraCallsTutorial> {
          CameraCallsTutorialScreen(onBackClick = { backStack.removeLastOrNull() })
        }
        entry<WhatsAppMessagingTutorial> {
          WhatsAppMessagingTutorialScreen(onBackClick = { backStack.removeLastOrNull() })
        }
        entry<WhatsAppVideoCallTutorial> {
          WhatsAppVideoCallTutorialScreen(onBackClick = { backStack.removeLastOrNull() })
        }
        entry<SecurityAlert> {
          SecurityAlertScreen(onBackClick = { backStack.removeLastOrNull() })
        }
      },
  )
}
