package com.creatorpulse.ai.service

import com.creatorpulse.ai.data.TokenConfig
import okhttp3.OkHttpClient
import okhttp3.Request
import java.util.concurrent.TimeUnit

class FacebookService(private val config: TokenConfig) {

    private val client = OkHttpClient.Builder()
        .connectTimeout(20, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .build()

    fun fetchRecentComments(limit: Int = 10): List<CommentItem> {
        if (config.metaToken.isBlank()) return emptyList()
        // Placeholder - needs Page ID
        return emptyList()
    }

    fun replyToComment(commentId: String, message: String): Boolean {
        if (config.metaToken.isBlank() || commentId.isBlank()) return false
        return try {
            val url = "https://graph.facebook.com/v21.0/$commentId/comments?message=${java.net.URLEncoder.encode(message, "UTF-8")}&access_token=${config.metaToken}"
            val req = Request.Builder().url(url).post(okhttp3.RequestBody.create(null, ByteArray(0))).build()
            client.newCall(req).execute().use { it.isSuccessful }
        } catch (e: Exception) {
            false
        }
    }

    fun getBestPostingHours(): List<Int> {
        return listOf(9, 12, 15, 20)
    }
}
