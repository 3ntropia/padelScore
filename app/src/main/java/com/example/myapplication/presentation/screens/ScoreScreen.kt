package com.example.myapplication.presentation.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material3.*
import com.example.myapplication.presentation.model.PadelMatch

@Composable
fun ScoreScreen(
    match: PadelMatch,
    onReset: () -> Unit,
    onScoreUs: () -> Unit = {},
    onScoreThem: () -> Unit = {}
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)  // Fondo negro puro
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Info del modo de juego arriba
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = if (match.isTieBreak) Arrangement.Center else Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = when {
                        match.isTieBreak -> "TIE-BREAK"
                        else -> "S ${match.sets.first}-${match.sets.second}"
                    },
                    style = MaterialTheme.typography.labelSmall,
                    color = if (match.isTieBreak) Color(0xFF00FFFF) else Color.White,  // Cyan para tie-break
                    fontSize = if (match.isTieBreak) 10.sp else 8.sp
                )
            }
            
            Spacer(modifier = Modifier.height(2.dp))
            
            // Marcador de games/sets según el modo
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${match.currentGames.first}",
                    style = MaterialTheme.typography.displaySmall,
                    fontSize = 16.sp,
                    color = Color.White
                )
                Text(
                    text = " - ",
                    style = MaterialTheme.typography.displaySmall,
                    fontSize = 16.sp,
                    color = Color.White
                )
                Text(
                    text = "${match.currentGames.second}",
                    style = MaterialTheme.typography.displaySmall,
                    fontSize = 16.sp,
                    color = Color.White
                )
            }
            
            Spacer(modifier = Modifier.height(6.dp))
            
            // Marcador de puntos - más compacto y clickeable
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Nosotros - clickeable
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .clickable { if (!match.isMatchFinished()) onScoreUs() }
                        .padding(8.dp)
                ) {
                    Text(
                        text = "Nosotros",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFF00FF00),  // Verde brillante
                        fontSize = 9.sp
                    )
                    Text(
                        text = formatPoints(match.currentGamePoints.first, match.isTieBreak),
                        style = MaterialTheme.typography.displayLarge,
                        fontSize = 40.sp,
                        color = Color(0xFF00FF00)  // Verde brillante
                    )
                }
                
                // Ellos - clickeable
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .clickable { if (!match.isMatchFinished()) onScoreThem() }
                        .padding(8.dp)
                ) {
                    Text(
                        text = "Ellos",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFFFFFF00),  // Amarillo brillante
                        fontSize = 9.sp
                    )
                    Text(
                        text = formatPoints(match.currentGamePoints.second, match.isTieBreak),
                        style = MaterialTheme.typography.displayLarge,
                        fontSize = 40.sp,
                        color = Color(0xFFFFFF00)  // Amarillo brillante
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(6.dp))
            
            // Indicador de saque abajo al centro
            if (!match.isMatchFinished()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ServeSideIndicator(servePosition = match.servePosition)
                }
            }
            
            Spacer(modifier = Modifier.height(4.dp))
            
            // Botón de reinicio centrado debajo del indicador de saque
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .background(Color(0xFF444444), CircleShape)
                        .clickable { onReset() },
                    contentAlignment = Alignment.Center
                ) {
                    // Icono de casita simple dibujado con Canvas
                    Canvas(modifier = Modifier.size(16.dp)) {
                        val canvasWidth = size.width
                        val canvasHeight = size.height
                        
                        // Techo (triángulo)
                        drawLine(
                            color = Color.White,
                            start = Offset(canvasWidth / 2, 0f),
                            end = Offset(0f, canvasHeight * 0.4f),
                            strokeWidth = 2.dp.toPx()
                        )
                        drawLine(
                            color = Color.White,
                            start = Offset(canvasWidth / 2, 0f),
                            end = Offset(canvasWidth, canvasHeight * 0.4f),
                            strokeWidth = 2.dp.toPx()
                        )
                        
                        // Base (rectángulo)
                        drawLine(
                            color = Color.White,
                            start = Offset(canvasWidth * 0.2f, canvasHeight * 0.4f),
                            end = Offset(canvasWidth * 0.2f, canvasHeight),
                            strokeWidth = 2.dp.toPx()
                        )
                        drawLine(
                            color = Color.White,
                            start = Offset(canvasWidth * 0.8f, canvasHeight * 0.4f),
                            end = Offset(canvasWidth * 0.8f, canvasHeight),
                            strokeWidth = 2.dp.toPx()
                        )
                        drawLine(
                            color = Color.White,
                            start = Offset(canvasWidth * 0.2f, canvasHeight),
                            end = Offset(canvasWidth * 0.8f, canvasHeight),
                            strokeWidth = 2.dp.toPx()
                        )
                    }
                }
            }
            
            // Mensaje de fin de partido
            if (match.isMatchFinished()) {
                Text(
                    text = "¡Finalizado!",
                    style = MaterialTheme.typography.titleSmall,
                    color = Color(0xFF00FFFF),  // Cyan brillante
                    textAlign = TextAlign.Center,
                    fontSize = 12.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Button(
                    onClick = onReset,
                    modifier = Modifier.fillMaxWidth(0.9f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF00FFFF),  // Cyan brillante
                        contentColor = Color.Black
                    )
                ) {
                    Text("Nuevo", fontSize = 11.sp, color = Color.Black)
                }
            }
        }
    }
}

