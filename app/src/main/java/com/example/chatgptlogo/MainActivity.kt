package com.example.chatgptlogo

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.graphics.Color
import android.graphics.drawable.GradientDrawable

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setBackgroundColor(Color.WHITE)
            setPadding(32, 32, 32, 32)
        }

        val mark = TextView(this).apply {
            text = "◎"
            textSize = 112f
            gravity = Gravity.CENTER
            setTextColor(Color.rgb(16, 163, 127))
        }
        // A simple offline placeholder mark; replace with approved official logo artwork before distribution.
        root.addView(mark, LinearLayout.LayoutParams(240, 240))

        val title = TextView(this).apply {
            text = "ChatGPT"
            textSize = 25f
            setTextColor(Color.rgb(32, 33, 36))
            gravity = Gravity.CENTER
        }
        root.addView(title)
        setContentView(root)
    }
}
