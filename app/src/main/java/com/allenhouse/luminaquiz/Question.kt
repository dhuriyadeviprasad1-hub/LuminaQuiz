package com.allenhouse.luminaquiz

// Data class to store information for a single question
data class Question(
    val id: Int,
    val questionText: String,
    val option1: String,
    val option2: String,
    val option3: String,
    val option4: String,
    val correctAnswer: Int
)