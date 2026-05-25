package com.example.practice6task4server.plugins

import com.example.practice6task4server.dto.ErrorResponse
import com.example.practice6task4server.security.JwtConfig
import io.ktor.http.HttpStatusCode
import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.auth.Authentication
import io.ktor.server.auth.jwt.jwt
import io.ktor.server.response.respond
import io.ktor.server.auth.authentication

fun Application.configureSecurity() {
    install(Authentication) {
        jwt("auth-jwt") {
            realm = JwtConfig.REALM

            verifier(JwtConfig.getVerifier())

            validate { credential ->
                val username = credential.payload.getClaim("username").asString()

                if (!username.isNullOrBlank()) {
                    io.ktor.server.auth.jwt.JWTPrincipal(credential.payload)
                } else {
                    null
                }
            }

            challenge { _, _ ->
                call.respond(
                    status = HttpStatusCode.Unauthorized,
                    message = ErrorResponse("Требуется авторизация")
                )
            }
        }
    }
}