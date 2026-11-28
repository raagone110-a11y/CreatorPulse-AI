package com.creatorpulse.ai.ai

import com.creatorpulse.ai.data.TokenConfig
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.util.concurrent.TimeUnit

class LlmClient(private val config: TokenConfig) {

    private val client = OkHttpClient.Builder()
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .build()

    fun generateReply(commentText: String, platform: String): String {
        val prompt = """You are a helpful social media manager.
Tone: ${config.replyTone}
Platform: $platform
Write a short, natural reply (max 2 sentences) to this comment/email:
"$commentText"
Reply only with the text, no quotes or extra explanation.""".trim()

        return try {
            if (config.llmProvider == "openai") callOpenAi(prompt)
            else callGemini(prompt)
        } catch (e: Exception) {
            "Thanks for your comment!"
        }
    }

    private fun callGemini(prompt: String): String {
        val url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash:generateContent?key=${config.llmApiKey}"
        val body = JSONObject()
            .put("contents", JSONArray().put(
                JSONObject().put("parts", JSONArray().put(JSONObject().put("text", prompt)))
            ))
            .toString()
            .toRequestBody("application/json".toMediaType())

        val req = Request.Builder().url(url).post(body).build()
        client.newCall(req).execute().use { resp ->
            val json = JSONObject(resp.body?.string() ?: "{}")
            return json.getJSONArray("candidates")
                .getJSONObject(0)
                .getJSONObject("content")
                .getJSONArray("parts")
                .getJSONObject(0)
                .getString("text")
                .trim()
        }
    }

    private fun callOpenAi(prompt: String): String {
        val body = JSONObject()
            .put("model", "gpt-4o-mini")
            .put("messages", JSONArray().put(
                JSONObject().put("role", "user").put("content", prompt)
            ))
            .put("max_tokens", 100)
            .toString()
            .toRequestBody("application/json".toMediaType())

        val req = Request.Builder()
            .url("https://api.openai.com/v1/chat/completions")
            .addHeader("Authorization", "Bearer ${config.llmApiKey}")
            .post(body)
            .build()

        client.newCall(req).execute().use { resp ->
            val json = JSONObject(resp.body?.string() ?: "{}")
            return json.getJSONArray("choices")
                .getJSONObject(0)
                .getJSONObject("message")
                .getString("content")
                .trim()
        }
    }
}
