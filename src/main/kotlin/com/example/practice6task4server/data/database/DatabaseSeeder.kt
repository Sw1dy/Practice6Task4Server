package com.example.practice6task4server.data.database

import at.favre.lib.crypto.bcrypt.BCrypt
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.update
import org.jetbrains.exposed.sql.transactions.transaction

object DatabaseSeeder {

    fun seed() {
        transaction {
            seedUsers()
            seedPrizes()
        }
    }

    private fun seedUsers() {
        val passwordHash = BCrypt.withDefaults()
            .hashToString(12, "123456".toCharArray())

        val adminExists = UserTable
            .selectAll()
            .where { UserTable.username eq "admin" }
            .count() > 0

        if (adminExists) {
            UserTable.update({ UserTable.username eq "admin" }) {
                it[this.passwordHash] = passwordHash
                it[role] = "admin"
            }
        } else {
            UserTable.insert {
                it[username] = "admin"
                it[this.passwordHash] = passwordHash
                it[role] = "admin"
            }
        }
    }

    private fun seedPrizes() {
        val hasPrizes = PrizeTable
            .selectAll()
            .count() > 0

        if (hasPrizes) return

        val physics2010Id = PrizeTable.insert {
            it[awardYear] = 2010
            it[category] = "physics"
            it[fullName] = "2010 Physics Nobel Prize"
            it[motivation] = "Prize for groundbreaking experiments regarding graphene"
            it[detailLink] = "https://www.nobelprize.org/prizes/physics/2010/summary/"
        } get PrizeTable.id

        LaureateTable.insert {
            it[prizeId] = physics2010Id
            it[fullName] = "Andre Geim"
            it[portion] = "1/2"
            it[motivation] = "For groundbreaking experiments regarding the two-dimensional material graphene"
            it[portraitUrl] = null
        }

        LaureateTable.insert {
            it[prizeId] = physics2010Id
            it[fullName] = "Konstantin Novoselov"
            it[portion] = "1/2"
            it[motivation] = "For groundbreaking experiments regarding the two-dimensional material graphene"
            it[portraitUrl] = null
        }

        val chemistry2010Id = PrizeTable.insert {
            it[awardYear] = 2010
            it[category] = "chemistry"
            it[fullName] = "2010 Chemistry Nobel Prize"
            it[motivation] = "Prize for palladium-catalyzed cross couplings in organic synthesis"
            it[detailLink] = "https://www.nobelprize.org/prizes/chemistry/2010/summary/"
        } get PrizeTable.id

        LaureateTable.insert {
            it[prizeId] = chemistry2010Id
            it[fullName] = "Richard F. Heck"
            it[portion] = "1/3"
            it[motivation] = "For palladium-catalyzed cross couplings in organic synthesis"
            it[portraitUrl] = null
        }

        LaureateTable.insert {
            it[prizeId] = chemistry2010Id
            it[fullName] = "Ei-ichi Negishi"
            it[portion] = "1/3"
            it[motivation] = "For palladium-catalyzed cross couplings in organic synthesis"
            it[portraitUrl] = null
        }

        LaureateTable.insert {
            it[prizeId] = chemistry2010Id
            it[fullName] = "Akira Suzuki"
            it[portion] = "1/3"
            it[motivation] = "For palladium-catalyzed cross couplings in organic synthesis"
            it[portraitUrl] = null
        }

        val literature2023Id = PrizeTable.insert {
            it[awardYear] = 2023
            it[category] = "literature"
            it[fullName] = "2023 Literature Nobel Prize"
            it[motivation] = "Prize for innovative plays and prose"
            it[detailLink] = "https://www.nobelprize.org/prizes/literature/2023/summary/"
        } get PrizeTable.id

        LaureateTable.insert {
            it[prizeId] = literature2023Id
            it[fullName] = "Jon Fosse"
            it[portion] = "1"
            it[motivation] = "For his innovative plays and prose which give voice to the unsayable"
            it[portraitUrl] = null
        }
    }
}