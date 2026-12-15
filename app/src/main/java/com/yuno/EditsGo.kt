package com.yuno

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun EditsGoScreen(contentPadding: PaddingValues) {
    Column(
        Modifier.fillMaxSize().background(Color.Black)
            .verticalScroll(rememberScrollState())
            .padding(contentPadding).padding(20.dp),
    ) {
        Text("Listo cuando quieras", color = Color.Gray, fontSize = 14.sp)
        Text("Crea tu próximo video", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(20.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Box(
                Modifier.weight(1f).clip(RoundedCornerShape(24.dp)).background(Color(0xFF1C1C1E))
                    .clickable { }.padding(24.dp),
                contentAlignment = Alignment.Center,
            ) { Text("＋\nNuevo video", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold) }
            Box(
                Modifier.weight(1f).clip(RoundedCornerShape(24.dp)).background(Color(0xFF1C1C1E))
                    .clickable { }.padding(24.dp),
                contentAlignment = Alignment.Center,
            ) { Text("🖼\nEditar foto", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold) }
        }
        Spacer(Modifier.height(16.dp))
        Box(
            Modifier.fillMaxWidth().clip(RoundedCornerShape(24.dp)).background(Color(0xFF1C1C1E))
                .clickable { }.padding(20.dp),
        ) {
            Column {
                Text("✨ Asistente IA", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text("Guiones, subtítulos y ayuda para editar", color = Color.Gray, fontSize = 13.sp)
            }
        }
        Spacer(Modifier.height(24.dp))
        listOf(
            listOf("AutoCut", "Retocar", "Herramientas de foto"),
            listOf("Filma y graba", "Mejora automática", "Creador de portadas"),
            listOf("Subtítulos automáticos", "Quitar fondo", "Ajustar velocidad"),
        ).forEach { row ->
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                row.forEach { label ->
                    Box(
                        Modifier.weight(1f).clip(RoundedCornerShape(20.dp)).background(Color(0xFF1C1C1E))
                            .clickable { }.padding(vertical = 20.dp, horizontal = 8.dp),
                        contentAlignment = Alignment.Center,
                    ) { Text(label, color = Color.White, fontSize = 13.sp) }
                }
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}
