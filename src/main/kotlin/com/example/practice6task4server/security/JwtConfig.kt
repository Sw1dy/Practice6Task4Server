package com.example.practice6task4server.security

import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import java.util.Date

object JwtConfig {

    private const val SECRET = "my-super-secret-jwt-key-should-be-at-least-32-symbols"
    private const val ISSUER = "practice6-task4-server"
    private const val AUDIENCE = "nobel-prize-api-users"
    const val REALM = "nobel-prize-api"

    private const val EXPIRATION_TIME_MILLIS = 30 * 60 * 1000L

    val algorithm: Algorithm = Algorithm.HMAC256(SECRET)

    fun generateToken(username: String): String {
        val now = System.currentTimeMillis()

        return JWT.create()
            .withIssuer(ISSUER)
            .withAudience(AUDIENCE)
            .withClaim("username", username)
            .withExpiresAt(Date(now + EXPIRATION_TIME_MILLIS))
            .sign(algorithm)
    }

    fun getVerifier() = JWT
        .require(algorithm)
        .withIssuer(ISSUER)
        .withAudience(AUDIENCE)
        .build()
}