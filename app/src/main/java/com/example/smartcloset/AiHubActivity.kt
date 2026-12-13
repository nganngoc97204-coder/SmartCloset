package com.example.smartcloset

import android.os.Bundle
import android.view.Gravity
import android.widget.EditText
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import com.google.android.material.card.MaterialCardView
import kotlinx.coroutines.launch

/** Local rule-based style assistant for the offline coursework prototype. */
class AiHubActivity : AppCompatActivity() {
    private lateinit var messageContainer: LinearLayout
    private lateinit var scroll: ScrollView
    private val dao by lazy { SmartClosetDatabase.getDatabase(this).smartClosetDao() }
    private val ownerEmail by lazy { SessionManager(this).currentEmail().orEmpty() }
    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ai_hub)
        val prompt = findViewById<EditText>(R.id.etAiPrompt)
        messageContainer = findViewById(R.id.llChatContainer)
        scroll = findViewById(R.id.scrollChatAi)
        findViewById<ImageButton>(R.id.btnBackAiHub).setOnClickListener { finish() }
        findViewById<MaterialCardView>(R.id.btnSendAi).setOnClickListener {
            val question = prompt.text.toString().trim()
            if (question.isBlank()) return@setOnClickListener
            addMessage(question, true)
            prompt.text.clear()
            lifecycleScope.launch {
                val clothes = dao.getAllClothes(ownerEmail)
                val available = clothes.filter { !it.isInLaundry }
                val reply = when {
                    question.contains("màu", true) || question.contains("phối", true) -> {
                        val top = available.firstOrNull { it.category.equals("Tops", true) }
                        val bottom = available.firstOrNull { it.category.equals("Bottoms", true) }
                        "Gợi ý phối màu: trắng kem + màu be + hồng dusty tạo cảm giác thanh lịch và dịu mắt. Trong tủ hiện tại, bạn có thể thử ${top?.name ?: "một chiếc áo sáng màu"} cùng ${bottom?.name ?: "quần hoặc váy trung tính"}. Hoàn thiện bằng phụ kiện màu champagne."
                    }
                    question.contains("đi học", true) || question.contains("đi làm", true) || question.contains("thuyết trình", true) ->
                        "Với dịp học tập hoặc công việc, hãy ưu tiên phom dáng gọn gàng: áo sơ mi/cardigan, quần âu hoặc chân váy midi và giày dễ di chuyển. Hãy chọn màu trung tính làm nền rồi thêm một điểm nhấn nhẹ."
                    question.contains("giặt", true) -> {
                        val laundry = clothes.count { it.isInLaundry }
                        "Tủ đồ của bạn có $laundry/${clothes.size} món đang giặt hoặc chưa khô. Mình khuyên bạn chỉ chọn những món đã sẵn sàng để mặc khi tạo bộ phối."
                    }
                    question.contains("tủ", true) || question.contains("đồ", true) ->
                        "Hiện tủ của bạn có ${clothes.size} món, trong đó ${available.size} món sẵn sàng phối. Hãy thử phối theo nguyên tắc 1 món chủ đạo + 2 món nền để tổng thể hài hòa."
                    else -> "Mẹo nhỏ: hãy chọn trang phục theo hoàn cảnh, thời tiết và mức độ thoải mái. Giữ bảng màu trong 2–3 tông chính sẽ giúp bộ phối có chủ đích và tinh tế hơn. Bạn có thể hỏi mình về phối màu, đi học, đi làm hoặc tình trạng tủ đồ."
                }
                addMessage(reply, false)
            }
        }
    }

    private fun addMessage(text: String, isUser: Boolean) {
        val card = MaterialCardView(this).apply {
            radius = dp(18).toFloat(); cardElevation = 0f
            setCardBackgroundColor(ContextCompat.getColor(this@AiHubActivity, if (isUser) R.color.blush_primary else R.color.blush_light))
            if (!isUser) { strokeWidth = dp(1); strokeColor = ContextCompat.getColor(this@AiHubActivity, R.color.blush_border) }
        }
        val params = LinearLayout.LayoutParams(-2, -2).apply {
            gravity = if (isUser) Gravity.END else Gravity.START
            bottomMargin = dp(10)
            if (isUser) marginStart = dp(48) else marginEnd = dp(48)
        }
        val label = TextView(this).apply { this.text = text; textSize = 14f; setLineSpacing(dp(3).toFloat(), 1f); setTextColor(ContextCompat.getColor(this@AiHubActivity, R.color.text_dark)); setPadding(dp(14), dp(11), dp(14), dp(11)) }
        card.addView(label); messageContainer.addView(card, params)
        scroll.post { scroll.fullScroll(ScrollView.FOCUS_DOWN) }
    }
}
