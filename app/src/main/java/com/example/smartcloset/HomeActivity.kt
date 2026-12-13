package com.example.smartcloset

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView
import kotlinx.coroutines.launch
import java.util.Calendar

class HomeActivity : AppCompatActivity() {
    private val dao by lazy { SmartClosetDatabase.getDatabase(this).smartClosetDao() }
    private val ownerEmail by lazy { SessionManager(this).currentEmail().orEmpty() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)
        val tvGreeting = findViewById<TextView>(R.id.tvGreeting)
        val tvClosetCount = findViewById<TextView>(R.id.tvClosetCount)
        val tvOutfitCount = findViewById<TextView>(R.id.tvOutfitCount)
        val cardDeclutterBanner = findViewById<MaterialCardView>(R.id.cardMonthlyDeclutterBanner)

        val displayName = intent.getStringExtra("USER_NAME").orEmpty()
        lifecycleScope.launch {
            val user = dao.getUser(ownerEmail)
            val name = displayName.ifBlank { user?.fullName.orEmpty() }.ifBlank { ownerEmail.substringBefore("@") }
            tvGreeting.text = "Xin chào, ${name.substringAfterLast(" ")}"
            if (ownerEmail == "demo@smartcloset.app") {
                if (dao.clothingCount(ownerEmail) == 0) {
                    seedSampleClosetIfNeeded()
                }
            }
            tvClosetCount.text = dao.clothingCount(ownerEmail).toString()
            tvOutfitCount.text = dao.outfitCount(ownerEmail).toString()
        }

        findViewById<MaterialButton>(R.id.quickAdd).setOnClickListener { startActivity(Intent(this, AddEditItemActivity::class.java)) }
        findViewById<MaterialButton>(R.id.quickBuild).setOnClickListener { startActivity(Intent(this, OutfitBuilderActivity::class.java)) }
        findViewById<MaterialButton>(R.id.quickLaundry).setOnClickListener { startActivity(Intent(this, LaundryActivity::class.java)) }
        findViewById<MaterialButton>(R.id.quickTravel).setOnClickListener { startActivity(Intent(this, TravelOutfitActivity::class.java)) }
        findViewById<MaterialButton>(R.id.quickDeclutter).setOnClickListener { startActivity(Intent(this, DeclutterActivity::class.java)) }
        val isEndOfMonth = Calendar.getInstance().get(Calendar.DAY_OF_MONTH) >= 27
        cardDeclutterBanner.visibility = if (isEndOfMonth) View.VISIBLE else View.GONE
        cardDeclutterBanner.setOnClickListener { startActivity(Intent(this, DeclutterActivity::class.java)) }
        findViewById<MaterialButton>(R.id.btnViewDetail).setOnClickListener { startActivity(Intent(this, WearHistoryActivity::class.java)) }
        val openCalendar = View.OnClickListener { startActivity(Intent(this, OutfitCalendarActivity::class.java)) }
        findViewById<MaterialButton>(R.id.btnOpenCalendarHome).setOnClickListener(openCalendar)
        findViewById<MaterialButton>(R.id.navCalendar).setOnClickListener(openCalendar)
        val openCloset = { category: String -> startActivity(Intent(this, ClosetActivity::class.java).putExtra("FILTER_CATEGORY", category)) }
        findViewById<MaterialButton>(R.id.btnOpenCloset).setOnClickListener { openCloset("All") }
        findViewById<MaterialButton>(R.id.btnCatTops).setOnClickListener { openCloset("Tops") }
        findViewById<MaterialButton>(R.id.btnCatBottoms).setOnClickListener { openCloset("Bottoms") }
        findViewById<MaterialButton>(R.id.btnCatShoes).setOnClickListener { openCloset("Shoes") }
        findViewById<MaterialButton>(R.id.tvSeeAllSuggestions).setOnClickListener { startActivity(Intent(this, AiHubActivity::class.java)) }
        findViewById<MaterialButton>(R.id.navAI).setOnClickListener { startActivity(Intent(this, AiHubActivity::class.java)) }
        findViewById<MaterialButton>(R.id.navSettings).setOnClickListener { startActivity(Intent(this, SettingsActivity::class.java)) }
        findViewById<MaterialButton>(R.id.navOutfits).setOnClickListener { startActivity(Intent(this, OutfitListActivity::class.java)) }
    }

    override fun onResume() {
        super.onResume()
        lifecycleScope.launch {
            findViewById<TextView>(R.id.tvClosetCount).text = dao.clothingCount(ownerEmail).toString()
            findViewById<TextView>(R.id.tvOutfitCount).text = dao.outfitCount(ownerEmail).toString()
            val count = dao.getAllClothes(ownerEmail).count { it.isInLaundry }
            findViewById<MaterialButton>(R.id.quickLaundry).text = "Giặt đồ ($count món)"
        }
    }

    private suspend fun seedSampleClosetIfNeeded() {
        if (ownerEmail.isBlank() || dao.clothingCount(ownerEmail) > 0) return
        listOf(
            ClothingItem(
                ownerEmail = ownerEmail,
                name = "Áo sơ mi lụa",
                category = "Tops",
                color = "Trắng kem",
                season = "Xuân / Hè",
                style = "Thanh lịch",
                imageUri = "android.resource://$packageName/drawable/ao_so_mi_lua"
            ),

            ClothingItem(
                ownerEmail = ownerEmail,
                name = "Cardigan hồng phấn",
                category = "Tops",
                color = "Hồng dusty",
                season = "Thu / Đông",
                style = "Nữ tính",
                imageUri = "android.resource://$packageName/drawable/cardigan_hong"
            ),

            ClothingItem(
                ownerEmail = ownerEmail,
                name = "Quần âu màu be",
                category = "Bottoms",
                color = "Be",
                season = "Quanh năm",
                style = "Công sở",
                imageUri = "android.resource://$packageName/drawable/quan_au_be"
            ),

            ClothingItem(
                ownerEmail = ownerEmail,
                name = "Chân váy midi",
                category = "Bottoms",
                color = "Trắng ngà",
                season = "Xuân / Hè",
                style = "Nữ tính",
                imageUri = "android.resource://$packageName/drawable/chan_vay_midi"
            ),

            ClothingItem(
                ownerEmail = ownerEmail,
                name = "Giày bệt",
                category = "Shoes",
                color = "Nude",
                season = "Quanh năm",
                style = "Tối giản",
                imageUri = "android.resource://$packageName/drawable/giay_bet"
            ),

            ClothingItem(
                ownerEmail = ownerEmail,
                name = "Túi mini cấu trúc",
                category = "Bags",
                color = "Kem",
                season = "Quanh năm",
                style = "Thanh lịch",
                imageUri = "android.resource://$packageName/drawable/tui_mini"
            )
        ).forEach { dao.insertClothing(it)  }
        if (dao.outfitCount(ownerEmail) == 0) {
            val items = dao.getAllClothes(ownerEmail).filter { !it.isInLaundry }
            val selected = listOfNotNull(
                items.firstOrNull { it.category.equals("Tops", true) },
                items.firstOrNull { it.category.equals("Bottoms", true) },
                items.firstOrNull { it.category.equals("Shoes", true) }
            )
            if (selected.size >= 2) dao.createOutfit(
                OutfitEntity(ownerEmail = ownerEmail, name = "Phong cách công sở nhẹ nhàng"),
                selected.map { it.id }
            )
        }
    }
}
