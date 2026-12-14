package com.example.smartcloset

import android.net.Uri
import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.launch

class AddEditItemActivity : AppCompatActivity() {
    private val dao by lazy { SmartClosetDatabase.getDatabase(this).smartClosetDao() }
    private val ownerEmail by lazy { SessionManager(this).currentEmail().orEmpty() }
    private var editingItem: ClothingItem? = null
    private var selectedImageUri: String? = null
    private lateinit var imagePreview: ImageView

    private val imagePicker = registerForActivityResult(ActivityResultContracts.OpenDocument()) { uri: Uri? ->
        uri?.let {
            try { contentResolver.takePersistableUriPermission(it, android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION) } catch (_: Exception) { }
            selectedImageUri = it.toString()
            imagePreview.setImageURI(it)
            imagePreview.scaleType = ImageView.ScaleType.CENTER_CROP
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_edit_item)
        val btnBack = findViewById<ImageButton>(R.id.btnBackAddEdit)
        val tvTitle = findViewById<TextView>(R.id.tvAddEditTitle)
        val etName = findViewById<TextInputEditText>(R.id.etItemName)
        val etCategory = findViewById<TextInputEditText>(R.id.etItemCategory)
        val etColor = findViewById<TextInputEditText>(R.id.etItemColor)
        val etStyle = findViewById<TextInputEditText>(R.id.etItemStyle)
        imagePreview = findViewById(R.id.imgItemPhoto)
        findViewById<MaterialButton>(R.id.btnChoosePhoto).setOnClickListener { imagePicker.launch(arrayOf("image/*")) }
        findViewById<MaterialButton>(R.id.btnRemovePhoto).setOnClickListener {
            selectedImageUri = null
            imagePreview.setImageResource(R.drawable.ic_clothing_placeholder)
            imagePreview.scaleType = ImageView.ScaleType.CENTER_INSIDE
        }
        btnBack.setOnClickListener { finish() }

        val itemId = intent.getIntExtra("ITEM_ID", 0)
        if (itemId != 0) lifecycleScope.launch {
            editingItem = dao.getClothingById(itemId, ownerEmail)
            editingItem?.let { item ->
                tvTitle.text = "Chỉnh sửa món đồ"
                etName.setText(item.name)
                etCategory.setText(item.category)
                etColor.setText(item.color)
                etStyle.setText("${item.season} • ${item.style}")
                selectedImageUri = item.imageUri
                item.imageUri?.let { imagePreview.setImageURI(Uri.parse(it)); imagePreview.scaleType = ImageView.ScaleType.CENTER_CROP }
            }
        }

        findViewById<MaterialButton>(R.id.btnSaveItem).setOnClickListener {
            val name = etName.text?.toString()?.trim().orEmpty()
            if (name.isBlank()) { etName.error = "Bạn chưa nhập tên món đồ"; return@setOnClickListener }
            val category = normalizeCategory(etCategory.text?.toString()?.trim().orEmpty().ifBlank { "Tops" })
            val color = etColor.text?.toString()?.trim().orEmpty().ifBlank { "Chưa phân loại" }
            val styleInput = etStyle.text?.toString()?.trim().orEmpty().ifBlank { "All Seasons • Casual" }
            val parts = styleInput.split("•", limit = 2).map { it.trim() }
            val old = editingItem
            val item = ClothingItem(
                id = old?.id ?: 0,
                ownerEmail = ownerEmail,
                name = name,
                category = category,
                color = color,
                season = parts.getOrElse(0) { "All Seasons" },
                style = parts.getOrElse(1) { parts[0] },
                imageUri = selectedImageUri,
                isInLaundry = old?.isInLaundry ?: false,
		laundryStage = old?.laundryStage ?: 0,
                isFavorite = old?.isFavorite ?: false,
                createdAt = old?.createdAt ?: System.currentTimeMillis()
            )
            lifecycleScope.launch {
                if (old == null) dao.insertClothing(item) else dao.updateClothing(item)
                Toast.makeText(this@AddEditItemActivity, "Đã lưu món đồ vào tủ", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }

    private fun normalizeCategory(value: String): String = when (value.trim().lowercase()) {
        "tops", "áo", "ao", "áo trên" -> "Tops"
        "bottoms", "quần", "váy", "quần / váy", "quan", "vay" -> "Bottoms"
        "shoes", "giày", "giay" -> "Shoes"
        "bags", "túi", "tui" -> "Bags"
        "accessories", "phụ kiện", "phu kien" -> "Accessories"
        else -> value.trim().replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }
    }
}
