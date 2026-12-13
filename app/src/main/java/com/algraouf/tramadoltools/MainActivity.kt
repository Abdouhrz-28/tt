package com.algraouf.tramadoltools

import android.app.Activity
import android.os.Bundle
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val codeInput = findViewById<EditText>(R.id.codeInput)
        val status = findViewById<TextView>(R.id.statusText)

        findViewById<Button>(R.id.pasteButton).setOnClickListener {
            val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            val clip = clipboard.primaryClip
            if (clip != null && clip.itemCount > 0) {
                codeInput.setText(clip.getItemAt(0).coerceToText(this).toString())
                Toast.makeText(this, "تم لصق الكود", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "الحافظة فارغة", Toast.LENGTH_SHORT).show()
            }
        }

        findViewById<Button>(R.id.checkButton).setOnClickListener {
            val code = codeInput.text.toString().trim()
            status.text = when {
                code.isEmpty() -> "أدخل الكود أولاً"
                else -> "واجهة التحقق جاهزة. سيتم ربطها بـ API بوت Telegram لاحقاً."
            }
        }

        findViewById<Button>(R.id.contactButton).setOnClickListener {
            val send = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, "أريد التواصل مع مطور Tramadol Tools: Alg Raouf")
            }
            startActivity(Intent.createChooser(send, "تواصل مع المطور"))
        }
    }
}
