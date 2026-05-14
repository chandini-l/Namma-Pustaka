package com.example.greetingcard.data.model

data class IssuedBook(
    val id: String = "",
    val bookId: String = "",
    val bookTitle: String = "",
    val studentId: String = "",
    val studentName: String = "",
    val issueDate: Long = 0,
    val returnDate: Long = 0,
    val isReturned: Boolean = false,
    val overdue: Boolean = false
)
