plugins {
    kotlin("jvm") version "2.0.21"
    kotlin("plugin.serialization") version "2.0.21"
    application
}

group = "com.example.practice6task4server"
version = "1.0.0"

repositories {
    mavenCentral()
}

application {
    mainClass.set("com.example.practice6task4server.ApplicationKt")
}

dependencies {
    // Ktor Server
    implementation("io.ktor:ktor-server-core-jvm:3.0.0")
    implementation("io.ktor:ktor-server-netty-jvm:3.0.0")

    // JSON
    implementation("io.ktor:ktor-server-content-negotiation-jvm:3.0.0")
    implementation("io.ktor:ktor-serialization-kotlinx-json-jvm:3.0.0")

    // JWT authorization
    implementation("io.ktor:ktor-server-auth-jvm:3.0.0")
    implementation("io.ktor:ktor-server-auth-jwt-jvm:3.0.0")

    // Logging
    implementation("io.ktor:ktor-server-call-logging-jvm:3.0.0")
    implementation("ch.qos.logback:logback-classic:1.5.6")

    // Tests
    testImplementation(kotlin("test"))
    testImplementation("io.ktor:ktor-server-test-host-jvm:3.0.0")
}

tasks.test {
    useJUnitPlatform()
}