@Composable
fun ServeSideIndicator(servePosition: com.example.myapplication.presentation.model.ServePosition) {
    Canvas(modifier = Modifier.size(24.dp)) {
        val canvasWidth = size.width
        val canvasHeight = size.height
        val centerX = canvasWidth / 2
        val centerY = canvasHeight / 2
        val dotRadius = 3.dp.toPx()
        val crossStrokeWidth = 2.dp.toPx()
        
        // Dibujar cruz
        drawLine(
            color = Color.White,
            start = Offset(0f, centerY),
            end = Offset(canvasWidth, centerY),
            strokeWidth = crossStrokeWidth
        )
        drawLine(
            color = Color.White,
            start = Offset(centerX, 0f),
            end = Offset(centerX, canvasHeight),
            strokeWidth = crossStrokeWidth
        )
        
        // Dibujar punto en el cuadrante correspondiente (sin tocar las líneas)
        val offsetFromCenter = canvasWidth / 3.5f
        val (dotX, dotY) = when (servePosition) {
            com.example.myapplication.presentation.model.ServePosition.BOTTOM_RIGHT -> 
                Pair(centerX + offsetFromCenter, centerY + offsetFromCenter)
            com.example.myapplication.presentation.model.ServePosition.BOTTOM_LEFT -> 
                Pair(centerX - offsetFromCenter, centerY + offsetFromCenter)
            com.example.myapplication.presentation.model.ServePosition.TOP_LEFT -> 
                Pair(centerX - offsetFromCenter, centerY - offsetFromCenter)
            com.example.myapplication.presentation.model.ServePosition.TOP_RIGHT -> 
                Pair(centerX + offsetFromCenter, centerY - offsetFromCenter)
        }
        
        drawCircle(
            color = Color(0xFF00FF00),  // Verde brillante para alto contraste
            radius = dotRadius,
            center = Offset(dotX, dotY)
        )
    }
}

fun formatPoints(points: Int, isTieBreak: Boolean): String {
    // Solo en tie-break mostrar números directos
    if (isTieBreak) {
        return points.toString()
    }
    // Siempre usar formato tradicional (15-30-40-AD)
    return when (points) {
        0 -> "0"
        1 -> "15"
        2 -> "30"
        3 -> "40"
        else -> "AD"
    }
}

// Previews para ver el diseño sin compilar
@androidx.wear.compose.ui.tooling.preview.WearPreviewDevices
@Composable
fun ScoreScreenPreview() {
    com.example.myapplication.presentation.theme.MyApplicationTheme {
        ScoreScreen(
            match = PadelMatch(),
            onReset = {},
            onScoreUs = {},
            onScoreThem = {}
        )
    }
}

@androidx.wear.compose.ui.tooling.preview.WearPreviewDevices
@Composable
fun ScoreScreenWithPointsPreview() {
    com.example.myapplication.presentation.theme.MyApplicationTheme {
        ScoreScreen(
            match = PadelMatch(
                usScore = com.example.myapplication.presentation.model.MatchScore(
                    sets = 1,
                    currentSetGames = 3,
                    currentGamePoints = 2
                ),
                themScore = com.example.myapplication.presentation.model.MatchScore(
                    sets = 0,
                    currentSetGames = 2,
                    currentGamePoints = 3
                )
            ),
            onReset = {},
            onScoreUs = {},
            onScoreThem = {}
        )
    }
}