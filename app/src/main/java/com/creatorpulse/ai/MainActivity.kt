package com.creatorpulse.ai

import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val scroll = ScrollView(this)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 48, 48, 48)
            setBackgroundColor(Color.parseColor("#121212"))
        }

        root.addView(TextView(this).apply {
            text = "CreatorPulse AI"
            setTextColor(Color.WHITE)
            textSize = 24f
            gravity = Gravity.CENTER
            setPadding(0, 16, 0, 8)
        })

        root.addView(TextView(this).apply {
            text = "Personal insights + auto-reply"
            setTextColor(Color.GRAY)
            textSize = 14f
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, 32)
        })

        root.addView(TextView(this).apply {
            text = "Best time today: 19:00\nPeak audience overlap"
            setTextColor(Color.parseColor("#B388FF"))
            textSize = 16f
            setPadding(0, 0, 0, 24)
        })

        root.addView(section("API Vault (paste your keys)"))

        root.addView(input("Meta Graph Token"))
        root.addView(input("YouTube API Key"))
        root.addView(input("Gmail Address"))
        root.addView(input("Gmail App Password"))
        root.addView(input("Gemini / OpenAI Key"))

        root.addView(Switch(this).apply {
            text = "Auto-Reply Engine"
            setTextColor(Color.WHITE)
            setPadding(0, 32, 0, 16)
        })

        root.addView(Button(this).apply {
            text = "Save & Start"
            setBackgroundColor(Color.parseColor("#7C4DFF"))
            setTextColor(Color.WHITE)
            setPadding(0, 24, 0, 24)
        })

        root.addView(TextView(this).apply {
            text = "Keys are stored locally on this device."
            setTextColor(Color.LTGRAY)
            textSize = 13f
            setPadding(0, 24, 0, 0)
        })

        scroll.addView(root)
        setContentView(scroll)
    }

    private fun section(t: String) = TextView(this).apply {
        text = t
        setTextColor(Color.parseColor("#B388FF"))
        textSize = 15f
        setPadding(0, 24, 0, 12)
    }

    private fun input(hint: String) = EditText(this).apply {
        this.hint = hint
        setHintTextColor(Color.GRAY)
        setTextColor(Color.WHITE)
        setBackgroundColor(Color.parseColor("#1E1E1E"))
        setPadding(32, 28, 32, 28)
        textSize = 14f
    }
}
