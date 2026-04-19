package com.yatish.booking.di.book

import android.content.Context
import okhttp3.Interceptor
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.Protocol
import okhttp3.Response
import okhttp3.ResponseBody.Companion.toResponseBody

class StubInterceptor(private val context: Context) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val url = chain.request().url.toString()

        Thread.sleep(300)

        val (stubFile, responseCode) = resolveStub(url)

        val json = try {
            context.assets.open("stubs/$stubFile")
                .bufferedReader()
                .readText()
        } catch (e: Exception) {
            """{"error" : "stub not found"}"""
        }

        return Response.Builder()
            .code(responseCode)
            .message(if (responseCode == 200) "OK" else "Error")
            .request(chain.request())
            .protocol(Protocol.HTTP_1_1)
            .body(json.toResponseBody("application/json".toMediaType()))
            .build()
    }

    private fun resolveStub(url: String): Pair<String, Int> = when {
        url.contains("/book") -> "Book.json" to 200
        url.contains("/history") -> "Books.json" to 200
        else -> "error.json" to 400
    }

}
