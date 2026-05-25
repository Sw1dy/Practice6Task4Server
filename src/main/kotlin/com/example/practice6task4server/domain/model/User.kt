package com.example.practice6task4server.domain.model

data class User(
    val id: Int,
    val username: String,
    val passwordHash: String,
    val role: String
)