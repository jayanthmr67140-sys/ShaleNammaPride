package com.example.shalenammapride.models

data class Feedback(
    val id: String = "",
    val message: String = "",
    val anonymous: Boolean = false,
    val date: Long = 0L
)
