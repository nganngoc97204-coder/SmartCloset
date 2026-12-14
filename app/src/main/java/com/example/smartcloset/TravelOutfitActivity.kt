package com.example.smartcloset
import android.os.Bundle
import android.widget.*
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.URL
import java.net.URLEncoder
class TravelOutfitActivity: PremiumScreen() {
 override fun onCreate(savedInstanceState:Bundle?) { super.onCreate(savedInstanceState); screen("Hành trình phong cách","Lên đồ theo ngày và chuẩn bị hành lý.")
 val dao=SmartClosetDatabase.getDatabase(this).smartClosetDao(); val email=SessionManager(this).currentEmail().orEmpty(); val prefs=getSharedPreferences("travel_"+email,0)
 val place=EditText(this).apply { hint="Điểm đến"; setText(prefs.getString("place","")) }; content.addView(place)
 val days=EditText(this).apply { hint="Số ngày (1–14)"; inputType=2; setText(prefs.getInt("days",3).toString()) }; content.addView(days)
 val result=LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }; val weather=label("")
 action("Lập kế hoạch / cập nhật thời tiết") { val destination=place.text.toString().trim(); val count=days.text.toString().toIntOrNull(); if(destination.isBlank() || count==null || count !in 1..14) { place.error="Nhập điểm đến và số ngày hợp lệ"; return@action }
 prefs.edit().putString("place",destination).putInt("days",count).apply(); result.removeAllViews(); weather.text="Đang lấy thời tiết…"
 lifecycleScope.launch { val temp=withContext(Dispatchers.IO) { runCatching { fun fetch(url:String):JSONObject { val c=URL(url).openConnection(); c.connectTimeout=8000; c.readTimeout=8000; return JSONObject(c.getInputStream().bufferedReader().use { it.readText() }) }; val geo=fetch("https://geocoding-api.open-meteo.com/v1/search?count=1&name="+URLEncoder.encode(destination,"UTF-8")).getJSONArray("results").getJSONObject(0); fetch("https://api.open-meteo.com/v1/forecast?latitude="+geo.getDouble("latitude")+"&longitude="+geo.getDouble("longitude")+"&current=temperature_2m").getJSONObject("current").getDouble("temperature_2m") }.getOrNull() }
 weather.text=if(temp==null) "Không lấy được thời tiết; gợi ý trung tính." else "Nhiệt độ hiện tại: $temp °C (Open-Meteo; không phải dự báo từng ngày)"
 val clothes=dao.getAllClothes(email).filter { !it.isInLaundry }; val packed=linkedMapOf<Int,ClothingItem>(); repeat(count) { day ->
 val selected=listOf("Tops","Bottoms","Shoes").mapNotNull { cat -> val options=clothes.filter { it.category.equals(cat,true) }.sortedByDescending { if(temp!=null && ((temp<20 && it.season.contains("Đông",true)) || (temp>=25 && it.season.contains("Hè",true)))) 1 else 0 }; if(options.isEmpty()) null else options[day%options.size] }; result.addView(label("Ngày ${day+1}",22f)); if(selected.size<2) result.addView(label("Chưa đủ đồ sạch phù hợp")); preview(result,selected); selected.forEach { packed[it.id]=it }
 }; result.addView(label("Checklist hành lý",24f)); packed.values.forEach { item -> val key=destination+"_"+count+"_"+item.id; result.addView(CheckBox(this@TravelOutfitActivity).apply { text=item.name; isChecked=prefs.getBoolean(key,false); setOnCheckedChangeListener { _,checked -> prefs.edit().putBoolean(key,checked).apply() } }) }
 }
 }; content.addView(weather); content.addView(result)
 }
}
