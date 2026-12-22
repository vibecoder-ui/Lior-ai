package com.lior.assistant.overlay

import android.app.Service
import android.content.Intent
import android.graphics.Color
import android.graphics.PixelFormat
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.IBinder
import android.view.Gravity
import android.view.WindowManager
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.view.View

class FloatingService : Service() {
    private lateinit var windowManager: WindowManager
    private var orb: View? = null
    private var panel: View? = null

    private val black = Color.rgb(9, 9, 10)
    private val surface = Color.rgb(24, 20, 21)
    private val red = Color.rgb(224, 32, 32)
    private val muted = Color.rgb(170, 158, 160)

    override fun onCreate() {
        super.onCreate()
        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager
        showOrb()
    }

    private fun shape(color: Int, radius: Float, strokeColor: Int? = null): GradientDrawable =
        GradientDrawable().apply {
            setColor(color)
            cornerRadius = radius
            strokeColor?.let { setStroke(1, it) }
        }

    private fun overlayParams(width: Int, height: Int): WindowManager.LayoutParams =
        WindowManager.LayoutParams(
            width, height,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.TOP or Gravity.END
            x = 22
            y = 220
        }

    private fun showOrb() {
        if (orb != null) return
        val bubble = TextView(this).apply {
            text = "L"
            textSize = 24f
            setTextColor(Color.WHITE)
            typeface = Typeface.create("sans-serif-black", Typeface.BOLD)
            gravity = Gravity.CENTER
            background = GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                intArrayOf(Color.rgb(255, 75, 75), red, Color.rgb(105, 8, 18))
            ).apply {
                shape = GradientDrawable.OVAL
                setStroke(3, Color.rgb(110, 30, 34))
            }
            elevation = 18f
            setOnClickListener { showPanel() }
        }
        orb = bubble
        windowManager.addView(bubble, overlayParams(62, 62))
    }

    private fun showPanel() {
        if (panel != null) {
            windowManager.removeView(panel)
            panel = null
            return
        }

        val container = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(26, 24, 26, 22)
            background = shape(black, 34f, Color.rgb(90, 35, 40))
            elevation = 22f
        }

        val header = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }
        val mark = TextView(this).apply {
            text = "L"
            textSize = 19f
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            background = shape(red, 18f)
        }
        header.addView(mark, LinearLayout.LayoutParams(44, 44))

        val titleColumn = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(14, 0, 0, 0)
        }
        titleColumn.addView(TextView(this).apply {
            text = "LIOR"
            textSize = 19f
            letterSpacing = 0.16f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(Color.WHITE)
        })
        titleColumn.addView(TextView(this).apply {
            text = "YOUR PERSONAL ASSISTANT"
            textSize = 9f
            letterSpacing = 0.1f
            setTextColor(muted)
        })
        header.addView(titleColumn, LinearLayout.LayoutParams(0, -2, 1f))
        header.addView(TextView(this).apply {
            text = "×"
            textSize = 27f
            gravity = Gravity.CENTER
            setTextColor(muted)
            setPadding(12, 0, 0, 0)
            setOnClickListener { closePanel() }
        })
        container.addView(header)

        val divider = View(this).apply { setBackgroundColor(Color.rgb(55, 35, 38)) }
        val dividerParams = LinearLayout.LayoutParams(-1, 1).apply {
            topMargin = 20
            bottomMargin = 18
        }
        container.addView(divider, dividerParams)

        val status = TextView(this).apply {
            text = "●  SYSTEM ONLINE"
            textSize = 10f
            letterSpacing = 0.08f
            setTextColor(Color.rgb(105, 207, 145))
        }
        container.addView(status)

        val message = TextView(this).apply {
            text = "Hello. I'm LIOR.\n\nYour floating assistant is active. My AI connection and advanced features are still being built."
            textSize = 14f
            setTextColor(Color.rgb(220, 213, 214))
            setLineSpacing(5f, 1f)
            setPadding(0, 14, 0, 20)
        }
        container.addView(message)

        val input = EditText(this).apply {
            hint = "Write a message..."
            setHintTextColor(Color.rgb(120, 110, 112))
            setTextColor(Color.WHITE)
            textSize = 14f
            setPadding(18, 12, 18, 12)
            background = shape(surface, 18f, Color.rgb(70, 45, 48))
            minHeight = 54
        }
        container.addView(input, LinearLayout.LayoutParams(-1, -2))

        val send = Button(this).apply {
            text = "SEND"
            textSize = 12f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(Color.WHITE)
            background = shape(red, 18f)
            setOnClickListener {
                val value = input.text.toString().trim()
                if (value.isNotEmpty()) {
                    message.text = "Message received:\n\n$value\n\nAI replies will be available when the assistant backend is connected."
                    input.text.clear()
                }
            }
        }
        container.addView(send, LinearLayout.LayoutParams(-1, 52).apply { topMargin = 12 })

        panel = container
        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL,
            PixelFormat.TRANSLUCENT
        ).apply { gravity = Gravity.CENTER }
        windowManager.addView(container, params)
    }

    private fun closePanel() {
        panel?.let { windowManager.removeView(it) }
        panel = null
    }

    override fun onDestroy() {
        orb?.let { if (it.isAttachedToWindow) windowManager.removeView(it) }
        panel?.let { if (it.isAttachedToWindow) windowManager.removeView(it) }
        orb = null
        panel = null
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
