package com.example.practice6task4server.dto

import kotlinx.serialization.Serializable

@Serializable
data class ErrorResponse(
    val error: String
)