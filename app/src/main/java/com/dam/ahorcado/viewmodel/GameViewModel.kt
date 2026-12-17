package com.dam.ahorcado.viewmodel

import androidx.lifecycle.ViewModel
import com.dam.ahorcado.data.SCORE_INCREASE
import com.dam.ahorcado.data.model.Category
import com.dam.ahorcado.data.model.Difficulty
import com.dam.ahorcado.data.model.PlayedWord
import com.dam.ahorcado.data.words.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class GameViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(GameUiState())
    val uiState: StateFlow<GameUiState> = _uiState.asStateFlow()
    private val usedWords = mutableSetOf<String>()
    private var availableWords: Set<String> = animalWords

    fun startGame(player: String, category: Category, difficulty: Difficulty, words: Int, hints: Boolean, showCategory: Boolean) {
        usedWords.clear()
        availableWords = when(category) {
            Category.ANIMALES -> animalWords
            Category.INFORMATICA -> computerWords
            Category.DEPORTES -> sportWords
        }
        val word = nextWord()
        _uiState.value = GameUiState(
            player=player, category=category.name, difficulty=difficulty.name,
            currentWord=word, hiddenWord=mask(word, emptySet()), maxAttempts=difficulty.attempts,
            wordsPerGame=words, hintsEnabled=hints, showCategory=showCategory
        )
    }

    private fun nextWord(): String {
        val options = availableWords - usedWords
        if (options.isEmpty()) { usedWords.clear() }
        val word = (availableWords - usedWords).random()
        usedWords.add(word)
        return word
    }
    private fun mask(word: String, letters: Set<Char>) = word.map { if(it in letters) "$it " else "_ " }.joinToString("").trim()

    fun guessLetter(raw: String) {
        val letter = raw.trim().uppercase().firstOrNull() ?: return
        val s = _uiState.value
        if (s.isGameOver || s.lastWordWon == true || s.remainingAttempts == 0) return
        if (letter !in 'A'..'Z') return
        if (letter in s.guessedLetters) {
            _uiState.update { it.copy(lastGuessWasRepeated = true) }; return
        }
        val letters = s.guessedLetters + letter
        val wrong = s.wrongAttempts + if(letter in s.currentWord) 0 else 1
        val won = s.currentWord.all { it in letters }
        val lost = wrong >= s.maxAttempts
        _uiState.update { it.copy(
            guessedLetters=letters, wrongAttempts=wrong,
            hiddenWord=mask(it.currentWord, letters), lastGuessWasRepeated=false,
            lastWordWon=when { won -> true; lost -> false; else -> null }
        ) }
        if (won || lost) finishWord(won, wrong)
    }
    private fun finishWord(won: Boolean, wrong: Int) {
        val s = _uiState.value
        val newScore = if(won) s.score + SCORE_INCREASE + (s.maxAttempts-wrong)*5 else s.score
        val history = s.playedWords + PlayedWord(s.currentWord, won)
        if(history.size >= s.wordsPerGame) {
            _uiState.update { it.copy(score=newScore, playedWords=history, isGameOver=true, hiddenWord=if(won) it.hiddenWord else it.currentWord.toList().joinToString(" ")) }
        } else {
            val word = nextWord()
            _uiState.update { it.copy(score=newScore, playedWords=history, wordNumber=history.size+1,
                currentWord=word, hiddenWord=mask(word, emptySet()), guessedLetters=emptySet(),
                wrongAttempts=0, lastWordWon=null, lastGuessWasRepeated=false) }
        }
    }
    fun useHint() {
        val s = _uiState.value
        if (!s.hintsEnabled || s.isGameOver || s.lastWordWon != null || s.remainingAttempts <= 1) return
        val letter = s.currentWord.firstOrNull { it !in s.guessedLetters } ?: return
        val letters = s.guessedLetters + letter
        _uiState.update { it.copy(guessedLetters=letters, wrongAttempts=it.wrongAttempts+1,
            hiddenWord=mask(it.currentWord, letters)) }
        val won = s.currentWord.all { it in letters }
        if(won) finishWord(true, s.wrongAttempts+1)
        else if(s.wrongAttempts+1 >= s.maxAttempts) finishWord(false, s.maxAttempts)
    }
    fun updateSettings(words:Int, hints:Boolean, showCategory:Boolean) {
        _uiState.update { it.copy(wordsPerGame=words, hintsEnabled=hints, showCategory=showCategory) }
    }
    fun abandonGame() { _uiState.update { it.copy(isGameOver=true) } }
    fun reset() { _uiState.value = GameUiState() ; usedWords.clear() }
}
