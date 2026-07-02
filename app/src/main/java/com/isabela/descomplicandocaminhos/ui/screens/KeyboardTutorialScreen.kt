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
import com.isabela.descomplicandocaminhos.theme.GoldYellow
import com.isabela.descomplicandocaminhos.theme.PrimaryBlue

@Composable
fun KeyboardTutorialScreen(onBackClick: () -> Unit) {
  var typedText by remember { mutableStateOf("") }
  var isShiftActive by remember { mutableStateOf(true) }

  val rows = listOf(
    listOf("Q", "W", "E", "R", "T", "Y", "U", "I", "O", "P"),
    listOf("A", "S", "D", "F", "G", "H", "J", "K", "L"),
    listOf("Z", "X", "C", "V", "B", "N", "M")
  )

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
        "Teclado Virtual",
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.weight(1f),
        textAlign = TextAlign.End
      )
    }

    Spacer(modifier = Modifier.height(16.dp))

    // Instuctions Card
    Card(
      colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.15f)),
      shape = RoundedCornerShape(16.dp),
      modifier = Modifier.fillMaxWidth()
    ) {
      Column(modifier = Modifier.padding(16.dp)) {
        Text(
          "Como usar o teclado:",
          fontSize = 20.sp,
          fontWeight = FontWeight.Bold,
          color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
          "1. Toque nas letras para escrever.\n" +
          "2. Use ⇧ (Seta) para ligar/desligar letras MAIÚSCULAS.\n" +
          "3. Use ⌫ (Apagar) para corrigir o último caractere.",
          fontSize = 18.sp,
          lineHeight = 24.sp,
          color = MaterialTheme.colorScheme.onBackground
        )
      }
    }

    Spacer(modifier = Modifier.height(16.dp))

    // Display Area
    Surface(
      modifier = Modifier
        .fillMaxWidth()
        .height(120.dp),
      color = Color.White,
      shape = RoundedCornerShape(12.dp),
      border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary)
    ) {
      Box(
        modifier = Modifier
          .fillMaxSize()
          .padding(12.dp)
      ) {
        if (typedText.isEmpty()) {
          Text(
            "Toque nas letras abaixo para testar...",
            color = Color.Gray,
            fontSize = 20.sp,
            modifier = Modifier.align(Alignment.Center)
          )
        } else {
          Text(
            typedText,
            color = Color.Black,
            fontSize = 26.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.align(Alignment.TopStart)
          )
        }
      }
    }

    Spacer(modifier = Modifier.height(16.dp))

    // Simulated Keyboard Layout
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.05f), RoundedCornerShape(16.dp))
        .padding(8.dp),
      verticalArrangement = Arrangement.spacedBy(8.dp),
      horizontalAlignment = Alignment.CenterHorizontally
    ) {
      rows.forEach { row ->
        Row(
          horizontalArrangement = Arrangement.spacedBy(6.dp),
          modifier = Modifier.fillMaxWidth()
        ) {
          row.forEach { char ->
            val keyText = if (isShiftActive) char.uppercase() else char.lowercase()
            Button(
              onClick = { typedText += keyText },
              modifier = Modifier
                .weight(1f)
                .height(60.dp),
              shape = RoundedCornerShape(8.dp),
              colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.surface),
              border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)),
              contentPadding = PaddingValues(0.dp)
            ) {
              Text(
                text = keyText,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
              )
            }
          }
        }
      }

      // Bottom control row (Shift, Space, Backspace)
      Row(
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        modifier = Modifier.fillMaxWidth()
      ) {
        // Shift Key
        Button(
          onClick = { isShiftActive = !isShiftActive },
          modifier = Modifier
            .weight(1.8f)
            .height(60.dp),
          shape = RoundedCornerShape(8.dp),
          colors = ButtonDefaults.buttonColors(
            containerColor = if (isShiftActive) GoldYellow else MaterialTheme.colorScheme.surface
          ),
          border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.5f))
        ) {
          Text(
            "⇧ MAIÚS",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = if (isShiftActive) Color.Black else MaterialTheme.colorScheme.primary
          )
        }

        // Space Key
        Button(
          onClick = { typedText += " " },
          modifier = Modifier
            .weight(3.5f)
            .height(60.dp),
          shape = RoundedCornerShape(8.dp),
          colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.surface),
          border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.5f))
        ) {
          Text("Espaço", fontSize = 18.sp, color = MaterialTheme.colorScheme.primary)
        }

        // Backspace Key
        Button(
          onClick = { if (typedText.isNotEmpty()) typedText = typedText.substring(0, typedText.length - 1) },
          modifier = Modifier
            .weight(1.8f)
            .height(60.dp),
          shape = RoundedCornerShape(8.dp),
          colors = ButtonDefaults.buttonColors(containerColor = AlertRed),
        ) {
          Text("⌫", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color.White)
        }
      }

      // Clear all
      Button(
        onClick = { typedText = "" },
        modifier = Modifier
          .fillMaxWidth()
          .height(55.dp),
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color.DarkGray)
      ) {
        Text("Limpar Tudo", fontSize = 18.sp, color = Color.White, fontWeight = FontWeight.Bold)
      }
    }
  }
}
