package com.dam.ahorcado.viewmodel
import com.dam.ahorcado.data.model.PlayedWord

data class GameUiState(
    val player: String = "",
    val category: String = "ANIMALES",
    val difficulty: String = "NORMAL",
    val currentWord: String = "",
    val hiddenWord: String = "",
    val guessedLetters: Set<Char> = emptySet(),
    val wrongAttempts: Int = 0,
    val maxAttempts: Int = 6,
    val score: Int = 0,
    val wordNumber: Int = 1,
    val playedWords: List<PlayedWord> = emptyList(),
    val isGameOver: Boolean = false,
    val lastGuessWasRepeated: Boolean = false,
    val lastWordWon: Boolean? = null,
    val wordsPerGame: Int = 5,
    val hintsEnabled: Boolean = true,
    val showCategory: Boolean = true
) {
    val remainingAttempts: Int get() = (maxAttempts - wrongAttempts).coerceAtLeast(0)
    val hasWonWord: Boolean get() = currentWord.isNotEmpty() && currentWord.all { it in guessedLetters }
}
