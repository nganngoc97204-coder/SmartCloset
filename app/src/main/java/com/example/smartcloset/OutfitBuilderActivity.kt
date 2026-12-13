package com.example.smartcloset

import android.os.Bundle
import android.net.Uri
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AlertDialog
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.launch

class OutfitBuilderActivity : AppCompatActivity() {

    private val dao by lazy {
        SmartClosetDatabase.getDatabase(this).smartClosetDao()
    }

    private val ownerEmail by lazy {
        SessionManager(this).currentEmail().orEmpty()
    }

    private var tops = emptyList<ClothingItem>()
    private var bottoms = emptyList<ClothingItem>()
    private var shoes = emptyList<ClothingItem>()

    private var topIndex = 0
    private var bottomIndex = 0
    private var shoesIndex = 0

    // Hien thi hinh anh mon do
    private fun showClothingImage(
        imageView: ImageView,
        item: ClothingItem?
    ) {
        // Loai bo lop mau phu tren hinh anh
        imageView.imageTintList = null
        imageView.clearColorFilter()

        // Can chinh hinh anh
        imageView.scaleType = ImageView.ScaleType.CENTER_CROP

        // Xoa hinh anh cu
        imageView.setImageDrawable(null)

        val imageUri = item?.imageUri

        if (!imageUri.isNullOrBlank()) {
            try {
                imageView.setImageURI(Uri.parse(imageUri))
            } catch (e: Exception) {
                imageView.setImageDrawable(null)
            }
        }

        // Hien thi anh mac dinh neu khong co anh
        if (imageView.drawable == null) {
            imageView.setImageResource(
                R.drawable.ic_clothing_placeholder
            )
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_outfit_builder)

        val tvTop = findViewById<TextView>(
            R.id.tvPreviewTop
        )

        val tvBottom = findViewById<TextView>(
            R.id.tvPreviewBottom
        )

        val tvShoes = findViewById<TextView>(
            R.id.tvPreviewShoes
        )

        val etName = findViewById<TextInputEditText>(
            R.id.etOutfitName
        )

        val imgTop = findViewById<ImageView>(
            R.id.previewTopImage
        )

        val imgBottom = findViewById<ImageView>(
            R.id.previewBottomImage
        )

        val imgShoes = findViewById<ImageView>(
            R.id.previewShoesImage
        )

        // Cap nhat hinh anh va ten mon do
        fun refresh() {

            val top = tops.getOrNull(topIndex)
            val bottom = bottoms.getOrNull(bottomIndex)
            val shoe = shoes.getOrNull(shoesIndex)

            showClothingImage(imgTop, top)
            showClothingImage(imgBottom, bottom)
            showClothingImage(imgShoes, shoe)

            tvTop.text =
                top?.name ?: "Chưa có áo trong tủ"

            tvBottom.text =
                bottom?.name ?: "Chưa có quần / váy trong tủ"

            tvShoes.text =
                shoe?.name ?: "Chưa có giày trong tủ"
        }

        // Lay du lieu tu Room Database
        lifecycleScope.launch {

            repeatOnLifecycle(Lifecycle.State.STARTED) {

                dao.observeClothes(ownerEmail).collect { list ->

                    tops = list.filter {
                        it.category.equals("Tops", true) &&
                                !it.isInLaundry
                    }

                    bottoms = list.filter {
                        it.category.equals("Bottoms", true) &&
                                !it.isInLaundry
                    }

                    shoes = list.filter {
                        it.category.equals("Shoes", true) &&
                                !it.isInLaundry
                    }

                    topIndex = topIndex.coerceIn(
                        0,
                        (tops.size - 1).coerceAtLeast(0)
                    )

                    bottomIndex = bottomIndex.coerceIn(
                        0,
                        (bottoms.size - 1).coerceAtLeast(0)
                    )

                    shoesIndex = shoesIndex.coerceIn(
                        0,
                        (shoes.size - 1).coerceAtLeast(0)
                    )

                    refresh()
                }
            }
        }

        // Nut quay lai
        findViewById<ImageButton>(
            R.id.btnBackBuilder
        ).setOnClickListener {
            finish()
        }

        // Hop thoai chon mon do
        fun choose(
            title: String,
            items: List<ClothingItem>,
            selected: Int,
            onPick: (Int) -> Unit
        ) {

            if (items.isEmpty()) {
                Toast.makeText(
                    this,
                    "Chưa có món đồ sạch phù hợp",
                    Toast.LENGTH_SHORT
                ).show()

                return
            }

            AlertDialog.Builder(this)
                .setTitle(title)
                .setSingleChoiceItems(
                    items.map {
                        "${it.name} • ${it.color}"
                    }.toTypedArray(),
                    selected
                ) { dialog, index ->

                    onPick(index)
                    refresh()
                    dialog.dismiss()

                }
                .setNegativeButton("Hủy", null)
                .show()
        }

        // Chon ao
        findViewById<MaterialButton>(
            R.id.btnPickTop
        ).setOnClickListener {

            choose("Chọn áo", tops, topIndex) {
                topIndex = it
            }
        }

        // Chon quan hoac vay
        findViewById<MaterialButton>(
            R.id.btnPickBottom
        ).setOnClickListener {

            choose("Chọn quần / váy", bottoms, bottomIndex) {
                bottomIndex = it
            }
        }

        // Chon giay
        findViewById<MaterialButton>(
            R.id.btnPickShoes
        ).setOnClickListener {

            choose("Chọn giày", shoes, shoesIndex) {
                shoesIndex = it
            }
        }

        // Luu bo phoi
        findViewById<MaterialButton>(
            R.id.btnSaveOutfit
        ).setOnClickListener {

            val chosen = listOfNotNull(
                tops.getOrNull(topIndex),
                bottoms.getOrNull(bottomIndex),
                shoes.getOrNull(shoesIndex)
            )

            if (chosen.size < 2) {

                Toast.makeText(
                    this,
                    "Cần ít nhất 2 món đồ sẵn sàng để tạo bộ phối",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            val name = etName.text
                ?.toString()
                ?.trim()
                .orEmpty()
                .ifBlank { "Bộ phối của tôi" }

            lifecycleScope.launch {

                dao.createOutfit(
                    OutfitEntity(
                        ownerEmail = ownerEmail,
                        name = name
                    ),
                    chosen.map { it.id }
                )

                Toast.makeText(
                    this@OutfitBuilderActivity,
                    "Đã lưu bộ phối vào bộ sưu tập",
                    Toast.LENGTH_SHORT
                ).show()

                finish()
            }
        }
    }
}