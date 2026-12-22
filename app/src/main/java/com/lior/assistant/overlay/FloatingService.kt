package com.lior.assistant.overlay

import android.app.Service
import android.content.Intent
import android.graphics.PixelFormat
import android.os.IBinder
import android.view.Gravity
import android.view.WindowManager
import android.widget.TextView
import android.graphics.Color
import android.graphics.Typeface
import android.view.View
import android.widget.LinearLayout
import android.widget.EditText
import android.widget.Button

class FloatingService : Service() {
    private lateinit var windowManager: WindowManager
    private var orb: View? = null
    private var panel: View? = null

    override fun onCreate() {
        super.onCreate()
        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager
        showOrb()
    }

    private fun overlayParams(width: Int, height: Int): WindowManager.LayoutParams =
        WindowManager.LayoutParams(
            width, height,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        ).apply { gravity = Gravity.TOP or Gravity.END; x = 24; y = 220 }

    private fun showOrb() {
        if (orb != null) return
        val bubble = TextView(this).apply {
            text = "L"
            textSize = 22f
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
            setBackgroundColor(Color.rgb(54, 117, 210))
            elevation = 12f
            setOnClickListener { showPanel() }
        }
        orb = bubble
        windowManager.addView(bubble, overlayParams(58, 58))
    }

    private fun showPanel() {
        if (panel != null) {
            windowManager.removeView(panel)
            panel = null
            return
        }
        val container = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 24, 28, 24)
            setBackgroundColor(Color.rgb(16, 25, 42))
        }
        val heading = TextView(this).apply {
            text = "LIOR  •  Your AI companion"
            textSize = 18f
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
        }
        val message = TextView(this).apply {
            text = "Hello. I'm LIOR. The first step is working. My AI brain will be connected in a later milestone."
            textSize = 14f
            setTextColor(Color.LTGRAY)
            setPadding(0, 18, 0, 18)
        }
        val input = EditText(this).apply {
            hint = "Type a message..."
            setHintTextColor(Color.GRAY)
            setTextColor(Color.WHITE)
            setSingleLine(false)
        }
        val send = Button(this).apply {
            text = "Send"
            setOnClickListener {
                message.text = "Message received: ${input.text}"
                input.text.clear()
            }
        }
        val close = Button(this).apply {
            text = "Close"
            setOnClickListener {
                panel?.let { windowManager.removeView(it) }
                panel = null
            }
        }
        container.addView(heading)
        container.addView(message)
        container.addView(input, LinearLayout.LayoutParams(-1, 120))
        container.addView(send)
        container.addView(close)
        panel = container
        val params = overlayParams( WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT).apply {
            gravity = Gravity.CENTER
            flags = WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL
        }
        windowManager.addView(container, params)
    }

    override fun onDestroy() {
        orb?.let { windowManager.removeView(it) }
        panel?.let { windowManager.removeView(it) }
        orb = null
        panel = null
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
