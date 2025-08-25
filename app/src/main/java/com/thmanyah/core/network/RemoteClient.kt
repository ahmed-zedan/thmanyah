package com.thmanyah.core.network

import android.util.Log
import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.header
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton
import com.thmanyah.BuildConfig

@Singleton
class RemoteClient @Inject constructor() {
    val client = HttpClient(OkHttp) {
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
                prettyPrint = true
                explicitNulls = false
            })
        }
        install(Logging) {
            level = if (BuildConfig.DEBUG) LogLevel.ALL else LogLevel.NONE
            logger = object : io.ktor.client.plugins.logging.Logger {
                override fun log(message: String) {
                    Log.i("HttpClient", message)
                }
            }
        }

        defaultRequest {
            header("Content-Type", "application/json")
        }
    }
}
