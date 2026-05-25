package com.example.practice6task4server.domain.repository

import com.example.practice6task4server.domain.model.FavoritePrize

interface FavoritePrizeRepository {

    fun getFavoritePrizes(userId: Int): List<FavoritePrize>

    fun addFavoritePrize(userId: Int, prizeId: Int): Boolean

    fun deleteFavoritePrize(userId: Int, prizeId: Int): Boolean
}