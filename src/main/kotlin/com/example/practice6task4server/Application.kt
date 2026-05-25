package com.example.practice6task4server

import com.example.practice6task4server.data.database.DatabaseFactory
import com.example.practice6task4server.plugins.configureLogging
import com.example.practice6task4server.plugins.configureRouting
import com.example.practice6task4server.plugins.configureSecurity
import com.example.practice6task4server.plugins.configureSerialization
import io.ktor.server.application.Application
import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty
import com.example.practice6task4server.plugins.configureCors
import com.example.practice6task4server.plugins.configureStatusPages

fun main() {
    embeddedServer(
        factory = Netty,
        port = 8080,
        host = "0.0.0.0",
        module = Application::module
    ).start(wait = true)
}

fun Application.module() {
    DatabaseFactory.init()

    configureLogging()
    configureSerialization()
    configureStatusPages()
    configureCors()
    configureSecurity()
    configureRouting()
}