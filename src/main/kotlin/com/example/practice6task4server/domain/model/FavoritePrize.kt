package com.example.practice6task4server.domain.model

data class FavoritePrize(
    val id: Int,
    val year: Int,
    val category: String,
    val fullName: String,
    val motivation: String,
    val detailLink: String?
)