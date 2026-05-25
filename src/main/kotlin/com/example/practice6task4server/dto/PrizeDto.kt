package com.example.practice6task4server.dto

import kotlinx.serialization.Serializable

@Serializable
data class PrizeResponse(
    val year: Int,
    val category: String,
    val laureates: List<LaureateResponse>
)

@Serializable
data class LaureateResponse(
    val id: Int,
    val fullName: String,
    val portion: String?,
    val motivation: String,
    val portraitUrl: String?
)