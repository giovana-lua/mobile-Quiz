package com.aulasandroid.quiz.logica


import androidx.compose.runtime.Composable


@Composable
fun perguntas (pergunta: String, alternativa: List<String>, respostaCerta: String) {



    val listaPerguntas = listOf(
        perguntas(
            pergunta = "Qual a capital da frança?",
            alternativa = listOf("londres","Berlim", "Paris", "Madri"),
            respostaCerta = "Paris"
        ),
        perguntas(
            pergunta = "Qual é meu nome?",
            alternativa = listOf("Francisco","Marcela", "Bruno", "Giovana"),
            respostaCerta = "Giovana"
        ),
        perguntas(
            pergunta = "Quantos anos tenho?",
            alternativa = listOf("2","48", "35", "21"),
            respostaCerta = "21"
        )


    )



}