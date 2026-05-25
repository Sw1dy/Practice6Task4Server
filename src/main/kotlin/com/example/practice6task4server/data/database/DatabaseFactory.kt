package com.example.practice6task4server.data.database

import com.zaxxer.hikari.HikariConfig
import com.zaxxer.hikari.HikariDataSource
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.SchemaUtils
import org.jetbrains.exposed.sql.transactions.transaction

object DatabaseFactory {

    fun init() {
        val jdbcUrl = System.getenv("DATABASE_URL")
            ?: "jdbc:postgresql://localhost:5432/nobel_api"

        val dbUser = System.getenv("DATABASE_USER")
            ?: "postgres"

        val dbPassword = System.getenv("DATABASE_PASSWORD")
            ?: "postgres"

        val config = HikariConfig().apply {
            this.jdbcUrl = jdbcUrl
            driverClassName = "org.postgresql.Driver"
            username = dbUser
            password = dbPassword

            maximumPoolSize = 10
            minimumIdle = 2
            idleTimeout = 300000
            maxLifetime = 1800000
            connectionTimeout = 30000
        }

        val dataSource = HikariDataSource(config)

        Database.connect(dataSource)

        transaction {
            SchemaUtils.create(
                UserTable,
                PrizeTable,
                LaureateTable,
                UserPrizeTable
            )
        }
        DatabaseSeeder.seed()
    }
}