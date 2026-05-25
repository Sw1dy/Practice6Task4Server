package com.example.practice6task4server.data.repository

import com.example.practice6task4server.data.database.PrizeTable
import com.example.practice6task4server.data.database.UserPrizeTable
import com.example.practice6task4server.domain.model.FavoritePrize
import com.example.practice6task4server.domain.repository.FavoritePrizeRepository
import org.jetbrains.exposed.sql.ResultRow
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.and
import org.jetbrains.exposed.sql.deleteWhere
import org.jetbrains.exposed.sql.insertIgnore
import org.jetbrains.exposed.sql.javatime.CurrentDateTime
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.transactions.transaction

class FavoritePrizeRepositoryImpl : FavoritePrizeRepository {

    override fun getFavoritePrizes(userId: Int): List<FavoritePrize> {
        return transaction {
            UserPrizeTable
                .join(
                    otherTable = PrizeTable,
                    joinType = org.jetbrains.exposed.sql.JoinType.INNER,
                    additionalConstraint = {
                        UserPrizeTable.prizeId eq PrizeTable.id
                    }
                )
                .selectAll()
                .where { UserPrizeTable.userId eq userId }
                .map { row -> row.toFavoritePrize() }
        }
    }

    override fun addFavoritePrize(userId: Int, prizeId: Int): Boolean {
        return transaction {
            val prizeExists = PrizeTable
                .selectAll()
                .where { PrizeTable.id eq prizeId }
                .count() > 0

            if (!prizeExists) {
                return@transaction false
            }

            UserPrizeTable.insertIgnore {
                it[this.userId] = userId
                it[this.prizeId] = prizeId
                it[addedAt] = CurrentDateTime
            }

            true
        }
    }

    override fun deleteFavoritePrize(userId: Int, prizeId: Int): Boolean {
        return transaction {
            val deletedRows = UserPrizeTable.deleteWhere {
                (UserPrizeTable.userId eq userId) and
                        (UserPrizeTable.prizeId eq prizeId)
            }

            deletedRows > 0
        }
    }

    private fun ResultRow.toFavoritePrize(): FavoritePrize {
        return FavoritePrize(
            id = this[PrizeTable.id].value,
            year = this[PrizeTable.awardYear],
            category = this[PrizeTable.category],
            fullName = this[PrizeTable.fullName],
            motivation = this[PrizeTable.motivation],
            detailLink = this[PrizeTable.detailLink]
        )
    }
}