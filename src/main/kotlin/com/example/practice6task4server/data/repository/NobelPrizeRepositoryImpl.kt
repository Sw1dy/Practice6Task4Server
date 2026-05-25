package com.example.practice6task4server.data.repository

import com.example.practice6task4server.domain.model.Laureate
import com.example.practice6task4server.domain.model.NobelPrize
import com.example.practice6task4server.domain.repository.NobelPrizeRepository

class NobelPrizeRepositoryImpl : NobelPrizeRepository {

    private val prizes = listOf(
        NobelPrize(
            year = 2010,
            category = "physics",
            laureates = listOf(
                Laureate(
                    id = 1,
                    fullName = "Andre Geim",
                    motivation = "For groundbreaking experiments regarding the two-dimensional material graphene",
                    birthCountry = "Russia"
                ),
                Laureate(
                    id = 2,
                    fullName = "Konstantin Novoselov",
                    motivation = "For groundbreaking experiments regarding the two-dimensional material graphene",
                    birthCountry = "Russia"
                )
            )
        ),
        NobelPrize(
            year = 2010,
            category = "chemistry",
            laureates = listOf(
                Laureate(
                    id = 3,
                    fullName = "Richard F. Heck",
                    motivation = "For palladium-catalyzed cross couplings in organic synthesis",
                    birthCountry = "United States"
                ),
                Laureate(
                    id = 4,
                    fullName = "Ei-ichi Negishi",
                    motivation = "For palladium-catalyzed cross couplings in organic synthesis",
                    birthCountry = "Japan"
                ),
                Laureate(
                    id = 5,
                    fullName = "Akira Suzuki",
                    motivation = "For palladium-catalyzed cross couplings in organic synthesis",
                    birthCountry = "Japan"
                )
            )
        ),
        NobelPrize(
            year = 2023,
            category = "physics",
            laureates = listOf(
                Laureate(
                    id = 6,
                    fullName = "Pierre Agostini",
                    motivation = "For experimental methods that generate attosecond pulses of light for the study of electron dynamics in matter",
                    birthCountry = "France"
                ),
                Laureate(
                    id = 7,
                    fullName = "Ferenc Krausz",
                    motivation = "For experimental methods that generate attosecond pulses of light for the study of electron dynamics in matter",
                    birthCountry = "Hungary"
                ),
                Laureate(
                    id = 8,
                    fullName = "Anne L'Huillier",
                    motivation = "For experimental methods that generate attosecond pulses of light for the study of electron dynamics in matter",
                    birthCountry = "France"
                )
            )
        ),
        NobelPrize(
            year = 2023,
            category = "literature",
            laureates = listOf(
                Laureate(
                    id = 9,
                    fullName = "Jon Fosse",
                    motivation = "For his innovative plays and prose which give voice to the unsayable",
                    birthCountry = "Norway"
                )
            )
        ),
        NobelPrize(
            year = 2023,
            category = "peace",
            laureates = listOf(
                Laureate(
                    id = 10,
                    fullName = "Narges Mohammadi",
                    motivation = "For her fight against the oppression of women in Iran and her fight to promote human rights and freedom for all",
                    birthCountry = "Iran"
                )
            )
        )
    )

    override fun getAllPrizes(): List<NobelPrize> {
        return prizes
    }

    override fun getPrizeByYearAndCategory(
        year: Int,
        category: String
    ): NobelPrize? {
        return prizes.find { prize ->
            prize.year == year && prize.category.equals(category, ignoreCase = true)
        }
    }

    override fun getLaureatesByYearAndCategory(
        year: Int,
        category: String
    ): List<Laureate>? {
        return getPrizeByYearAndCategory(
            year = year,
            category = category
        )?.laureates
    }
}