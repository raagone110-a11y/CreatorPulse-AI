package com.creatorpulse.ai.service

import com.creatorpulse.ai.data.TokenConfig

data class EmailItem(
    val id: String,
    val from: String,
    val subject: String,
    val snippet: String
)

class EmailService(private val config: TokenConfig) {

    fun fetchUnread(limit: Int = 5): List<EmailItem> {
        if (config.gmailAddress.isBlank() || config.gmailAppPassword.isBlank()) {
            return emptyList()
        }
        // IMAP implementation would go here (JavaMail or similar)
        // Kept empty for minimal dependencies & size
        return emptyList()
    }

    fun sendReply(to: String, subject: String, body: String): Boolean {
        // SMTP reply placeholder
        return false
    }
}
