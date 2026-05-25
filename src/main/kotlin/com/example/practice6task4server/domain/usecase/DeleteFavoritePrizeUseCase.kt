package com.example.practice6task4server.domain.usecase

import com.example.practice6task4server.domain.repository.FavoritePrizeRepository

class DeleteFavoritePrizeUseCase(
    private val repository: FavoritePrizeRepository
) {
    operator fun invoke(userId: Int, prizeId: Int): Boolean {
        return repository.deleteFavoritePrize(userId, prizeId)
    }
}