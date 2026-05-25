package com.example.practice6task4server.routing

import com.example.practice6task4server.di.AppModule
import com.example.practice6task4server.dto.ErrorResponse
import com.example.practice6task4server.dto.toResponse
import io.ktor.http.HttpStatusCode
import io.ktor.server.auth.authenticate
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.get
import io.ktor.server.routing.route

fun Route.prizeRoutes() {
    authenticate("auth-jwt") {
        route("/prizes") {

            get {
                val prizes = AppModule.getPrizesUseCase()
                    .map { prize -> prize.toResponse() }

                call.respond(
                    status = HttpStatusCode.OK,
                    message = prizes
                )
            }

            get("/{year}/{category}") {
                val year = call.parameters["year"]?.toIntOrNull()
                val category = call.parameters["category"]

                if (year == null || category.isNullOrBlank()) {
                    call.respond(
                        status = HttpStatusCode.BadRequest,
                        message = ErrorResponse("Некорректные параметры year или category")
                    )
                    return@get
                }

                val prize = AppModule.getPrizeDetailUseCase(
                    year = year,
                    category = category
                )

                if (prize == null) {
                    call.respond(
                        status = HttpStatusCode.NotFound,
                        message = ErrorResponse("Премия не найдена")
                    )
                    return@get
                }

                call.respond(
                    status = HttpStatusCode.OK,
                    message = prize.toResponse()
                )
            }

            get("/{year}/{category}/laureates") {
                val year = call.parameters["year"]?.toIntOrNull()
                val category = call.parameters["category"]

                if (year == null || category.isNullOrBlank()) {
                    call.respond(
                        status = HttpStatusCode.BadRequest,
                        message = ErrorResponse("Некорректные параметры year или category")
                    )
                    return@get
                }

                val laureates = AppModule.getPrizeLaureatesUseCase(
                    year = year,
                    category = category
                )

                if (laureates == null) {
                    call.respond(
                        status = HttpStatusCode.NotFound,
                        message = ErrorResponse("Лауреаты не найдены")
                    )
                    return@get
                }

                call.respond(
                    status = HttpStatusCode.OK,
                    message = laureates.map { laureate -> laureate.toResponse() }
                )
            }
        }
    }
}