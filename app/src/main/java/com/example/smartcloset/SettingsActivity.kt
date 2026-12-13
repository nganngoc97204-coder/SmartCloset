package com.example.smartcloset

import android.content.Intent
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView

class SettingsActivity : AppCompatActivity() {
    private fun dp(value: Int) = (value * resources.displayMetrics.density).toInt()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val ink = getColor(R.color.text_dark)
        val muted = getColor(R.color.text_muted)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(22), dp(20), dp(22), dp(24))
            setBackgroundColor(getColor(R.color.bg_soft_white))
        }
        val scroll = ScrollView(this).apply { setFillViewport(true) }
        val content = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        val back = TextView(this).apply {
            text = "‹   Quay lại"
            textSize = 15f
            setTextColor(ink)
            setPadding(0, dp(6), 0, dp(18))
            setOnClickListener { finish() }
        }
        val eyebrow = TextView(this).apply {
            text = "YOUR SPACE, YOUR STYLE"
            textSize = 10f
            letterSpacing = .18f
            setTextColor(getColor(R.color.champagne))
        }
        val title = TextView(this).apply {
            text = "Cài đặt & tài khoản"
            textSize = 27f
            typeface = Typeface.create("serif", Typeface.NORMAL)
            setTextColor(ink)
            setPadding(0, dp(5), 0, dp(5))
        }
        val intro = TextView(this).apply {
            text = "Quản lý tủ đồ và cá nhân hóa trải nghiệm Tủ Đồ Thông Minh của bạn."
            textSize = 14f
            setTextColor(muted)
            setPadding(0, 0, 0, dp(22))
        }
        content.addView(back); content.addView(eyebrow); content.addView(title); content.addView(intro)
        val email = SessionManager(this).currentEmail().orEmpty()
        val profile = MaterialCardView(this).apply {
            radius = dp(20).toFloat(); cardElevation = dp(1).toFloat()
            setCardBackgroundColor(getColor(R.color.card_white)); strokeWidth = dp(1); strokeColor = getColor(R.color.blush_border)
        }
        val profileColumn = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(dp(17), dp(16), dp(17), dp(16)) }
        val profileName = TextView(this).apply { text = "Tài khoản Tủ Đồ Thông Minh"; textSize = 18f; typeface = Typeface.SERIF; setTextColor(ink) }
        val profileEmail = TextView(this).apply { text = email; textSize = 12f; setTextColor(muted); setPadding(0, dp(4), 0, dp(10)) }
        val profileStats = TextView(this).apply { text = "Đang đồng bộ dữ liệu cục bộ"; textSize = 12f; setTextColor(getColor(R.color.champagne)) }
        profileColumn.addView(profileName); profileColumn.addView(profileEmail); profileColumn.addView(profileStats); profile.addView(profileColumn)
        content.addView(profile, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(8) })
        lifecycleScope.launch {
            val user = SmartClosetDatabase.getDatabase(this@SettingsActivity).smartClosetDao().getUser(email)
            profileName.text = user?.fullName ?: "Tài khoản Tủ Đồ Thông Minh"
            val dao = SmartClosetDatabase.getDatabase(this@SettingsActivity).smartClosetDao()
            profileStats.text = "${dao.clothingCount(email)} món đồ  •  ${dao.outfitCount(email)} bộ phối đã lưu"
        }

        fun section(label: String) {
            content.addView(TextView(this).apply {
                text = label.uppercase()
                textSize = 10f
                letterSpacing = .14f
                setTextColor(getColor(R.color.text_muted))
                setPadding(0, dp(18), 0, dp(9))
            })
        }
        fun option(titleText: String, subtitle: String, action: () -> Unit) {
            val card = MaterialCardView(this).apply {
                radius = dp(18).toFloat(); cardElevation = dp(1).toFloat()
                setCardBackgroundColor(getColor(R.color.card_white))
                strokeWidth = dp(1); strokeColor = getColor(R.color.blush_border)
                isClickable = true; isFocusable = true; setOnClickListener { action() }
            }
            val row = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL
                setPadding(dp(16), dp(15), dp(14), dp(15))
            }
            val labels = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; layoutParams = LinearLayout.LayoutParams(0, -2, 1f) }
            labels.addView(TextView(this).apply { text = titleText; textSize = 15f; setTextColor(ink); typeface = Typeface.DEFAULT_BOLD })
            labels.addView(TextView(this).apply { text = subtitle; textSize = 12f; setTextColor(muted); setPadding(0, dp(4), 0, 0) })
            row.addView(labels)
            row.addView(TextView(this).apply { text = "›"; textSize = 25f; setTextColor(getColor(R.color.champagne)) })
            card.addView(row)
            content.addView(card, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(9) })
        }
        section("Quản lý tủ đồ")
        option("Bộ phối của tôi", "Xem, quản lý và ghi nhận bộ phối đã mặc", { startActivity(Intent(this, OutfitListActivity::class.java)) })
        option("Sắp xếp lại tủ đồ", "Kiểm tra tổng quan và làm mới tủ quần áo", { startActivity(Intent(this, DeclutterActivity::class.java)) })
        option("Chăm sóc quần áo", "Cập nhật món đồ đang giặt và trạng thái sẵn sàng", { startActivity(Intent(this, LaundryActivity::class.java)) })
        option("Lịch sử mặc", "Xem lại những bộ phối bạn yêu thích", { startActivity(Intent(this, WearHistoryActivity::class.java)) })
        option("Lên đồ cho chuyến đi", "Gợi ý trang phục theo điểm đến", { startActivity(Intent(this, TravelOutfitActivity::class.java)) })
        section("Trợ lý phong cách")
        option("AI Fashion Stylist", "Trao đổi về màu sắc và cách phối đồ", { startActivity(Intent(this, AiHubActivity::class.java)) })

        val version = TextView(this).apply {
            text = "TỦ ĐỒ THÔNG MINH  •  PHIÊN BẢN 1.0\nDữ liệu được lưu trên thiết bị bằng cơ sở dữ liệu Room."
            textSize = 11f; setTextColor(muted); gravity = Gravity.CENTER
            setPadding(0, dp(25), 0, dp(18))
        }
        content.addView(version)
        val logout = MaterialButton(this).apply {
            text = "Đăng xuất"
            setTextColor(ink)
            backgroundTintList = android.content.res.ColorStateList.valueOf(getColor(R.color.surface_warm))
            cornerRadius = dp(16)
            setOnClickListener {
                SessionManager(this@SettingsActivity).signOut()
                val intent = Intent(this@SettingsActivity, MainActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
            }
        }
        content.addView(logout, LinearLayout.LayoutParams(-1, dp(50)))
        scroll.addView(content); root.addView(scroll); setContentView(root)
    }
}
