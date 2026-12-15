package com.yuno

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun EditsGoScreen(contentPadding: PaddingValues) {
    Column(
        Modifier.fillMaxSize().background(Color.Black).padding(contentPadding).padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(Modifier.height(60.dp))
        Text("✨ Edits Go", color = Color.White, fontSize = 36.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(16.dp))
        Text("Crea tu próximo video", color = Color.Gray, fontSize = 16.sp)
        Spacer(Modifier.height(32.dp))
        Box(
            Modifier.background(Color(0xFF1C1C1E)).padding(20.dp),
        ) {
            Text("Nuevo video · Editar foto · Asistente IA", color = Color.White, fontSize = 15.sp)
        }
    }
}
