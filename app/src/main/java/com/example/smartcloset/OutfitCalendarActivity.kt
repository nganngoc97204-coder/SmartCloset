package com.example.smartcloset

import android.app.DatePickerDialog
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class OutfitCalendarActivity : AppCompatActivity() {
    private val dao by lazy { SmartClosetDatabase.getDatabase(this).smartClosetDao() }
    private val ownerEmail by lazy { SessionManager(this).currentEmail().orEmpty() }
    private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.US)
    private var selectedDate = dateFormat.format(Calendar.getInstance().time)
    private var outfits: List<OutfitEntity> = emptyList()
    private lateinit var spinner: Spinner
    private lateinit var dateLabel: TextView
    private lateinit var scheduleContainer: LinearLayout
    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val ink = getColor(R.color.text_dark)
        val muted = getColor(R.color.text_muted)
        val root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setBackgroundColor(getColor(R.color.bg_soft_white)) }
        val scroll = ScrollView(this).apply { setFillViewport(true) }
        val content = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(dp(22), dp(20), dp(22), dp(28)) }
        val back = TextView(this).apply { text = "‹   Quay lại"; textSize = 15f; setTextColor(ink); setPadding(0, dp(5), 0, dp(18)); setOnClickListener { finish() } }
        val eyebrow = TextView(this).apply { text = "PLAN YOUR WEEK, BEAUTIFULLY"; textSize = 10f; letterSpacing = .16f; setTextColor(getColor(R.color.champagne)) }
        val title = TextView(this).apply { text = "Lịch mặc đồ"; textSize = 28f; typeface = Typeface.create("serif", Typeface.NORMAL); setTextColor(ink); setPadding(0, dp(5), 0, dp(4)) }
        val intro = TextView(this).apply { text = "Sắp xếp bộ phối trước để mỗi buổi sáng đều nhẹ nhàng hơn."; textSize = 14f; setTextColor(muted); setPadding(0, 0, 0, dp(20)) }
        content.addView(back); content.addView(eyebrow); content.addView(title); content.addView(intro)

        val plannerCard = MaterialCardView(this).apply { radius = dp(22).toFloat(); cardElevation = dp(1).toFloat(); setCardBackgroundColor(getColor(R.color.card_white)); strokeWidth = dp(1); strokeColor = getColor(R.color.blush_border) }
        val planner = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(dp(17), dp(18), dp(17), dp(18)) }
        planner.addView(TextView(this).apply { text = "TẠO LỊCH MỚI"; textSize = 10f; letterSpacing = .14f; setTextColor(getColor(R.color.champagne)) })
        dateLabel = TextView(this).apply { text = "Ngày dự kiến  •  $selectedDate"; textSize = 16f; setTextColor(ink); typeface = Typeface.DEFAULT_BOLD; setPadding(0, dp(12), 0, dp(10)) }
        val chooseDate = MaterialButton(this).apply {
            text = "Chọn ngày mặc"; setTextColor(ink)
            backgroundTintList = android.content.res.ColorStateList.valueOf(getColor(R.color.surface_warm))
            cornerRadius = dp(14)
            setOnClickListener {
                val c = Calendar.getInstance()
                DatePickerDialog(this@OutfitCalendarActivity, { _, year, month, day ->
                    val picked = Calendar.getInstance().apply { set(year, month, day) }
                    selectedDate = dateFormat.format(picked.time)
                    dateLabel.text = "Ngày dự kiến  •  $selectedDate"
                }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show()
            }
        }
        spinner = Spinner(this)
        planner.addView(dateLabel); planner.addView(chooseDate, LinearLayout.LayoutParams(-1, dp(48)))
        planner.addView(TextView(this).apply { text = "Bộ phối muốn mặc"; textSize = 13f; setTextColor(muted); setPadding(0, dp(15), 0, dp(6)) })
        planner.addView(spinner, LinearLayout.LayoutParams(-1, dp(48)))
        val save = MaterialButton(this).apply { text = "Lưu vào lịch"; cornerRadius = dp(15); setOnClickListener {
            val outfit = outfits.getOrNull(spinner.selectedItemPosition)
            if (outfit == null) { Toast.makeText(this@OutfitCalendarActivity, "Bạn cần tạo Bộ phối trước", Toast.LENGTH_SHORT).show(); return@setOnClickListener }
            lifecycleScope.launch {
                if (dao.dateConflict(ownerEmail, selectedDate) > 0 || dao.getClothesForOutfit(outfit.id, ownerEmail).any { it.isInLaundry }) {
                    Toast.makeText(this@OutfitCalendarActivity, "Ngày đã có lịch hoặc bộ phối có đồ chưa sạch", Toast.LENGTH_LONG).show()
                    return@launch
                }
                dao.insertCalendarEntry(OutfitCalendarEntity(ownerEmail = ownerEmail, outfitId = outfit.id, plannedDate = selectedDate))
                Toast.makeText(this@OutfitCalendarActivity, "Đã thêm lịch mặc", Toast.LENGTH_SHORT).show()
            }
        } }
        planner.addView(save, LinearLayout.LayoutParams(-1, dp(50)).apply { topMargin = dp(12) })
        plannerCard.addView(planner)
        content.addView(plannerCard)
        content.addView(TextView(this).apply { text = "Kế hoạch của bạn"; textSize = 21f; typeface = Typeface.create("serif", Typeface.NORMAL); setTextColor(ink); setPadding(0, dp(25), 0, dp(12)) })
        scheduleContainer = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        content.addView(scheduleContainer)
        scroll.addView(content); root.addView(scroll); setContentView(root)

        lifecycleScope.launch { dao.observeOutfits(ownerEmail).collect { list ->
            outfits = list
            spinner.adapter = ArrayAdapter(this@OutfitCalendarActivity, android.R.layout.simple_spinner_dropdown_item, list.map { it.name })
        } }
        lifecycleScope.launch { dao.observeCalendar(ownerEmail).collect { entries ->
            scheduleContainer.removeAllViews()
            if (entries.isEmpty()) {
                val empty = MaterialCardView(this@OutfitCalendarActivity).apply { radius = dp(18).toFloat(); setCardBackgroundColor(getColor(R.color.surface_warm)); cardElevation = 0f }
                empty.addView(TextView(this@OutfitCalendarActivity).apply { text = "Chưa có lịch mặc nào.\nChọn một bộ phối và ngày bạn muốn diện nhé!"; textSize = 14f; setTextColor(muted); setPadding(dp(18), dp(20), dp(18), dp(20)); gravity = Gravity.CENTER })
                scheduleContainer.addView(empty)
            }
            entries.forEach { entry ->
                val name = dao.getOutfitById(entry.outfitId, ownerEmail)?.name ?: "Bộ phối đã xóa"
                val card = MaterialCardView(this@OutfitCalendarActivity).apply { radius = dp(17).toFloat(); cardElevation = dp(1).toFloat(); setCardBackgroundColor(getColor(R.color.card_white)); strokeWidth = dp(1); strokeColor = getColor(R.color.blush_border) }
                val row = LinearLayout(this@OutfitCalendarActivity).apply { orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL; setPadding(dp(15), dp(13), dp(10), dp(13)) }
                val labels = LinearLayout(this@OutfitCalendarActivity).apply { orientation = LinearLayout.VERTICAL; layoutParams = LinearLayout.LayoutParams(0, -2, 1f) }
                labels.addView(TextView(this@OutfitCalendarActivity).apply { text = entry.plannedDate; textSize = 11f; setTextColor(getColor(R.color.champagne)) })
                labels.addView(TextView(this@OutfitCalendarActivity).apply { text = name; textSize = 15f; setTextColor(ink); typeface = Typeface.DEFAULT_BOLD; setPadding(0, dp(4), 0, 0) })
                val delete = TextView(this@OutfitCalendarActivity).apply { text = "×"; textSize = 23f; setTextColor(muted); setPadding(dp(12), dp(2), dp(8), dp(2)); setOnClickListener { lifecycleScope.launch { dao.deleteCalendarEntry(entry.id, ownerEmail) } } }
                row.addView(labels); row.addView(delete); card.addView(row)
                scheduleContainer.addView(card, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(9) })
            }
        } }
    }
}
