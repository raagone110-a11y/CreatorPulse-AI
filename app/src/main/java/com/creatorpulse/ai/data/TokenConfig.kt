package com.creatorpulse.ai.data

data class TokenConfig(
    val metaToken: String = "",
    val youtubeKey: String = "",
    val gmailAppPassword: String = "",
    val gmailAddress: String = "",
    val llmApiKey: String = "",
    val llmProvider: String = "gemini", // gemini or openai
    val replyTone: String = "friendly",
    val autoReplyEnabled: Boolean = false
)
