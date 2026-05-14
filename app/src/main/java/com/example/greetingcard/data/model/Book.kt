package com.example.greetingcard.data.model

data class Book(
    val id: String = "",
    val title: String = "",
    val author: String = "",
    val category: String = "",
    val description: String = "",
    val quantity: Int = 0,
    val language: String = "",
    val imageUrl: String = "",
    val availableCount: Int = 0
)
