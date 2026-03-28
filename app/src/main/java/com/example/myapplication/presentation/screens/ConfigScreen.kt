package com.example.myapplication.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material3.*
import com.example.myapplication.presentation.model.GameConfig

@Composable
fun ConfigScreen(onStartMatch: (GameConfig) -> Unit) {
    var maxSets by remember { mutableStateOf(1) }
    var gamesPerSet by remember { mutableStateOf(4) }
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),  // Fondo negro puro
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Configuration",
                style = MaterialTheme.typography.titleSmall,
                textAlign = TextAlign.Center,
                fontSize = 14.sp,
                color = Color.White
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // Selector de número de sets
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = { if (maxSets > 1) maxSets-- },
                    modifier = Modifier.size(36.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF00FF00),  // Verde brillante
                        contentColor = Color.Black
                    )
                ) {
                    Text("-", fontSize = 14.sp, textAlign = TextAlign.Center, color = Color.Black)
                }
                
                Box(
                    modifier = Modifier.width(80.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "$maxSets sets",
                        style = MaterialTheme.typography.bodyMedium,
                        fontSize = 13.sp,
                        color = Color.White,
                        textAlign = TextAlign.Center
                    )
                }
                
                Button(
                    onClick = { if (maxSets < 5) maxSets++ },
                    modifier = Modifier.size(36.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF00FF00),  // Verde brillante
                        contentColor = Color.Black
                    )
                ) {
                    Text("+", fontSize = 14.sp, textAlign = TextAlign.Center, color = Color.Black)
                }
            }
            
            Spacer(modifier = Modifier.height(6.dp))
            
            // Selector de games por set
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = { if (gamesPerSet > 1) gamesPerSet-- },
                    modifier = Modifier.size(36.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFFFFF00),  // Amarillo brillante
                        contentColor = Color.Black
                    )
                ) {
                    Text("-", fontSize = 14.sp, textAlign = TextAlign.Center, color = Color.Black)
                }
                
                Box(
                    modifier = Modifier.width(80.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "$gamesPerSet games",
                        style = MaterialTheme.typography.bodyMedium,
                        fontSize = 13.sp,
                        color = Color.White,
                        textAlign = TextAlign.Center
                    )
                }
                
                Button(
                    onClick = { if (gamesPerSet < 7) gamesPerSet++ },
                    modifier = Modifier.size(36.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFFFFF00),  // Amarillo brillante
                        contentColor = Color.Black
                    )
                ) {
                    Text("+", fontSize = 14.sp, textAlign = TextAlign.Center, color = Color.Black)
                }
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // Botón de inicio
            Button(
                onClick = { 
                    onStartMatch(GameConfig(maxSets = maxSets, gamesPerSet = gamesPerSet))
                },
                modifier = Modifier.fillMaxWidth(0.9f),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF00FFFF),  // Cyan brillante
                    contentColor = Color.Black
                )
            ) {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Start", fontSize = 12.sp, textAlign = TextAlign.Center, color = Color.Black)
                }
            }
        }
    }
}

// Preview para ver el diseño sin compilar
@androidx.wear.compose.ui.tooling.preview.WearPreviewDevices
@Composable
fun ConfigScreenPreview() {
    com.example.myapplication.presentation.theme.MyApplicationTheme {
        ConfigScreen(onStartMatch = {})
    }
}
