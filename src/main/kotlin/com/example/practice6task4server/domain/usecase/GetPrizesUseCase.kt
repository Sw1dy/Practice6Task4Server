package com.example.practice6task4server.domain.usecase

import com.example.practice6task4server.domain.model.NobelPrize
import com.example.practice6task4server.domain.repository.NobelPrizeRepository

class GetPrizesUseCase(
    private val repository: NobelPrizeRepository
) {
    operator fun invoke(): List<NobelPrize> {
        return repository.getAllPrizes()
    }
}