package com.ejemplo.miwalkman

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MiWalkmanApp()
        }
    }
}

@Composable
fun MiWalkmanApp() {
    var shellBlue by remember { mutableStateOf(true) }
    var isPlaying by remember { mutableStateOf(false) }
    var selectedCassette by remember { mutableStateOf("Varios") }
    var volumeLevel by remember { mutableFloatStateOf(0.7f) }

    val cassettes = listOf("Varios", "Artista 1", "Artista 2", "Mixtape 01")
    val shellColor = if (shellBlue) Color(0xFF1E5AA8) else Color(0xFF22252A)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF141619))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = "MI WALKMAN — ESTANTE DE CASETES",
            color = Color(0xFFF5F7FA),
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .height(140.dp)
                .background(Color(0xFF252830))
                .padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(cassettes) { item ->
                val active = item == selectedCassette
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(if (active) Color(0xFF3A4454) else Color(0xFF1B1E24))
                        .clickable { selectedCassette = item }
                        .padding(12.dp)
                ) {
                    Text(
                        text = "CASETTE: $item",
                        color = Color.White,
                        fontWeight = if (active) FontWeight.Bold else FontWeight.Normal
                    )
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .background(shellColor)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = if (shellBlue) "CARCASA: AZUL TPS-L2" else "CARCASA: NEGRO MATE DD",
                    color = Color.White,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )
                Button(onClick = { shellBlue = !shellBlue }) {
                    Text("Cambiar carcasa")
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF101215))
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "REPRODUCIENDO: $selectedCassette",
                        color = Color(0xFFFFC857),
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = if (isPlaying) "BOBINAS GIRANDO  •  CONTADOR 014" else "DETENIDO  •  CONTADOR 000",
                        color = Color(0xFFCBD5E1),
                        fontSize = 13.sp
                    )
                }
            }

            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "NIVELADOR DE VOLUMEN: ${(volumeLevel * 100).toInt()}%",
                    color = Color.White,
                    fontSize = 13.sp
                )
                Slider(
                    value = volumeLevel,
                    onValueChange = { volumeLevel = it }
                )
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(onClick = { isPlaying = !isPlaying }) {
                    Text(if (isPlaying) "Pausar" else "Reproducir")
                }
            }
        }
    }
}