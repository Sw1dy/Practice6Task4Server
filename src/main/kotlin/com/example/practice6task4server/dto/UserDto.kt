package com.example.practice6task4server.dto

import kotlinx.serialization.Serializable

@Serializable
data class UserResponse(
    val id: Int,
    val username: String,
    val role: String
)

@Serializable
data class FavoritePrizeResponse(
    val id: Int,
    val year: Int,
    val category: String,
    val fullName: String,
    val motivation: String,
    val detailLink: String?
)