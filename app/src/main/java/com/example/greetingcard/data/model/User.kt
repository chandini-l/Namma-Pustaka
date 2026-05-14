package com.example.greetingcard.data.model

data class User(
    val uid: String = "",
    val name: String = "",
    val email: String = "",
    val role: String = "", // "TEACHER" or "STUDENT"
    val schoolName: String = "",
    val fcmToken: String = ""
)
