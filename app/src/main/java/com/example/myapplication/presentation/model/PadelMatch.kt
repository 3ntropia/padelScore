package com.example.myapplication.presentation.model

data class GameConfig(
    val maxSets: Int = 3,      // Número de sets para ganar el partido (ej: 3 = mejor de 5)
    val gamesPerSet: Int = 6   // Games necesarios para ganar un set (ej: 6 = set normal)
)

// Posición del saque en los 4 cuadrantes
enum class ServePosition {
    BOTTOM_RIGHT,   // Derecha abajo
    BOTTOM_LEFT,    // Izquierda abajo
    TOP_LEFT,       // Izquierda arriba
    TOP_RIGHT;      // Derecha arriba
    
    // Alterna izquierda-derecha (cada punto)
    fun toggleSide(): ServePosition {
        return when (this) {
            BOTTOM_RIGHT -> BOTTOM_LEFT
            BOTTOM_LEFT -> BOTTOM_RIGHT
            TOP_RIGHT -> TOP_LEFT
            TOP_LEFT -> TOP_RIGHT
        }
    }
    
    // Cambia arriba-abajo (al terminar game)
    fun toggleHeight(): ServePosition {
        return when (this) {
            BOTTOM_RIGHT -> TOP_RIGHT
            BOTTOM_LEFT -> TOP_LEFT
            TOP_RIGHT -> BOTTOM_RIGHT
            TOP_LEFT -> BOTTOM_LEFT
        }
    }
}

data class PadelMatch(
    val config: GameConfig = GameConfig(),
    val usScore: MatchScore = MatchScore(),
    val themScore: MatchScore = MatchScore(),
    val servePosition: ServePosition = ServePosition.BOTTOM_RIGHT,
    val totalPoints: Int = 0
) {
    val currentGamePoints: Pair<Int, Int>
        get() = Pair(usScore.currentGamePoints, themScore.currentGamePoints)
    
    val currentGames: Pair<Int, Int>
        get() = Pair(usScore.currentSetGames, themScore.currentSetGames)
    
    val sets: Pair<Int, Int>
        get() = Pair(usScore.sets, themScore.sets)
    
    val isTieBreak: Boolean
        get() = usScore.currentSetGames == config.gamesPerSet && 
                themScore.currentSetGames == config.gamesPerSet
    
    fun isMatchFinished(): Boolean {
        // Gana el que llega a maxSets
        return usScore.sets >= config.maxSets || themScore.sets >= config.maxSets
    }
}

data class MatchScore(
    val sets: Int = 0,
    val currentSetGames: Int = 0,
    val currentGamePoints: Int = 0
)
