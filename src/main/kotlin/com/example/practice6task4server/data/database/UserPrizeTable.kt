package com.example.practice6task4server.data.database

import org.jetbrains.exposed.sql.Table
import org.jetbrains.exposed.sql.javatime.datetime

object UserPrizeTable : Table("user_prizes") {
    val userId = reference("user_id", UserTable)
    val prizeId = reference("prize_id", PrizeTable)
    val addedAt = datetime("added_at")

    override val primaryKey = PrimaryKey(userId, prizeId)
}