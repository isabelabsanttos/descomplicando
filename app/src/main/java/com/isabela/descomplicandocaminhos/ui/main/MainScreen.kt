package com.isabela.descomplicandocaminhos.ui.main

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation3.runtime.NavKey
import com.isabela.descomplicandocaminhos.CameraCallsTutorial
import com.isabela.descomplicandocaminhos.KeyboardTutorial
import com.isabela.descomplicandocaminhos.PhoneSettingsTutorial
import com.isabela.descomplicandocaminhos.SecurityAlert
import com.isabela.descomplicandocaminhos.WhatsAppMessagingTutorial
import com.isabela.descomplicandocaminhos.WhatsAppVideoCallTutorial
import com.isabela.descomplicandocaminhos.theme.AlertRed
import com.isabela.descomplicandocaminhos.theme.GoldYellow
import com.isabela.descomplicandocaminhos.theme.PrimaryBlue
import com.isabela.descomplicandocaminhos.theme.SuccessGreen

@Composable
fun MainScreen(
  onItemClick: (NavKey) -> Unit,
  modifier: Modifier = Modifier
) {
  Column(
    modifier = modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background)
      .verticalScroll(rememberScrollState()),
    horizontalAlignment = Alignment.CenterHorizontally
  ) {
    // App Header
    Text(
      text = "Caminhos Digitais",
      fontSize = 32.sp,
      fontWeight = FontWeight.Bold,
      color = MaterialTheme.colorScheme.primary,
      textAlign = TextAlign.Center
    )
    Text(
      text = "Guia Prático de Aprendizado",
      fontSize = 18.sp,
      color = MaterialTheme.colorScheme.secondary,
      textAlign = TextAlign.Center,
      modifier = Modifier.padding(top = 4.dp)
    )

    Spacer(modifier = Modifier.height(24.dp))

    // MODULE 1: Primeiros Passos
    ModuleSection(title = "MÓDULO 1: Primeiros Passos", borderColor = PrimaryBlue) {
      MenuButton(
        title = "⌨️ Teclado Virtual",
        description = "Aprenda a digitar e usar letras maiúsculas",
        onClick = { onItemClick(KeyboardTutorial) }
      )
      Spacer(modifier = Modifier.height(12.dp))
      MenuButton(
        title = "⚙️ Ajustes do Celular",
        description = "Aumentar a letra e conectar no Wi-Fi",
        onClick = { onItemClick(PhoneSettingsTutorial) }
      )
      Spacer(modifier = Modifier.height(12.dp))
      MenuButton(
        title = "📷 Câmera e Chamadas",
        description = "Tirar fotos e fazer ligações de voz",
        onClick = { onItemClick(CameraCallsTutorial) }
      )
    }

    Spacer(modifier = Modifier.height(24.dp))

    // MODULE 2: Comunicação (WhatsApp)
    ModuleSection(title = "MÓDULO 2: Comunicação", borderColor = SuccessGreen) {
      MenuButton(
        title = "💬 Conversar no WhatsApp",
        description = "Enviar mensagens de texto e áudio",
        onClick = { onItemClick(WhatsAppMessagingTutorial) }
      )
      Spacer(modifier = Modifier.height(12.dp))
      MenuButton(
        title = "📹 Chamadas de Vídeo",
        description = "Iniciar e atender ligações por vídeo",
        onClick = { onItemClick(WhatsAppVideoCallTutorial) }
      )
    }

    Spacer(modifier = Modifier.height(24.dp))

    // MODULE 3: Segurança Digital (Contra Golpes)
    ModuleSection(title = "MÓDULO 3: Segurança Digital", borderColor = AlertRed) {
      MenuButton(
        title = "🚨 Cuidado Contra Golpes",
        description = "Dicas contra links e ligações falsas",
        onClick = { onItemClick(SecurityAlert) },
        isWarning = true
      )
    }

    Spacer(modifier = Modifier.height(40.dp))
  }
}

@Composable
fun ModuleSection(
  title: String,
  borderColor: Color,
  content: @Composable ColumnScope.() -> Unit
) {
  Card(
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    shape = RoundedCornerShape(18.dp),
    border = BorderStroke(3.dp, borderColor),
    modifier = Modifier.fillMaxWidth()
  ) {
    Column(
      modifier = Modifier.padding(16.dp),
      horizontalAlignment = Alignment.CenterHorizontally
    ) {
      Text(
        text = title,
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold,
        color = borderColor,
        textAlign = TextAlign.Center,
        modifier = Modifier.padding(bottom = 12.dp)
      )
      content()
    }
  }
}

@Composable
fun MenuButton(
  title: String,
  description: String,
  onClick: () -> Unit,
  isWarning: Boolean = false
) {
  Button(
    onClick = onClick,
    modifier = Modifier
      .fillMaxWidth()
      .heightIn(min = 85.dp),
    colors = ButtonDefaults.buttonColors(
      containerColor = if (isWarning) AlertRed else GoldYellow,
      contentColor = if (isWarning) Color.White else Color.Black
    ),
    shape = RoundedCornerShape(14.dp),
    contentPadding = PaddingValues(16.dp)
  ) {
    Column(
      modifier = Modifier.fillMaxWidth(),
      horizontalAlignment = Alignment.Start
    ) {
      Text(
        text = title,
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold,
        color = if (isWarning) Color.White else Color.Black
      )
      Spacer(modifier = Modifier.height(4.dp))
      Text(
        text = description,
        fontSize = 16.sp,
        fontWeight = FontWeight.Medium,
        color = if (isWarning) Color.White.copy(alpha = 0.85f) else Color.DarkGray
      )
    }
  }
}
