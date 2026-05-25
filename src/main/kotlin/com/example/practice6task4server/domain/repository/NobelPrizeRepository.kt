package com.example.practice6task4server.domain.repository

import com.example.practice6task4server.domain.model.Laureate
import com.example.practice6task4server.domain.model.NobelPrize

interface NobelPrizeRepository {

    fun getAllPrizes(): List<NobelPrize>

    fun getPrizeByYearAndCategory(
        year: Int,
        category: String
    ): NobelPrize?

    fun getLaureatesByYearAndCategory(
        year: Int,
        category: String
    ): List<Laureate>?
}