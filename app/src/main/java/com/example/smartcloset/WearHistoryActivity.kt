package com.example.smartcloset

import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.google.android.material.card.MaterialCardView
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class WearHistoryActivity : AppCompatActivity() {
    private val dao by lazy { SmartClosetDatabase.getDatabase(this).smartClosetDao() }
    private val ownerEmail by lazy { SessionManager(this).currentEmail().orEmpty() }
    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setBackgroundColor(getColor(R.color.bg_soft_white)) }
        val scroll = ScrollView(this).apply { setFillViewport(true) }
        val content = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(dp(22), dp(20), dp(22), dp(28)) }
        content.addView(TextView(this).apply { text = "‹   Quay lại"; textSize = 15f; setTextColor(getColor(R.color.text_dark)); setPadding(0, dp(4), 0, dp(20)); setOnClickListener { finish() } })
        content.addView(TextView(this).apply { text = "WARDROBE JOURNAL"; textSize = 10f; letterSpacing = .16f; setTextColor(getColor(R.color.champagne)) })
        content.addView(TextView(this).apply { text = "Nhật ký phong cách"; textSize = 28f; typeface = Typeface.SERIF; setTextColor(getColor(R.color.text_dark)); setPadding(0, dp(5), 0, dp(5)) })
        content.addView(TextView(this).apply { text = "Những bộ phối bạn đã chọn và diện trong từng ngày."; textSize = 14f; setTextColor(getColor(R.color.text_muted)); setPadding(0, 0, 0, dp(18)) })
        val list = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        content.addView(list)
        scroll.addView(content); root.addView(scroll); setContentView(root)
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                dao.observeWearHistory(ownerEmail).collect { entries ->
                    list.removeAllViews()
                    list.addView(TextView(this@WearHistoryActivity).apply { text = "Tần suất mặc theo món đồ"; textSize = 20f })
                    dao.getAllClothes(ownerEmail).forEach { item -> val count = dao.wearFrequency(item.id, ownerEmail); list.addView(TextView(this@WearHistoryActivity).apply { text = "${item.name}: $count lần"; textSize = 15f }) }
                    if (entries.isEmpty()) {
                        val empty = MaterialCardView(this@WearHistoryActivity).apply { radius = dp(20).toFloat(); cardElevation = 0f; setCardBackgroundColor(getColor(R.color.surface_warm)) }
                        empty.addView(TextView(this@WearHistoryActivity).apply { text = "Chưa có lịch sử mặc.\nHãy vào Bộ phối và chọn ‘Mặc hôm nay’ để bắt đầu nhật ký phong cách."; textSize = 14f; gravity = Gravity.CENTER; setTextColor(getColor(R.color.text_muted)); setPadding(dp(20), dp(24), dp(20), dp(24)) })
                        list.addView(empty)
                    }
                    entries.forEach { entry ->
                        val outfit = dao.getOutfitById(entry.outfitId, ownerEmail)
                        val card = MaterialCardView(this@WearHistoryActivity).apply { radius = dp(18).toFloat(); cardElevation = dp(1).toFloat(); setCardBackgroundColor(getColor(R.color.card_white)); strokeWidth = dp(1); strokeColor = getColor(R.color.blush_border) }
                        val column = LinearLayout(this@WearHistoryActivity).apply { orientation = LinearLayout.VERTICAL; setPadding(dp(16), dp(15), dp(16), dp(15)) }
                        column.addView(TextView(this@WearHistoryActivity).apply { text = SimpleDateFormat("EEEE, dd MMMM yyyy • HH:mm", Locale("vi", "VN")).format(Date(entry.wornAt)); textSize = 11f; setTextColor(getColor(R.color.champagne)) })
                        column.addView(TextView(this@WearHistoryActivity).apply { text = outfit?.name ?: "Bộ phối đã xóa"; textSize = 18f; typeface = Typeface.SERIF; setTextColor(getColor(R.color.text_dark)); setPadding(0, dp(5), 0, dp(2)) })
                        card.addView(column)
                        list.addView(card, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(10) })
                    }
                }
            }
        }
    }
}
