package com.example.practice6task4server.domain.usecase

import com.example.practice6task4server.domain.model.NobelPrize
import com.example.practice6task4server.domain.repository.NobelPrizeRepository

class GetPrizeDetailUseCase(
    private val repository: NobelPrizeRepository
) {
    operator fun invoke(
        year: Int,
        category: String
    ): NobelPrize? {
        return repository.getPrizeByYearAndCategory(
            year = year,
            category = category
        )
    }
}