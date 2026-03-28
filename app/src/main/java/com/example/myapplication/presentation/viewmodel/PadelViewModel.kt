package com.example.myapplication.presentation.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.myapplication.presentation.model.GameConfig
import com.example.myapplication.presentation.model.MatchScore
import com.example.myapplication.presentation.model.PadelMatch

class PadelViewModel : ViewModel() {
    var match by mutableStateOf(PadelMatch())
        private set
    
    var showConfig by mutableStateOf(true)
        private set
    
    fun startMatch(config: GameConfig) {
        match = PadelMatch(config = config)
        showConfig = false
    }
    
    fun scorePointForUs() {
        if (match.isMatchFinished()) return
        match = updateScore(match, isUs = true)
    }
    
    fun scorePointForThem() {
        if (match.isMatchFinished()) return
        match = updateScore(match, isUs = false)
    }
    
    fun resetMatch() {
        showConfig = true
        match = PadelMatch()
    }
    
    private fun updateScore(currentMatch: PadelMatch, isUs: Boolean): PadelMatch {
        val updatedUs = currentMatch.usScore
        val updatedThem = currentMatch.themScore
        
        var newUsScore = updatedUs
        var newThemScore = updatedThem
        var newTotalPoints = currentMatch.totalPoints + 1
        var gameCompleted = false
        
        if (currentMatch.isTieBreak) {
            // TIE-BREAK: primero a 7 con diferencia de 2
            if (isUs) {
                newUsScore = updatedUs.copy(currentGamePoints = updatedUs.currentGamePoints + 1)
            } else {
                newThemScore = updatedThem.copy(currentGamePoints = updatedThem.currentGamePoints + 1)
            }
            
            val usPoints = newUsScore.currentGamePoints
            val themPoints = newThemScore.currentGamePoints
            
            if ((usPoints >= 7 || themPoints >= 7) && Math.abs(usPoints - themPoints) >= 2) {
                gameCompleted = true
                // Ganó el tie-break, gana el set
                if (usPoints > themPoints) {
                    newUsScore = MatchScore(
                        sets = updatedUs.sets + 1,
                        currentSetGames = 0,
                        currentGamePoints = 0
                    )
                    newThemScore = MatchScore(
                        sets = updatedThem.sets,
                        currentSetGames = 0,
                        currentGamePoints = 0
                    )
                } else {
                    newThemScore = MatchScore(
                        sets = updatedThem.sets + 1,
                        currentSetGames = 0,
                        currentGamePoints = 0
                    )
                    newUsScore = MatchScore(
                        sets = updatedUs.sets,
                        currentSetGames = 0,
                        currentGamePoints = 0
                    )
                }
            }
        } else {
            // GAME NORMAL: puntos tradicionales (0, 15, 30, 40, AD)
            if (isUs) {
                newUsScore = updatedUs.copy(currentGamePoints = updatedUs.currentGamePoints + 1)
            } else {
                newThemScore = updatedThem.copy(currentGamePoints = updatedThem.currentGamePoints + 1)
            }
            
            val usPoints = newUsScore.currentGamePoints
            val themPoints = newThemScore.currentGamePoints
            
            // Verificar si se ganó el game (4 puntos con diferencia de 2)
            if ((usPoints >= 4 || themPoints >= 4) && Math.abs(usPoints - themPoints) >= 2) {
                gameCompleted = true
                if (usPoints > themPoints) {
                    val newGames = updatedUs.currentSetGames + 1
                    val setWon = checkSetWon(newGames, updatedThem.currentSetGames, currentMatch.config.gamesPerSet)
                    
                    if (setWon) {
                        // Ganó el set
                        newUsScore = MatchScore(
                            sets = updatedUs.sets + 1,
                            currentSetGames = 0,
                            currentGamePoints = 0
                        )
                        newThemScore = MatchScore(
                            sets = updatedThem.sets,
                            currentSetGames = 0,
                            currentGamePoints = 0
                        )
                    } else {
                        // Solo ganó el game
                        newUsScore = newUsScore.copy(
                            currentSetGames = newGames,
                            currentGamePoints = 0
                        )
                        newThemScore = newThemScore.copy(currentGamePoints = 0)
                    }
                } else {
                    val newGames = updatedThem.currentSetGames + 1
                    val setWon = checkSetWon(newGames, updatedUs.currentSetGames, currentMatch.config.gamesPerSet)
                    
                    if (setWon) {
                        // Ganó el set
                        newThemScore = MatchScore(
                            sets = updatedThem.sets + 1,
                            currentSetGames = 0,
                            currentGamePoints = 0
                        )
                        newUsScore = MatchScore(
                            sets = updatedUs.sets,
                            currentSetGames = 0,
                            currentGamePoints = 0
                        )
                    } else {
                        // Solo ganó el game
                        newThemScore = newThemScore.copy(
                            currentSetGames = newGames,
                            currentGamePoints = 0
                        )
                        newUsScore = newUsScore.copy(currentGamePoints = 0)
                    }
                }
            }
        }
        
        // Actualizar posición de saque
        val newServePosition = if (gameCompleted) {
            // Al terminar game: cambiar altura (pasar eje X - vertical)
            currentMatch.servePosition.toggleHeight()
        } else {
            // En cada punto: alternar lado (pasar eje Y - horizontal)
            currentMatch.servePosition.toggleSide()
        }
        
        return currentMatch.copy(
            usScore = newUsScore,
            themScore = newThemScore,
            servePosition = newServePosition,
            totalPoints = newTotalPoints
        )
    }
    
    private fun checkSetWon(winnerGames: Int, loserGames: Int, gamesPerSet: Int): Boolean {
        // Gana el set si:
        // 1. Llega a gamesPerSet con diferencia de 2+ (ej: 6-4, 6-3, etc)
        // 2. Gana 7-5 (ventaja después de empate)
        return (winnerGames >= gamesPerSet && (winnerGames - loserGames) >= 2) || 
               (winnerGames == gamesPerSet + 1 && loserGames == gamesPerSet - 1)
    }
}
