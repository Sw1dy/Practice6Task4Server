package com.example.practice6task4server.security

class AuthService {

    fun login(username: String, password: String): String? {
        return if (username == "admin" && password == "123456") {
            JwtConfig.generateToken(username)
        } else {
            null
        }
    }
}