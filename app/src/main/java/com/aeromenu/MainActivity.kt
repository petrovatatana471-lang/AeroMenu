package com.aeromenu

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(24, 32, 24, 32)
            setBackgroundColor(Color.rgb(15, 18, 28))
        }

        val title = TextView(this).apply {
            text = "AERO MENU"
            textSize = 30f
            setTextColor(Color.rgb(0, 230, 180))
            gravity = Gravity.CENTER
        }

        root.addView(title)

        val subtitle = TextView(this).apply {
            text = "STANDALONE CONTROL PANEL"
            textSize = 13f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        root.addView(subtitle)

        val options = listOf(
            "HOME",
            "ESP (DEMO)",
            "FARM (DEMO)",
            "LOOT (DEMO)",
            "TELEPORT (DEMO)"
        )

        options.forEach { option ->
            val button = Button(this).apply {
                text = option
                textSize = 16f
                setTextColor(Color.WHITE)
                setBackgroundColor(Color.rgb(30, 45, 60))
            }
            root.addView(
                button,
                LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    60
                ).apply {
                    setMargins(0, 12, 0, 0)
                }
            )
        }

        setContentView(root)
    }
}
