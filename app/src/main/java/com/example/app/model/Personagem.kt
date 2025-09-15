package com.example.app.model

data class Personagem(
    val nome: String,
    val especie: String,
    val classe: String,
    val nivel: Int
)

val personagensExemplo = listOf(
    Personagem("Legolas", "Elfo", "Ranger", 12),
    Personagem("Gimli", "Anão", "Guerreiro", 11),
    Personagem("Aragorn", "Humano", "Ranger", 15),
    Personagem("Gandalf", "Maiar", "Mago", 20)
)
