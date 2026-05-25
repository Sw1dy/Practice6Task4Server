package com.example.practice6task4server.data.repository

import com.example.practice6task4server.data.database.UserTable
import com.example.practice6task4server.domain.model.User
import com.example.practice6task4server.domain.repository.UserRepository
import org.jetbrains.exposed.sql.ResultRow
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.transactions.transaction

class UserRepositoryImpl : UserRepository {

    override fun findByUsername(username: String): User? {
        return transaction {
            UserTable
                .selectAll()
                .where { UserTable.username eq username }
                .map { row -> row.toUser() }
                .firstOrNull()
        }
    }

    override fun findById(id: Int): User? {
        return transaction {
            UserTable
                .selectAll()
                .where { UserTable.id eq id }
                .map { row -> row.toUser() }
                .firstOrNull()
        }
    }

    private fun ResultRow.toUser(): User {
        return User(
            id = this[UserTable.id].value,
            username = this[UserTable.username],
            passwordHash = this[UserTable.passwordHash],
            role = this[UserTable.role]
        )
    }
}