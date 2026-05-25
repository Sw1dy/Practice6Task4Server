package com.example.practice6task4server.routing

import com.example.practice6task4server.di.AppModule
import com.example.practice6task4server.dto.ErrorResponse
import com.example.practice6task4server.dto.LoginRequest
import com.example.practice6task4server.dto.LoginResponse
import io.ktor.http.HttpStatusCode
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.post
import io.ktor.server.routing.route

fun Route.authRoutes() {
    route("/auth") {
        post("/login") {
            val request = call.receive<LoginRequest>()

            val token = AppModule.authService.login(
                username = request.username,
                password = request.password
            )

            if (token == null) {
                call.respond(
                    status = HttpStatusCode.Unauthorized,
                    message = ErrorResponse("Неверный логин или пароль")
                )
                return@post
            }

            call.respond(
                status = HttpStatusCode.OK,
                message = LoginResponse(token = token)
            )
        }
    }
}