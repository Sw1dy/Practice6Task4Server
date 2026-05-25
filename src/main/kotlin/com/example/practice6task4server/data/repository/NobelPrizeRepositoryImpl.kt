package com.example.practice6task4server.data.repository

import com.example.practice6task4server.data.database.LaureateTable
import com.example.practice6task4server.data.database.PrizeTable
import com.example.practice6task4server.domain.model.Laureate
import com.example.practice6task4server.domain.model.NobelPrize
import com.example.practice6task4server.domain.repository.NobelPrizeRepository
import org.jetbrains.exposed.sql.ResultRow
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.transactions.transaction
import org.jetbrains.exposed.sql.and

class NobelPrizeRepositoryImpl : NobelPrizeRepository {

    override fun getAllPrizes(): List<NobelPrize> {
        return transaction {
            PrizeTable
                .selectAll()
                .map { row ->
                    val prizeId = row[PrizeTable.id].value
                    row.toNobelPrize(
                        laureates = getLaureatesByPrizeIdInternal(prizeId)
                    )
                }
        }
    }

    override fun getPrizeByYearAndCategory(
        year: Int,
        category: String
    ): NobelPrize? {
        return transaction {
            PrizeTable
                .selectAll()
                .where {
                    (PrizeTable.awardYear eq year) and
                            (PrizeTable.category eq category.lowercase())
                }
                .map { row ->
                    val prizeId = row[PrizeTable.id].value
                    row.toNobelPrize(
                        laureates = getLaureatesByPrizeIdInternal(prizeId)
                    )
                }
                .firstOrNull()
        }
    }

    override fun getLaureatesByYearAndCategory(
        year: Int,
        category: String
    ): List<Laureate>? {
        return transaction {
            val prizeId = PrizeTable
                .selectAll()
                .where {
                    (PrizeTable.awardYear eq year) and
                            (PrizeTable.category eq category.lowercase())
                }
                .map { row -> row[PrizeTable.id].value }
                .firstOrNull()

            if (prizeId == null) {
                null
            } else {
                getLaureatesByPrizeIdInternal(prizeId)
            }
        }
    }

    private fun getLaureatesByPrizeIdInternal(prizeId: Int): List<Laureate> {
        return LaureateTable
            .selectAll()
            .where { LaureateTable.prizeId eq prizeId }
            .map { row -> row.toLaureate() }
    }

    private fun ResultRow.toNobelPrize(
        laureates: List<Laureate>
    ): NobelPrize {
        return NobelPrize(
            year = this[PrizeTable.awardYear],
            category = this[PrizeTable.category],
            laureates = laureates
        )
    }

    private fun ResultRow.toLaureate(): Laureate {
        return Laureate(
            id = this[LaureateTable.id].value,
            fullName = this[LaureateTable.fullName],
            portion = this[LaureateTable.portion],
            motivation = this[LaureateTable.motivation],
            portraitUrl = this[LaureateTable.portraitUrl]
        )
    }
}