package com.example.practice6task4server.di

import com.example.practice6task4server.data.repository.NobelPrizeRepositoryImpl
import com.example.practice6task4server.domain.repository.NobelPrizeRepository
import com.example.practice6task4server.domain.usecase.GetPrizeDetailUseCase
import com.example.practice6task4server.domain.usecase.GetPrizeLaureatesUseCase
import com.example.practice6task4server.domain.usecase.GetPrizesUseCase
import com.example.practice6task4server.security.AuthService
import com.example.practice6task4server.data.repository.UserRepositoryImpl
import com.example.practice6task4server.domain.repository.UserRepository
import com.example.practice6task4server.data.repository.FavoritePrizeRepositoryImpl
import com.example.practice6task4server.domain.repository.FavoritePrizeRepository
import com.example.practice6task4server.domain.usecase.AddFavoritePrizeUseCase
import com.example.practice6task4server.domain.usecase.DeleteFavoritePrizeUseCase
import com.example.practice6task4server.domain.usecase.GetFavoritePrizesUseCase

object AppModule {
    private val favoritePrizeRepository: FavoritePrizeRepository =
        FavoritePrizeRepositoryImpl()

    val getFavoritePrizesUseCase: GetFavoritePrizesUseCase =
        GetFavoritePrizesUseCase(favoritePrizeRepository)

    val addFavoritePrizeUseCase: AddFavoritePrizeUseCase =
        AddFavoritePrizeUseCase(favoritePrizeRepository)

    val deleteFavoritePrizeUseCase: DeleteFavoritePrizeUseCase =
        DeleteFavoritePrizeUseCase(favoritePrizeRepository)

    val userRepository: UserRepository =
        UserRepositoryImpl()

    val authService: AuthService =
        AuthService(userRepository)

    private val nobelPrizeRepository: NobelPrizeRepository =
        NobelPrizeRepositoryImpl()

    val getPrizesUseCase: GetPrizesUseCase =
        GetPrizesUseCase(nobelPrizeRepository)

    val getPrizeDetailUseCase: GetPrizeDetailUseCase =
        GetPrizeDetailUseCase(nobelPrizeRepository)

    val getPrizeLaureatesUseCase: GetPrizeLaureatesUseCase =
        GetPrizeLaureatesUseCase(nobelPrizeRepository)
}