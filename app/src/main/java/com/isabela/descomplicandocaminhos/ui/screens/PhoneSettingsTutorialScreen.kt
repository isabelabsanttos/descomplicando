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
fun PhoneSettingsTutorialScreen(onBackClick: () -> Unit) {
  var activeTab by remember { mutableStateOf(0) } // 0 = Letra, 1 = Wi-Fi
  var currentStep by remember { mutableStateOf(0) }

  val fontSteps = listOf(
    "1. Procure no celular o aplicativo de Configurações (⚙️ Ajustes).",
    "2. Role a lista e toque na opção 'Tela', 'Visor' ou 'Acessibilidade'.",
    "3. Procure por 'Tamanho da fonte' ou 'Tamanho do texto' e dê um toque.",
    "4. Deslize a bolinha azul ou verde para o lado DIREITO para deixar a letra bem grande!"
  )

  val wifiSteps = listOf(
    "1. Arrasta o seu dedo no topo da tela do celular de CIMA para BAIXO.",
    "2. Toque e segure o dedo no desenho do Wi-Fi (📶 ondas de sinal) por 2 segundos.",
    "3. Ative o Wi-Fi tocando na chavinha (ela deve ficar azul ou verde).",
    "4. Toque no nome da sua internet sem fio (ex: o nome da sua rede doméstica).",
    "5. Use o teclado virtual para digitar a senha e toque no botão 'Conectar' ou 'Confirmar'."
  )

  val steps = if (activeTab == 0) fontSteps else wifiSteps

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
        "Ajustes do Celular",
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.weight(1f),
        textAlign = TextAlign.End
      )
    }

    Spacer(modifier = Modifier.height(20.dp))

    // Big tab selection buttons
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
          "🔎\nLetra Grande",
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
          "📶\nLigar Wi-Fi",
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
        // Step indicator label
        Text(
          "PASSO ${currentStep + 1} DE ${steps.size}",
          fontSize = 16.sp,
          fontWeight = FontWeight.Bold,
          color = MaterialTheme.colorScheme.secondary,
          textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Step description (Huge and readable!)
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

    // Navigation buttons inside steps
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween
    ) {
      // Back Step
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

      // Next Step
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

    // Helpful status tip
    Text(
      text = "Dica: Você pode rever estes passos sempre que precisar de ajuda com seu celular!",
      fontSize = 18.sp,
      lineHeight = 24.sp,
      color = MaterialTheme.colorScheme.onBackground,
      textAlign = TextAlign.Center,
      modifier = Modifier.padding(horizontal = 8.dp)
    )
  }
}
