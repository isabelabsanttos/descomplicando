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
import com.isabela.descomplicandocaminhos.theme.AlertRed
import com.isabela.descomplicandocaminhos.theme.AlertOrange
import com.isabela.descomplicandocaminhos.theme.PrimaryBlue

@Composable
fun SecurityAlertScreen(onBackClick: () -> Unit) {
  var activeTab by remember { mutableStateOf(0) } // 0 = Links, 1 = Ligações
  var currentStep by remember { mutableStateOf(0) }

  val linkSteps = listOf(
    "⚠️ REGRA DE OURO: Nunca clique em links azuis (sites) enviados por pessoas desconhecidas ou mensagens suspeitas!",
    "💬 Mensagens de prêmios, sorteios ou entregas atrasadas dos Correios quase sempre são GOLPES.",
    "🚫 Se o link pedir para você digitar seu CPF, senha ou dados pessoais, FECHE a página na mesma hora.",
    "🛡️ Dica: Se estiver em dúvida se é verdade, pergunte para um filho, neto ou pessoa de sua total confiança antes de clicar."
  )

  val callSteps = listOf(
    "⚠️ REGRA DE OURO: O seu banco NUNCA liga pedindo sua senha ou pedindo para fazer um PIX/transferência!",
    "📞 O Golpe da Falsa Central: Alguém liga dizendo que seu cartão foi clonado ou que há uma compra suspeita na sua conta.",
    "🚨 Eles tentam te assustar para fazer você transferir dinheiro para uma 'conta segura'. Isso é mentira!",
    "❌ O QUE FAZER: Desligue o telefone na hora! Não passe nenhum dado.",
    "💳 Dica: Pegue o seu cartão físico do banco, veja o número oficial de atendimento escrito no verso dele e ligue para confirmar."
  )

  val steps = if (activeTab == 0) linkSteps else callSteps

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
    // Header with Red Alert warning bar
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
        "Alerta de Segurança",
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        color = AlertRed,
        modifier = Modifier.weight(1f),
        textAlign = TextAlign.End
      )
    }

    Spacer(modifier = Modifier.height(20.dp))

    // Alert Banner Card
    Card(
      colors = CardDefaults.cardColors(containerColor = AlertRed),
      shape = RoundedCornerShape(16.dp),
      modifier = Modifier.fillMaxWidth()
    ) {
      Row(
        modifier = Modifier.padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        Text(
          "🚨",
          fontSize = 36.sp,
          modifier = Modifier.padding(end = 12.dp)
        )
        Text(
          "Cuidado com os Golpistas! Proteja suas senhas e seu dinheiro.",
          fontSize = 20.sp,
          fontWeight = FontWeight.Bold,
          color = Color.White,
          lineHeight = 26.sp
        )
      }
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
          .height(85.dp),
        colors = ButtonDefaults.buttonColors(
          containerColor = if (activeTab == 0) AlertOrange else MaterialTheme.colorScheme.surface,
          contentColor = if (activeTab == 0) Color.White else MaterialTheme.colorScheme.primary
        ),
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(2.dp, AlertRed)
      ) {
        Text(
          "🔗\nLinks Suspeitos",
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
          .height(85.dp),
        colors = ButtonDefaults.buttonColors(
          containerColor = if (activeTab == 1) AlertOrange else MaterialTheme.colorScheme.surface,
          contentColor = if (activeTab == 1) Color.White else MaterialTheme.colorScheme.primary
        ),
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(2.dp, AlertRed)
      ) {
        Text(
          "📞\nLigações Falsas",
          fontSize = 18.sp,
          fontWeight = FontWeight.Bold,
          textAlign = TextAlign.Center,
          lineHeight = 22.sp
        )
      }
    }

    Spacer(modifier = Modifier.height(24.dp))

    // Step display card with warning borders
    Card(
      colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
      shape = RoundedCornerShape(18.dp),
      border = BorderStroke(3.dp, AlertRed),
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
          "DICA ${currentStep + 1} DE ${steps.size}",
          fontSize = 16.sp,
          fontWeight = FontWeight.Bold,
          color = AlertRed,
          textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
          text = steps[currentStep],
          fontSize = 24.sp,
          fontWeight = FontWeight.Bold,
          lineHeight = 34.sp,
          color = Color.Black,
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
          containerColor = if (currentStep < steps.size - 1) AlertOrange else Color.LightGray
        )
      ) {
        Text(
          text = if (currentStep == steps.size - 1) "Entendido" else "Próxima →",
          fontSize = 18.sp,
          fontWeight = FontWeight.Bold,
          color = Color.White
        )
      }
    }

    Spacer(modifier = Modifier.height(30.dp))

    // Huge Warning Summary
    Text(
      text = "Lembre-se sempre: Bancos nunca pedem senhas ou transferências por telefone. Em caso de dúvida, desligue!",
      fontSize = 20.sp,
      fontWeight = FontWeight.Bold,
      lineHeight = 28.sp,
      color = AlertRed,
      textAlign = TextAlign.Center,
      modifier = Modifier.padding(horizontal = 8.dp)
    )
  }
}
