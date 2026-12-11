package com.tfa3al.assistant

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*

class MainActivity : Activity() {
    private lateinit var handle: EditText
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val pad = (20 * resources.displayMetrics.density).toInt()
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(pad, pad, pad, pad)
            setBackgroundColor(Color.rgb(247, 248, 250))
        }
        fun text(s: String, size: Float, bold: Boolean = false) = TextView(this).apply {
            text = s; textSize = size; setTextColor(Color.rgb(30, 35, 40))
            if (bold) setTypeface(null, android.graphics.Typeface.BOLD)
            setPadding(0, 0, 0, pad / 2)
        }
        layout.addView(text("Tfa3al Assistant", 26f, true))
        layout.addView(text("مساعد لمهام متابعة تيك توك — التنفيذ والتأكيد يدويان", 16f))
        handle = EditText(this).apply {
            hint = "اسم الحساب فقط، مثال: khozam_dakhon"
            singleLine = true
            setTextDirection(android.view.View.TEXT_DIRECTION_LTR)
        }
        layout.addView(handle, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))
        val openTask = Button(this).apply {
            text = "فتح موقع تفاعل"
            setOnClickListener { openUrl("https://tfa3al.com/earn") }
        }
        layout.addView(openTask)
        val openTikTok = Button(this).apply {
            text = "فتح حساب تيك توك"
            setOnClickListener {
                val name = handle.text.toString().trim().removePrefix("@")
                if (name.isBlank()) {
                    Toast.makeText(this@MainActivity, "اكتب اسم الحساب أولاً", Toast.LENGTH_SHORT).show()
                } else {
                    openUrl("https://www.tiktok.com/@${Uri.encode(name)}")
                }
            }
        }
        layout.addView(openTikTok)
        layout.addView(text("الطريقة: افتح المهمة في تفاعل، انسخ اسم الحساب هنا، افتح الحساب، نفّذ المتابعة بنفسك، ثم ارجع لتفاعل واضغط تأكيد التنفيذ.", 15f))
        status = text("الحالة: جاهز", 16f, true)
        layout.addView(status)
        val done = Button(this).apply {
            text = "تمت المتابعة — تذكير بالرجوع للموقع"
            setOnClickListener {
                status.text = "الحالة: ارجع إلى تفاعل وتأكد من تنفيذ المهمة داخل الموقع."
                Toast.makeText(this@MainActivity, "تأكد من المهمة داخل موقع تفاعل", Toast.LENGTH_LONG).show()
            }
        }
        layout.addView(done)
        layout.addView(text("ملاحظة: التطبيق لا ينفذ متابعات تلقائية ولا يتجاوز التحقق أو حدود تيك توك.", 13f))
        setContentView(ScrollView(this).apply { addView(layout) })
    }

    private fun openUrl(url: String) {
        try {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        } catch (_: Exception) {
            Toast.makeText(this, "تعذر فتح الرابط", Toast.LENGTH_SHORT).show()
        }
    }
}
