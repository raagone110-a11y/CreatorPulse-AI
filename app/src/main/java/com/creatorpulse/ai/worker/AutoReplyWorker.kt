package com.creatorpulse.ai.worker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.creatorpulse.ai.ai.LlmClient
import com.creatorpulse.ai.data.SecurePrefs
import com.creatorpulse.ai.service.FacebookService
import com.creatorpulse.ai.service.InstagramService
import com.creatorpulse.ai.service.YouTubeService

class AutoReplyWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        val prefs = SecurePrefs(applicationContext)
        val config = prefs.load()

        if (!config.autoReplyEnabled || config.llmApiKey.isBlank()) {
            return Result.success()
        }

        val llm = LlmClient(config)
        val ig = InstagramService(config)
        val fb = FacebookService(config)
        val yt = YouTubeService(config)

        try {
            // Instagram
            ig.fetchRecentComments().forEach { comment ->
                val reply = llm.generateReply(comment.text, "Instagram")
                ig.replyToComment(comment.id, reply)
            }

            // Facebook
            fb.fetchRecentComments().forEach { comment ->
                val reply = llm.generateReply(comment.text, "Facebook")
                fb.replyToComment(comment.id, reply)
            }

            // YouTube (limited without OAuth)
            yt.fetchRecentComments().forEach { comment ->
                val reply = llm.generateReply(comment.text, "YouTube")
                yt.replyToComment(comment.id, reply)
            }

            return Result.success()
        } catch (e: Exception) {
            return Result.retry()
        }
    }
}
