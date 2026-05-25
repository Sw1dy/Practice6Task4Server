package com.example.practice6task4server.domain.model

data class NobelPrize(
    val year: Int,
    val category: String,
    val laureates: List<Laureate>
)