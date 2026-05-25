package com.example.practice6task4server.domain.repository

import com.example.practice6task4server.domain.model.User

interface UserRepository {
    fun findByUsername(username: String): User?

    fun findById(id: Int): User?
}