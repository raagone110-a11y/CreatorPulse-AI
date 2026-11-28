package com.creatorpulse.ai.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.creatorpulse.ai.data.SecurePrefs
import com.creatorpulse.ai.service.AutoReplyService

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        if (intent?.action == Intent.ACTION_BOOT_COMPLETED) {
            val config = SecurePrefs(context).load()
            if (config.autoReplyEnabled) {
                context.startForegroundService(Intent(context, AutoReplyService::class.java))
            }
        }
    }
}
