package com.example.smartcloset
import android.content.Intent
import android.graphics.Typeface
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
open class PremiumScreen : AppCompatActivity() {
    lateinit var content: LinearLayout
    fun dp(n:Int) = (n*resources.displayMetrics.density).toInt()
    fun label(s:String, size:Float=15f): TextView = TextView(this).apply { text=s; textSize=size; setTextColor(getColor(R.color.text_dark)); setPadding(0,dp(8),0,dp(8)) }
    fun action(s:String, parent:LinearLayout=content, run:()->Unit): MaterialButton = MaterialButton(this).apply { text=s; isAllCaps=false; setOnClickListener { run() }; parent.addView(this) }
    fun screen(title:String, subtitle:String) {
        val root=LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setBackgroundColor(getColor(R.color.bg_soft_white)) }
        val scroll=ScrollView(this); content=LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(dp(20),dp(24),dp(20),dp(24)) }
        content.addView(label("SMART CLOSET  /  PREMIUM",12f)); content.addView(label(title,30f).apply { typeface=Typeface.SERIF }); content.addView(label(subtitle))
        scroll.addView(content); root.addView(scroll,LinearLayout.LayoutParams(-1,0,1f))
        val nav=LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        listOf("Nhà" to HomeActivity::class.java,"Tủ đồ" to ClosetActivity::class.java,"Bộ phối" to OutfitListActivity::class.java,"Lịch" to OutfitCalendarActivity::class.java).forEach { (name,target) ->
            nav.addView(Button(this).apply { text=name; textSize=11f; isAllCaps=false; setOnClickListener { startActivity(Intent(this@PremiumScreen,target).addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)); finish() } },LinearLayout.LayoutParams(0,dp(54),1f))
        }; root.addView(nav); setContentView(root)
    }
    fun preview(parent:LinearLayout, items:List<ClothingItem>) {
        val row=LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }; parent.addView(row)
        items.forEach { item -> val col=LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }; row.addView(col,LinearLayout.LayoutParams(0,-2,1f)); col.addView(ImageView(this).apply { scaleType=ImageView.ScaleType.CENTER_CROP; setImageResource(R.drawable.ic_clothing_placeholder); item.imageUri?.let { runCatching { setImageURI(android.net.Uri.parse(it)) } } },LinearLayout.LayoutParams(-1,dp(100))); col.addView(label(item.name,12f)) }
    }
}
