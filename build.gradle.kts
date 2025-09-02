plugins {
    kotlin("jvm") version "1.9.0"
    application
}

application {
    mainClass.set("ApplicationKt")
}

dependencies {
    implementation("io.ktor:ktor-server-core:2.3.4")
    implementation("io.ktor:ktor-server-netty:2.3.4")
    implementation("io.ktor:ktor-server-content-negotiation:2.3.4")
    implementation("io.ktor:ktor-serialization-kotlinx-json:2.3.4")
    // MCP dependencies (replace with actual group/artifact/version)
    implementation("com.github.modelcontext:mcp-server:1.0.0")
    implementation("com.github.modelcontext:mcp-client:1.0.0")
    testImplementation("io.ktor:ktor-server-tests:2.3.4")
    testImplementation("org.jetbrains.kotlin:kotlin-test-junit:1.9.0")
}

repositories {
    mavenCentral()
}
