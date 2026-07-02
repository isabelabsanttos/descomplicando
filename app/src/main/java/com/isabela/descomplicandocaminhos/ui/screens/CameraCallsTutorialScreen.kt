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
fun CameraCallsTutorialScreen(onBackClick: () -> Unit) {
  var activeTab by remember { mutableStateOf(0) } // 0 = Câmera, 1 = Ligações
  var currentStep by remember { mutableStateOf(0) }

  val cameraSteps = listOf(
    "1. Procure e toque no ícone da Câmera (📷) na tela inicial do seu celular.",
    "2. Aponte o celular em direção à pessoa, animal ou paisagem que deseja fotografar.",
    "3. Segure firme o celular e dê um toque no botão redondo BRANCO (ou cinza grande) no centro inferior.",
    "4. Dica: Se quiser tirar uma foto de si mesmo (Selfie), toque no ícone de duas setas redondas (🔄) para girar a câmera."
  )

  val callsSteps = listOf(
    "1. Procure e toque no ícone do Telefone (📞 geralmente verde) na tela do seu celular.",
    "2. Toque no ícone de teclado ou discador (pontinhos organizados como teclado) para ver os números.",
    "3. Digite o número da pessoa que você deseja ligar (inclua o DDD se for fora da sua cidade).",
    "4. Para começar a ligar, toque no botão redondo VERDE que tem um desenho de telefone (📞).",
    "5. Para terminar a ligação, toque no botão redondo VERMELHO (com o telefone virado para baixo)."
  )

  val steps = if (activeTab == 0) cameraSteps else callsSteps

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
        "Câmera e Chamadas",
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
          "📷\nTirar Foto",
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
          "📞\nFazer Ligação",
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
      text = "Dica: Você pode tirar fotos da família, receitas ou comprovantes e depois compartilhar com os amigos!",
      fontSize = 18.sp,
      lineHeight = 24.sp,
      color = MaterialTheme.colorScheme.onBackground,
      textAlign = TextAlign.Center,
      modifier = Modifier.padding(horizontal = 8.dp)
    )
  }
}
