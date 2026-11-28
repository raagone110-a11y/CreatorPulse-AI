package com.creatorpulse.ai.insight

import com.creatorpulse.ai.data.TokenConfig
import com.creatorpulse.ai.service.FacebookService
import com.creatorpulse.ai.service.InstagramService
import com.creatorpulse.ai.service.YouTubeService
import java.util.Calendar

data class BestTimeSuggestion(
    val hour: Int,
    val minute: Int,
    val reason: String,
    val platforms: List<String>
)

class InsightAnalyzer(private val config: TokenConfig) {

    private val ig = InstagramService(config)
    private val fb = FacebookService(config)
    private val yt = YouTubeService(config)

    fun suggestBestTime(): BestTimeSuggestion {
        val hours = mutableListOf<Int>()
        hours.addAll(ig.getBestPostingHours())
        hours.addAll(fb.getBestPostingHours())
        hours.addAll(yt.getBestPostingHours())

        val bestHour = if (hours.isEmpty()) 19 else {
            hours.groupingBy { it }.eachCount().maxByOrNull { it.value }?.key ?: 19
        }

        val cal = Calendar.getInstance()
        val nowHour = cal.get(Calendar.HOUR_OF_DAY)

        val targetHour = if (bestHour > nowHour) bestHour else bestHour // next occurrence logic simplified

        return BestTimeSuggestion(
            hour = targetHour,
            minute = 0,
            reason = "Peak audience overlap across platforms",
            platforms = listOf("Instagram", "Facebook", "YouTube")
        )
    }
}
