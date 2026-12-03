
package com.peeboa.telex

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.Switch
import android.widget.TextView

class MainActivity : Activity() {

    private var protectionEnabled = true
    private lateinit var statusText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 40, 28, 28)
            setBackgroundColor(Color.rgb(15, 17, 30))
        }

        val title = TextView(this).apply {
            text = "Peeboa TeleX"
            textSize = 30f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "Your conversations. Your control."
            textSize = 14f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        statusText = TextView(this).apply {
            textSize = 18f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(12, 40, 12, 25)
        }

        val protectionSwitch = Switch(this).apply {
            text = "Discovery Protection"
            textSize = 18f
            setTextColor(Color.WHITE)
            isChecked = true

            setOnCheckedChangeListener { _, checked ->
                protectionEnabled = checked
                updateStatus()
            }
        }

        val info = TextView(this).apply {
            text = "Protect your access to new groups and channels."
            textSize = 14f
            setTextColor(Color.LTGRAY)
            setPadding(0, 25, 0, 25)
        }

        val settingsButton = Button(this).apply {
            text = "Settings"
        }

        root.addView(title)
        root.addView(subtitle)
        root.addView(statusText)
        root.addView(protectionSwitch)
        root.addView(info)
        root.addView(settingsButton)

        setContentView(root)
        updateStatus()
    }

    private fun updateStatus() {
        statusText.text = if (protectionEnabled) {
            "PROTECTION ENABLED"
        } else {
            "PROTECTION DISABLED"
        }
    }
}
