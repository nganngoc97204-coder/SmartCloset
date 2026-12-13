package com.example.smartcloset

import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import kotlinx.coroutines.launch

class OutfitListActivity : AppCompatActivity() {
    private val dao by lazy { SmartClosetDatabase.getDatabase(this).smartClosetDao() }
    private val ownerEmail by lazy { SessionManager(this).currentEmail().orEmpty() }
    private lateinit var container: LinearLayout
    private fun dp(value: Int) = (value * resources.displayMetrics.density).toInt()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_outfit_list)
        container = findViewById(R.id.llOutfitsContainer)
        findViewById<ImageButton>(R.id.btnBackOutfits).setOnClickListener { finish() }
        findViewById<MaterialButton>(R.id.btnOpenHistoryFromOutfits).setOnClickListener { startActivity(Intent(this, WearHistoryActivity::class.java)) }
        findViewById<FloatingActionButton>(R.id.fabCreateOutfit).setOnClickListener { startActivity(Intent(this, OutfitBuilderActivity::class.java)) }

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                dao.observeOutfits(ownerEmail).collect { outfits ->
                    container.removeAllViews()
                    if (outfits.isEmpty()) container.addView(TextView(this@OutfitListActivity).apply {
                        text = "Bộ sưu tập của bạn đang trống.\nHãy tạo bộ phối đầu tiên từ tủ đồ nhé!"
                        textSize = 15f; gravity = Gravity.CENTER; setTextColor(getColor(R.color.text_muted)); setPadding(dp(24), dp(48), dp(24), dp(48))
                    })
                    outfits.forEach { outfit ->
                        val clothes = dao.getClothesForOutfit(outfit.id, ownerEmail)
                        val card = MaterialCardView(this@OutfitListActivity).apply {
                            radius = dp(20).toFloat(); cardElevation = dp(1).toFloat(); setCardBackgroundColor(getColor(R.color.card_white))
                            strokeWidth = dp(1); strokeColor = getColor(R.color.blush_border)
                        }
                        val content = LinearLayout(this@OutfitListActivity).apply { orientation = LinearLayout.VERTICAL; setPadding(dp(18), dp(16), dp(18), dp(16)) }
                        content.addView(TextView(this@OutfitListActivity).apply { text = "SIGNATURE LOOK"; textSize = 10f; letterSpacing = .15f; setTextColor(getColor(R.color.champagne)) })
                        content.addView(TextView(this@OutfitListActivity).apply { text = outfit.name; textSize = 21f; typeface = android.graphics.Typeface.SERIF; setTextColor(getColor(R.color.text_dark)); setPadding(0, dp(4), 0, dp(5)) })
                        content.addView(TextView(this@OutfitListActivity).apply { text = clothes.joinToString("  •  ") { it.name }.ifBlank { "Một số món đồ đã được xóa khỏi tủ" }; textSize = 13f; setTextColor(getColor(R.color.text_muted)); setPadding(0, 0, 0, dp(9)) })
                        content.addView(TextView(this@OutfitListActivity).apply { text = "Đã mặc ${outfit.wearCount} lần"; textSize = 12f; setTextColor(getColor(R.color.champagne)) })
                        val actions = LinearLayout(this@OutfitListActivity).apply { orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL }
                        val wear = MaterialButton(this@OutfitListActivity).apply {
                            text = "Mặc hôm nay"; cornerRadius = dp(14); setBackgroundColor(getColor(R.color.blush_primary)); setTextColor(getColor(R.color.card_white))
                            setOnClickListener { lifecycleScope.launch {
                                dao.markOutfitAsWorn(outfit, ownerEmail)
                                Toast.makeText(this@OutfitListActivity, "Đã ghi nhận ${outfit.name}", Toast.LENGTH_SHORT).show()
                            } }
                        }
                        val delete = MaterialButton(this@OutfitListActivity).apply {
                            text = "Xóa"; cornerRadius = dp(14); setTextColor(getColor(R.color.text_dark)); backgroundTintList = android.content.res.ColorStateList.valueOf(getColor(R.color.surface_warm))
                            setOnClickListener { androidx.appcompat.app.AlertDialog.Builder(this@OutfitListActivity).setTitle("Xóa bộ phối?").setMessage("${outfit.name} sẽ bị xóa khỏi bộ sưu tập và lịch mặc.").setNegativeButton("Hủy", null).setPositiveButton("Xóa") { _, _ -> lifecycleScope.launch { dao.deleteOutfit(outfit.id, ownerEmail) } }.show() }
                        }
                        actions.addView(wear, LinearLayout.LayoutParams(0, dp(48), 1f).apply { marginEnd = dp(6) })
                        actions.addView(delete, LinearLayout.LayoutParams(0, dp(48), 1f).apply { marginStart = dp(6) })
                        content.addView(actions); card.addView(content)
                        container.addView(card, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(13) })
                    }
                }
            }
        }
    }
}
