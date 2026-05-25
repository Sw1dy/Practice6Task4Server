package com.example.practice6task4server.domain.usecase

import com.example.practice6task4server.domain.model.Laureate
import com.example.practice6task4server.domain.repository.NobelPrizeRepository

class GetPrizeLaureatesUseCase(
    private val repository: NobelPrizeRepository
) {
    operator fun invoke(
        year: Int,
        category: String
    ): List<Laureate>? {
        return repository.getLaureatesByYearAndCategory(
            year = year,
            category = category
        )
    }
}