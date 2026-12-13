package com.example.smartcloset

import android.app.AlertDialog
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.google.android.material.button.MaterialButton
import kotlinx.coroutines.launch

class ItemDetailActivity : AppCompatActivity() {
    private val dao by lazy { SmartClosetDatabase.getDatabase(this).smartClosetDao() }
    private val ownerEmail by lazy { SessionManager(this).currentEmail().orEmpty() }
    private var item: ClothingItem? = null
    private lateinit var btnFavorite: ImageButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_item_detail)
        val btnBack = findViewById<ImageButton>(R.id.btnBackDetail)
        btnFavorite = findViewById(R.id.btnFavoriteDetail)
        val image = findViewById<ImageView>(R.id.imgDetailPhoto)
        val tvBadge = findViewById<TextView>(R.id.tvDetailCategoryBadge)
        val tvName = findViewById<TextView>(R.id.tvDetailName)
        val tvCategory = findViewById<TextView>(R.id.tvAttrCategory)
        val tvColor = findViewById<TextView>(R.id.tvAttrColor)
        val tvSeason = findViewById<TextView>(R.id.tvAttrSeason)
        val tvStyle = findViewById<TextView>(R.id.tvAttrStyle)
        val tvLaundry = findViewById<TextView>(R.id.tvAttrLaundry)
        val btnEdit = findViewById<MaterialButton>(R.id.btnEditItem)
        val btnUseOutfit = findViewById<MaterialButton>(R.id.btnAddToOutfit)
        val btnDelete = findViewById<MaterialButton>(R.id.btnDeleteItem)

        fun render(value: ClothingItem) {
            item = value
            tvBadge.text = value.category.uppercase()
            tvName.text = value.name
            tvCategory.text = "Danh mục: ${value.category}"
            tvColor.text = "Màu sắc: ${value.color}"
            tvSeason.text = "Mùa phù hợp: ${value.season}"
            tvStyle.text = "Phong cách: ${value.style}"
            tvLaundry.text = if (value.isInLaundry) "Đang giặt / chưa khô" else "Sẵn sàng để mặc"
            btnFavorite.setImageResource(if (value.isFavorite) android.R.drawable.btn_star_big_on else android.R.drawable.btn_star_big_off)
            if (!value.imageUri.isNullOrBlank()) {
                try { image.setImageURI(Uri.parse(value.imageUri)); image.scaleType = ImageView.ScaleType.CENTER_CROP }
                catch (_: Exception) { image.setImageResource(R.drawable.ic_clothing_placeholder) }
            } else { image.setImageResource(R.drawable.ic_clothing_placeholder); image.scaleType = ImageView.ScaleType.CENTER_INSIDE }
        }
        lifecycleScope.launch {
            val value = dao.getClothingById(intent.getIntExtra("CLOTHING_ID", 0), ownerEmail)
            if (value == null) { Toast.makeText(this@ItemDetailActivity, "Món đồ không còn tồn tại", Toast.LENGTH_SHORT).show(); finish() }
            else render(value)
        }
        btnBack.setOnClickListener { finish() }
        btnFavorite.setOnClickListener {
            item?.let { current -> lifecycleScope.launch {
                val updated = current.copy(isFavorite = !current.isFavorite)
                dao.updateClothing(updated); render(updated)
                Toast.makeText(this@ItemDetailActivity, if (updated.isFavorite) "Đã thêm vào yêu thích" else "Đã bỏ yêu thích", Toast.LENGTH_SHORT).show()
            } }
        }
        btnEdit.setOnClickListener { item?.let { startActivity(Intent(this, AddEditItemActivity::class.java).putExtra("ITEM_ID", it.id)) } }
        btnUseOutfit.setOnClickListener { startActivity(Intent(this, OutfitBuilderActivity::class.java)) }
        btnDelete.setOnClickListener {
            item?.let { current -> AlertDialog.Builder(this)
                .setTitle("Xóa món đồ?")
                .setMessage("${current.name} sẽ bị xóa khỏi tủ và các bộ phối liên quan.")
                .setNegativeButton("Hủy", null)
                .setPositiveButton("Xóa") { _, _ -> lifecycleScope.launch { dao.deleteClothing(current); Toast.makeText(this@ItemDetailActivity, "Đã xóa món đồ", Toast.LENGTH_SHORT).show(); finish() } }
                .show() }
        }
    }
}
