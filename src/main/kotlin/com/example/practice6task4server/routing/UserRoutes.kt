package com.example.practice6task4server.routing

import com.example.practice6task4server.di.AppModule
import com.example.practice6task4server.dto.ErrorResponse
import com.example.practice6task4server.dto.FavoritePrizeResponse
import com.example.practice6task4server.dto.UserResponse
import io.ktor.http.HttpStatusCode
import io.ktor.server.auth.authenticate
import io.ktor.server.auth.jwt.JWTPrincipal
import io.ktor.server.auth.principal
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.delete
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.route

fun Route.userRoutes() {
    authenticate("auth-jwt") {
        route("/users/me") {

            get {
                val username = call.getUsernameFromToken()
                    ?: return@get call.respond(
                        status = HttpStatusCode.Unauthorized,
                        message = ErrorResponse("Пользователь не найден в токене")
                    )

                val user = AppModule.userRepository.findByUsername(username)
                    ?: return@get call.respond(
                        status = HttpStatusCode.NotFound,
                        message = ErrorResponse("Пользователь не найден")
                    )

                call.respond(
                    status = HttpStatusCode.OK,
                    message = UserResponse(
                        id = user.id,
                        username = user.username,
                        role = user.role
                    )
                )
            }

            get("/prizes") {
                val username = call.getUsernameFromToken()
                    ?: return@get call.respond(
                        status = HttpStatusCode.Unauthorized,
                        message = ErrorResponse("Пользователь не найден в токене")
                    )

                val user = AppModule.userRepository.findByUsername(username)
                    ?: return@get call.respond(
                        status = HttpStatusCode.NotFound,
                        message = ErrorResponse("Пользователь не найден")
                    )

                val prizes = AppModule.getFavoritePrizesUseCase(user.id)
                    .map { prize ->
                        FavoritePrizeResponse(
                            id = prize.id,
                            year = prize.year,
                            category = prize.category,
                            fullName = prize.fullName,
                            motivation = prize.motivation,
                            detailLink = prize.detailLink
                        )
                    }

                call.respond(
                    status = HttpStatusCode.OK,
                    message = prizes
                )
            }

            post("/prizes/{prizeId}") {
                val username = call.getUsernameFromToken()
                    ?: return@post call.respond(
                        status = HttpStatusCode.Unauthorized,
                        message = ErrorResponse("Пользователь не найден в токене")
                    )

                val prizeId = call.parameters["prizeId"]?.toIntOrNull()
                    ?: return@post call.respond(
                        status = HttpStatusCode.BadRequest,
                        message = ErrorResponse("Некорректный prizeId")
                    )

                val user = AppModule.userRepository.findByUsername(username)
                    ?: return@post call.respond(
                        status = HttpStatusCode.NotFound,
                        message = ErrorResponse("Пользователь не найден")
                    )

                val added = AppModule.addFavoritePrizeUseCase(
                    userId = user.id,
                    prizeId = prizeId
                )

                if (!added) {
                    call.respond(
                        status = HttpStatusCode.NotFound,
                        message = ErrorResponse("Премия не найдена")
                    )
                    return@post
                }

                call.respond(
                    status = HttpStatusCode.Created,
                    message = mapOf("message" to "Премия добавлена в избранное")
                )
            }

            delete("/prizes/{prizeId}") {
                val username = call.getUsernameFromToken()
                    ?: return@delete call.respond(
                        status = HttpStatusCode.Unauthorized,
                        message = ErrorResponse("Пользователь не найден в токене")
                    )

                val prizeId = call.parameters["prizeId"]?.toIntOrNull()
                    ?: return@delete call.respond(
                        status = HttpStatusCode.BadRequest,
                        message = ErrorResponse("Некорректный prizeId")
                    )

                val user = AppModule.userRepository.findByUsername(username)
                    ?: return@delete call.respond(
                        status = HttpStatusCode.NotFound,
                        message = ErrorResponse("Пользователь не найден")
                    )

                val deleted = AppModule.deleteFavoritePrizeUseCase(
                    userId = user.id,
                    prizeId = prizeId
                )

                if (!deleted) {
                    call.respond(
                        status = HttpStatusCode.NotFound,
                        message = ErrorResponse("Премия не найдена в избранном")
                    )
                    return@delete
                }

                call.respond(
                    status = HttpStatusCode.OK,
                    message = mapOf("message" to "Премия удалена из избранного")
                )
            }
        }
    }
}

private fun io.ktor.server.application.ApplicationCall.getUsernameFromToken(): String? {
    return principal<JWTPrincipal>()
        ?.payload
        ?.getClaim("username")
        ?.asString()
}