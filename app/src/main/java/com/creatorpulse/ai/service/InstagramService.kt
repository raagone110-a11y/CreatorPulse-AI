package com.creatorpulse.ai.service

import com.creatorpulse.ai.data.TokenConfig
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject
import java.util.concurrent.TimeUnit

data class CommentItem(
    val id: String,
    val text: String,
    val username: String,
    val mediaId: String = ""
)

class InstagramService(private val config: TokenConfig) {

    private val client = OkHttpClient.Builder()
        .connectTimeout(20, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .build()

    fun fetchRecentComments(limit: Int = 10): List<CommentItem> {
        if (config.metaToken.isBlank()) return emptyList()
        return try {
            // Requires Instagram Business Account ID linked to the token
            // Placeholder: returns empty until user provides IG Business Account ID
            // Real call would be: GET /{ig-user-id}/media then comments
            emptyList()
        } catch (e: Exception) {
            emptyList()
        }
    }

    fun replyToComment(commentId: String, message: String): Boolean {
        if (config.metaToken.isBlank() || commentId.isBlank()) return false
        return try {
            val url = "https://graph.facebook.com/v21.0/$commentId/replies?message=${java.net.URLEncoder.encode(message, "UTF-8")}&access_token=${config.metaToken}"
            val req = Request.Builder().url(url).post(okhttp3.RequestBody.create(null, ByteArray(0))).build()
            client.newCall(req).execute().use { it.isSuccessful }
        } catch (e: Exception) {
            false
        }
    }

    fun getBestPostingHours(): List<Int> {
        // Simplified: return common high-engagement hours for IG
        // Real implementation would analyze insights API
        return listOf(11, 13, 19, 21)
    }
}
