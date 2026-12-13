package com.algraouf.tramadoltools

import android.app.Activity
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.graphics.drawable.Drawable
import android.os.Bundle
import android.view.View
import android.view.inputmethod.EditorInfo
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.Toast

class MainActivity : Activity() {

    private fun ripple(): Drawable? {
        val ta = obtainStyledAttributes(intArrayOf(android.R.attr.selectableItemBackground))
        val d = ta.getDrawable(0)
        ta.recycle()
        return d
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val root = findViewById<FrameLayout>(R.id.root)
        val art = findViewById<ImageView>(R.id.art)
        val codeInput = findViewById<EditText>(R.id.codeInput)
        val pasteBtn = findViewById<View>(R.id.pasteBtn)
        val contactBtn = findViewById<View>(R.id.contactBtn)
        pasteBtn.background = ripple()
        contactBtn.background = ripple()

        root.post {
            val w = root.width
            val h = root.height
            val s = minOf(w / 941f, h / 1672f)
            val ox = ((w - 941 * s) / 2f).toInt()
            art.layoutParams = FrameLayout.LayoutParams((941 * s).toInt(), (1672 * s).toInt()).apply {
                leftMargin = ox
            }
            fun put(v: View, l: Float, t: Float, r: Float, b: Float) {
                v.layoutParams = FrameLayout.LayoutParams(((r - l) * s).toInt(), ((b - t) * s).toInt()).apply {
                    leftMargin = ox + (l * s).toInt()
                    topMargin = (t * s).toInt()
                }
            }
            put(codeInput, 228f, 726f, 868f, 848f)
            put(pasteBtn, 98f, 882f, 842f, 1016f)
            put(contactBtn, 98f, 1422f, 842f, 1576f)
        }

        pasteBtn.setOnClickListener {
            val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            val clip = clipboard.primaryClip
            if (clip != null && clip.itemCount > 0) {
                codeInput.setText(clip.getItemAt(0).coerceToText(this).toString())
                Toast.makeText(this, "تم لصق الكود", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "الحافظة فارغة", Toast.LENGTH_SHORT).show()
            }
        }

        codeInput.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                val code = codeInput.text.toString().trim()
                val msg = if (code.isEmpty()) "أدخل الكود أولاً" else "واجهة التحقق جاهزة. سيتم ربطها بـ API لاحقاً"
                Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
                true
            } else false
        }

        contactBtn.setOnClickListener {
            val send = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, "أريد التواصل مع مطور Tramadol Tools: Alg Raouf")
            }
            startActivity(Intent.createChooser(send, "تواصل مع المطور"))
        }
    }
}
