package com.example.smartcloset
import android.os.Bundle
import android.widget.*
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
class LaundryActivity: PremiumScreen() {
 override fun onCreate(savedInstanceState:Bundle?) { super.onCreate(savedInstanceState); screen("Chăm sóc quần áo","Đồ chưa sạch sẽ không được gợi ý phối đồ.")
 val dao=SmartClosetDatabase.getDatabase(this).smartClosetDao(); val email=SessionManager(this).currentEmail().orEmpty()
 lifecycleScope.launch { val items=dao.getAllClothes(email); if(items.isEmpty()) content.addView(label("Tủ đồ đang trống")); items.sortedByDescending { it.isInLaundry }.forEach { item ->
 content.addView(label(item.name)); val spinner=Spinner(this@LaundryActivity); spinner.adapter=ArrayAdapter(this@LaundryActivity,android.R.layout.simple_spinner_dropdown_item,listOf("Đã sạch","Chờ giặt","Đang giặt","Đang phơi")); spinner.setSelection(if(item.isInLaundry) item.laundryStage.coerceIn(1,3) else 0); content.addView(spinner)
 action("Cập nhật") { lifecycleScope.launch { dao.setLaundryStage(item.id,email,spinner.selectedItemPosition); Toast.makeText(this@LaundryActivity,"Đã lưu",Toast.LENGTH_SHORT).show() } }
 } }
 }
}
