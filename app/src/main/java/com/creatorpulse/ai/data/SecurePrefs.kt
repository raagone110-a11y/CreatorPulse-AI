package com.creatorpulse.ai.data

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey

class SecurePrefs(context: Context) {

    private val masterKey = MasterKey.Builder(context)
        .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
        .build()

    private val prefs = EncryptedSharedPreferences.create(
        context,
        "creator_pulse_vault",
        masterKey,
        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
    )

    fun save(config: TokenConfig) {
        prefs.edit()
            .putString("meta_token", config.metaToken)
            .putString("youtube_key", config.youtubeKey)
            .putString("gmail_pass", config.gmailAppPassword)
            .putString("gmail_addr", config.gmailAddress)
            .putString("llm_key", config.llmApiKey)
            .putString("llm_provider", config.llmProvider)
            .putString("reply_tone", config.replyTone)
            .putBoolean("auto_reply", config.autoReplyEnabled)
            .apply()
    }

    fun load(): TokenConfig {
        return TokenConfig(
            metaToken = prefs.getString("meta_token", "") ?: "",
            youtubeKey = prefs.getString("youtube_key", "") ?: "",
            gmailAppPassword = prefs.getString("gmail_pass", "") ?: "",
            gmailAddress = prefs.getString("gmail_addr", "") ?: "",
            llmApiKey = prefs.getString("llm_key", "") ?: "",
            llmProvider = prefs.getString("llm_provider", "gemini") ?: "gemini",
            replyTone = prefs.getString("reply_tone", "friendly") ?: "friendly",
            autoReplyEnabled = prefs.getBoolean("auto_reply", false)
        )
    }
}
