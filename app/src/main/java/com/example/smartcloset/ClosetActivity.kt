package com.example.smartcloset

import android.content.Intent
import android.content.res.ColorStateList
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.launch

class ClosetActivity : AppCompatActivity() {
    private lateinit var adapter: ClothingAdapter
    private val dao by lazy { SmartClosetDatabase.getDatabase(this).smartClosetDao() }
    private val ownerEmail by lazy { SessionManager(this).currentEmail().orEmpty() }
    private var allClothes: List<ClothingItem> = emptyList()
    private var selectedCategory = "All"
    private var searchQuery = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_closet)

        val btnBack = findViewById<ImageButton>(R.id.btnBackCloset)
        val tvItemCount = findViewById<TextView>(R.id.tvItemCount)
        val etSearch = findViewById<TextInputEditText>(R.id.etSearchCloset)
        val rvGrid = findViewById<RecyclerView>(R.id.rvClosetGrid)
        val fabAdd = findViewById<FloatingActionButton>(R.id.fabAddClothing)
        val chips = listOf(
            findViewById<MaterialButton>(R.id.chipAll),
            findViewById<MaterialButton>(R.id.chipTops),
            findViewById<MaterialButton>(R.id.chipBottoms),
            findViewById<MaterialButton>(R.id.chipShoes),
            findViewById<MaterialButton>(R.id.chipBags)
        )

        btnBack.setOnClickListener { finish() }
        adapter = ClothingAdapter(emptyList()) { item ->
            startActivity(Intent(this, ItemDetailActivity::class.java).putExtra("CLOTHING_ID", item.id))
        }
        rvGrid.layoutManager = GridLayoutManager(this, 2)
        rvGrid.adapter = adapter
        tvItemCount.setOnClickListener { startActivity(Intent(this, LaundryActivity::class.java)) }

        fun render() {
            val filtered = allClothes.filter { item ->
                val categoryMatches = selectedCategory == "All" || item.category.equals(selectedCategory, true)
                val queryMatches = searchQuery.isBlank() || item.name.contains(searchQuery, true) || item.color.contains(searchQuery, true)
                categoryMatches && queryMatches
            }
            adapter.updateList(filtered)
            tvItemCount.text = "${filtered.size} / ${allClothes.size} món đồ"
            val active = ColorStateList.valueOf(ContextCompat.getColor(this, R.color.blush_primary))
            val normal = ColorStateList.valueOf(ContextCompat.getColor(this, R.color.blush_light))
            chips.forEachIndexed { index, chip -> chip.backgroundTintList = if (listOf("All", "Tops", "Bottoms", "Shoes", "Bags")[index] == selectedCategory) active else normal }
        }

        selectedCategory = intent.getStringExtra("FILTER_CATEGORY") ?: "All"
        chips.forEachIndexed { index, chip -> chip.setOnClickListener { selectedCategory = listOf("All", "Tops", "Bottoms", "Shoes", "Bags")[index]; render() } }
        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) { searchQuery = s?.toString()?.trim().orEmpty(); render() }
            override fun afterTextChanged(s: Editable?) = Unit
        })
        fabAdd.setOnClickListener { startActivity(Intent(this, AddEditItemActivity::class.java)) }

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                dao.observeClothes(ownerEmail).collect { allClothes = it; render() }
            }
        }
    }
}
