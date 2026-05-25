package com.example.practice6task4server.domain.usecase

import com.example.practice6task4server.domain.model.FavoritePrize
import com.example.practice6task4server.domain.repository.FavoritePrizeRepository

class GetFavoritePrizesUseCase(
    private val repository: FavoritePrizeRepository
) {
    operator fun invoke(userId: Int): List<FavoritePrize> {
        return repository.getFavoritePrizes(userId)
    }
}