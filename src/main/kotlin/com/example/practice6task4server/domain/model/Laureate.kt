package com.example.practice6task4server.domain.model

data class Laureate(
    val id: Int,
    val fullName: String,
    val portion: String?,
    val motivation: String,
    val portraitUrl: String?
)