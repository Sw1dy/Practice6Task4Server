package com.example.practice6task4server.plugins

import com.example.practice6task4server.routing.authRoutes
import com.example.practice6task4server.routing.prizeRoutes
import io.ktor.server.application.Application
import io.ktor.server.response.respondText
import io.ktor.server.routing.get
import io.ktor.server.routing.routing
import com.example.practice6task4server.routing.userRoutes

fun Application.configureRouting() {
    routing {
        get("/") {
            call.respondText("Nobel Prize API server is running")
        }

        authRoutes()
        prizeRoutes()
        userRoutes()
    }
}