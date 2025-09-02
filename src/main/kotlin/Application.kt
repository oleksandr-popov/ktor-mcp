import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.request.*
import io.ktor.server.routing.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.serialization.kotlinx.json.*

fun main() {
    embeddedServer(Netty, port = 8080) {
        install(ContentNegotiation) {
            json()
        }
        routing {
            get("/") {
                call.respondText("Hello from Ktor MCP server!")
            }
            // Sample MCP endpoint (replace with actual implementation)
            post("/mcp") {
                val request = call.receiveText()
                call.respondText("MCP request received: $request")
            }
        }
    }.start(wait = true)
}
