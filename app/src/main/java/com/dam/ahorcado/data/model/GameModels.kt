package com.dam.ahorcado.data.model

enum class Category(val label: String) {
    ANIMALES("Animales"), INFORMATICA("Informática"), DEPORTES("Deportes")
}
enum class Difficulty(val label: String, val attempts: Int) {
    FACIL("Fácil", 8), NORMAL("Normal", 6), DIFICIL("Difícil", 4)
}
data class PlayedWord(val word: String, val guessed: Boolean)
