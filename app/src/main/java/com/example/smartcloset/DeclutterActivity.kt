package com.example.smartcloset

import android.os.Bundle
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class DeclutterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER_HORIZONTAL; setPadding(24, 32, 24, 24); setBackgroundColor(getColor(R.color.bg_soft_white)) }
        root.addView(TextView(this).apply { text = "‹  Quay lại"; textSize = 16f; setTextColor(getColor(R.color.text_dark)); setOnClickListener { finish() } })
        root.addView(TextView(this).apply { text = "Làm mới tủ quần áo"; textSize = 25f; typeface = android.graphics.Typeface.SERIF; setTextColor(getColor(R.color.text_dark)); setPadding(0, 24, 0, 12) })
        val summary = TextView(this).apply { textSize = 16f; setTextColor(getColor(R.color.text_muted)); setPadding(0, 8, 0, 16) }
        root.addView(summary)
        setContentView(root)
        lifecycleScope.launch {
            val email = SessionManager(this@DeclutterActivity).currentEmail().orEmpty()
            val items = SmartClosetDatabase.getDatabase(this@DeclutterActivity).smartClosetDao().getAllClothes(email)
            val laundry = items.count { it.isInLaundry }
            summary.text = "Tủ đồ hiện có ${items.size} món. Có $laundry món đang giặt.\n\nBạn có thể kiểm tra lại những món ít sử dụng, không còn phù hợp hoặc cần giặt trước khi lên kế hoạch phối đồ mới."
        }
    }
}
