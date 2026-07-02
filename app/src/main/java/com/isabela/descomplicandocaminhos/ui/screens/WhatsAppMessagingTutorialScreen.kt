package com.isabela.descomplicandocaminhos.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.isabela.descomplicandocaminhos.theme.GoldYellow
import com.isabela.descomplicandocaminhos.theme.PrimaryBlue

@Composable
fun WhatsAppMessagingTutorialScreen(onBackClick: () -> Unit) {
  var activeTab by remember { mutableStateOf(0) } // 0 = Enviar Texto, 1 = Enviar Áudio
  var currentStep by remember { mutableStateOf(0) }

  val textSteps = listOf(
    "1. Procure pelo ícone verde do WhatsApp (💬) e abra-o. Toque no nome da pessoa para abrir a conversa.",
    "2. Toque na barra branca escrita 'Mensagem' que fica no final da tela. O teclado virtual vai subir.",
    "3. Digite a sua mensagem com calma.",
    "4. Para enviar, dê um toque no botão redondo verde com um aviãozinho de papel (➡️) que aparece no canto direito da barra de texto."
  )

  val audioSteps = listOf(
    "1. Abra a conversa com o seu contato no WhatsApp.",
    "2. Procure o ícone de microfone (🎤) no círculo verde, no canto inferior direito.",
    "3. Mantenha o dedo apertado sobre o microfone (🎤) e comece a falar. NÃO solte o dedo enquanto estiver falando!",
    "4. Assim que terminar de falar, solte o dedo. O áudio será enviado na mesma hora!",
    "5. Dica Especial: Se a mensagem for longa, arraste o dedo para CIMA (em direção ao cadeado 🔒) para falar sem precisar ficar apertando."
  )

  val steps = if (activeTab == 0) textSteps else audioSteps

  // Reset steps on tab change
  LaunchedEffect(activeTab) {
    currentStep = 0
  }

  Column(
    modifier = Modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background)
      .padding(16.dp)
      .verticalScroll(rememberScrollState()),
    horizontalAlignment = Alignment.CenterHorizontally
  ) {
    // Header
    Row(
      modifier = Modifier.fillMaxWidth(),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween
    ) {
      Button(
        onClick = onBackClick,
        colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
        modifier = Modifier.height(55.dp),
        shape = RoundedCornerShape(12.dp)
      ) {
        Text("Voltar", fontSize = 18.sp, color = Color.White, fontWeight = FontWeight.Bold)
      }

      Text(
        "Como usar WhatsApp",
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.weight(1f),
        textAlign = TextAlign.End
      )
    }

    Spacer(modifier = Modifier.height(20.dp))

    // Tab buttons
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
      Button(
        onClick = { activeTab = 0 },
        modifier = Modifier
          .weight(1f)
          .height(75.dp),
        colors = ButtonDefaults.buttonColors(
          containerColor = if (activeTab == 0) GoldYellow else MaterialTheme.colorScheme.surface,
          contentColor = if (activeTab == 0) Color.Black else MaterialTheme.colorScheme.primary
        ),
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary)
      ) {
        Text(
          "💬\nEnviar Mensagem",
          fontSize = 18.sp,
          fontWeight = FontWeight.Bold,
          textAlign = TextAlign.Center,
          lineHeight = 22.sp
        )
      }

      Button(
        onClick = { activeTab = 1 },
        modifier = Modifier
          .weight(1f)
          .height(75.dp),
        colors = ButtonDefaults.buttonColors(
          containerColor = if (activeTab == 1) GoldYellow else MaterialTheme.colorScheme.surface,
          contentColor = if (activeTab == 1) Color.Black else MaterialTheme.colorScheme.primary
        ),
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary)
      ) {
        Text(
          "🎤\nEnviar Áudio",
          fontSize = 18.sp,
          fontWeight = FontWeight.Bold,
          textAlign = TextAlign.Center,
          lineHeight = 22.sp
        )
      }
    }

    Spacer(modifier = Modifier.height(24.dp))

    // Step display card
    Card(
      colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
      shape = RoundedCornerShape(18.dp),
      border = BorderStroke(3.dp, MaterialTheme.colorScheme.primary),
      modifier = Modifier
        .fillMaxWidth()
        .heightIn(min = 220.dp)
    ) {
      Column(
        modifier = Modifier
          .padding(20.dp)
          .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
      ) {
        Text(
          "PASSO ${currentStep + 1} DE ${steps.size}",
          fontSize = 16.sp,
          fontWeight = FontWeight.Bold,
          color = MaterialTheme.colorScheme.secondary,
          textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
          text = steps[currentStep],
          fontSize = 24.sp,
          fontWeight = FontWeight.Medium,
          lineHeight = 32.sp,
          color = MaterialTheme.colorScheme.onSurface,
          textAlign = TextAlign.Center
        )
      }
    }

    Spacer(modifier = Modifier.height(24.dp))

    // Navigation buttons
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween
    ) {
      Button(
        onClick = { if (currentStep > 0) currentStep-- },
        enabled = currentStep > 0,
        modifier = Modifier
          .weight(1f)
          .height(65.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(containerColor = PrimaryBlue)
      ) {
        Text("← Anterior", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White)
      }

      Spacer(modifier = Modifier.width(16.dp))

      Button(
        onClick = { if (currentStep < steps.size - 1) currentStep++ },
        enabled = currentStep < steps.size - 1,
        modifier = Modifier
          .weight(1f)
          .height(65.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(
          containerColor = if (currentStep < steps.size - 1) GoldYellow else Color.LightGray
        )
      ) {
        Text(
          text = if (currentStep == steps.size - 1) "Fim" else "Próximo →",
          fontSize = 18.sp,
          fontWeight = FontWeight.Bold,
          color = if (currentStep == steps.size - 1) Color.DarkGray else Color.Black
        )
      }
    }

    Spacer(modifier = Modifier.height(30.dp))

    Text(
      text = "Dica: Falar por áudio é muito prático e rápido! Pratique segurar o botão com firmeza.",
      fontSize = 18.sp,
      lineHeight = 24.sp,
      color = MaterialTheme.colorScheme.onBackground,
      textAlign = TextAlign.Center,
      modifier = Modifier.padding(horizontal = 8.dp)
    )
  }
}
