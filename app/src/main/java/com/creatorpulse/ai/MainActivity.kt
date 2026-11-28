package com.creatorpulse.ai

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.view.Gravity
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.creatorpulse.ai.data.SecurePrefs
import com.creatorpulse.ai.data.TokenConfig
import com.creatorpulse.ai.insight.InsightAnalyzer
import com.creatorpulse.ai.service.AutoReplyService

class MainActivity : AppCompatActivity() {

    private lateinit var prefs: SecurePrefs
    private lateinit var statusText: TextView
    private lateinit var bestTimeText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        prefs = SecurePrefs(this)
        requestNotifPermission()
        showMainScreen()
    }

    private fun requestNotifPermission() {
        if (Build.VERSION.SDK_INT >= 33 && ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.POST_NOTIFICATIONS), 100)
        }
    }

    private fun showMainScreen() {
        val scroll = ScrollView(this)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 48, 48, 48)
            setBackgroundColor(Color.parseColor("#121212"))
        }

        root.addView(title("CreatorPulse AI"))
        root.addView(subtitle("Personal insights + auto-reply"))

        bestTimeText = TextView(this).apply {
            setTextColor(Color.parseColor("#B388FF"))
            textSize = 16f
            setPadding(0, 32, 0, 16)
        }
        root.addView(bestTimeText)
        refreshBestTime()

        root.addView(section("API Vault (paste your keys)"))

        val metaInput = input("Meta Graph Token")
        val ytInput = input("YouTube API Key")
        val gmailAddr = input("Gmail Address")
        val gmailPass = input("Gmail App Password")
        val llmKey = input("Gemini / OpenAI Key")

        val config = prefs.load()
        metaInput.setText(config.metaToken)
        ytInput.setText(config.youtubeKey)
        gmailAddr.setText(config.gmailAddress)
        gmailPass.setText(config.gmailAppPassword)
        llmKey.setText(config.llmApiKey)

        root.addView(metaInput)
        root.addView(ytInput)
        root.addView(gmailAddr)
        root.addView(gmailPass)
        root.addView(llmKey)

        val toggle = Switch(this).apply {
            text = "Auto-Reply Engine"
            setTextColor(Color.WHITE)
            isChecked = config.autoReplyEnabled
            setPadding(0, 32, 0, 16)
        }
        root.addView(toggle)

        statusText = TextView(this).apply {
            setTextColor(Color.LTGRAY)
            textSize = 13f
        }
        root.addView(statusText)

        root.addView(button("Save & Start") {
            val newConfig = TokenConfig(
                metaToken = metaInput.text.toString().trim(),
                youtubeKey = ytInput.text.toString().trim(),
                gmailAddress = gmailAddr.text.toString().trim(),
                gmailAppPassword = gmailPass.text.toString().trim(),
                llmApiKey = llmKey.text.toString().trim(),
                autoReplyEnabled = toggle.isChecked
            )
            prefs.save(newConfig)
            if (toggle.isChecked) {
                startForegroundService(Intent(this, AutoReplyService::class.java))
                statusText.text = "Saved. Auto-reply engine started."
            } else {
                statusText.text = "Saved. Auto-reply is OFF."
            }
            refreshBestTime()
        })

        scroll.addView(root)
        setContentView(scroll)
    }

    private fun refreshBestTime() {
        val suggestion = InsightAnalyzer(prefs.load()).suggestBestTime()
        bestTimeText.text = "Best time today: ${suggestion.hour}:00\n${suggestion.reason}"
    }

    private fun title(t: String) = TextView(this).apply {
        text = t
        setTextColor(Color.WHITE)
        textSize = 24f
        gravity = Gravity.CENTER
        setPadding(0, 16, 0, 8)
    }

    private fun subtitle(t: String) = TextView(this).apply {
        text = t
        setTextColor(Color.GRAY)
        textSize = 14f
        gravity = Gravity.CENTER
    }

    private fun section(t: String) = TextView(this).apply {
        text = t
        setTextColor(Color.parseColor("#B388FF"))
        textSize = 15f
        setPadding(0, 32, 0, 12)
    }

    private fun input(hint: String) = EditText(this).apply {
        this.hint = hint
        setHintTextColor(Color.GRAY)
        setTextColor(Color.WHITE)
        setBackgroundColor(Color.parseColor("#1E1E1E"))
        setPadding(32, 28, 32, 28)
        textSize = 14f
    }

    private fun button(label: String, onClick: () -> Unit) = Button(this).apply {
        text = label
        setBackgroundColor(Color.parseColor("#7C4DFF"))
        setTextColor(Color.WHITE)
        setOnClickListener { onClick() }
        setPadding(0, 24, 0, 24)
    }
}
