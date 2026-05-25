package com.example.practice6task4server.dto

import com.example.practice6task4server.domain.model.Laureate
import com.example.practice6task4server.domain.model.NobelPrize

fun NobelPrize.toResponse(): PrizeResponse {
    return PrizeResponse(
        year = year,
        category = category,
        laureates = laureates.map { laureate ->
            laureate.toResponse()
        }
    )
}

fun Laureate.toResponse(): LaureateResponse {
    return LaureateResponse(
        id = id,
        fullName = fullName,
        portion = portion,
        motivation = motivation,
        portraitUrl = portraitUrl
    )
}