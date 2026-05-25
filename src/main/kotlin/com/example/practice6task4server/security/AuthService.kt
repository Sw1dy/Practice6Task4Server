package com.example.practice6task4server.security

import com.example.practice6task4server.domain.repository.UserRepository
import at.favre.lib.crypto.bcrypt.BCrypt

class AuthService(
    private val userRepository: UserRepository
) {
    fun login(username: String, password: String): String? {
        val user = userRepository.findByUsername(username)
            ?: return null

        val passwordIsValid = BCrypt.verifyer()
            .verify(password.toCharArray(), user.passwordHash)
            .verified

        if (!passwordIsValid) {
            return null
        }

        return JwtConfig.generateToken(username)
    }
}