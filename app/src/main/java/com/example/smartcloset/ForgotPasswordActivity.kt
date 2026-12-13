package com.example.smartcloset

import android.os.Bundle
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import kotlinx.coroutines.launch

/** Offline coursework flow: reset is local and does not send an email or verify identity. */
class ForgotPasswordActivity : AppCompatActivity() {
    private val dao by lazy { SmartClosetDatabase.getDatabase(this).smartClosetDao() }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forgot_password)
        val tilEmail = findViewById<TextInputLayout>(R.id.tilForgotEmail)
        val tilNew = findViewById<TextInputLayout>(R.id.tilNewPassword)
        val tilConfirm = findViewById<TextInputLayout>(R.id.tilConfirmNewPassword)
        val etEmail = findViewById<TextInputEditText>(R.id.etForgotEmail)
        val etNew = findViewById<TextInputEditText>(R.id.etNewPassword)
        val etConfirm = findViewById<TextInputEditText>(R.id.etConfirmNewPassword)
        findViewById<ImageButton>(R.id.btnBackForgot).setOnClickListener { finish() }
        findViewById<TextView>(R.id.tvBackLoginFromForgot).setOnClickListener { finish() }
        findViewById<MaterialButton>(R.id.btnSendReset).setOnClickListener {
            val email = etEmail.text?.toString()?.trim()?.lowercase().orEmpty()
            val password = etNew.text?.toString().orEmpty()
            val confirm = etConfirm.text?.toString().orEmpty()
            listOf(tilEmail, tilNew, tilConfirm).forEach { it.error = null }
            when {
                !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() -> { tilEmail.error = "Nhập email hợp lệ"; return@setOnClickListener }
                password.length < 8 -> { tilNew.error = "Mật khẩu cần ít nhất 8 ký tự"; return@setOnClickListener }
                password != confirm -> { tilConfirm.error = "Mật khẩu xác nhận không khớp"; return@setOnClickListener }
            }
            lifecycleScope.launch {
                if (dao.updatePassword(email, PasswordUtil.hash(password)) == 0) {
                    tilEmail.error = "Không tìm thấy tài khoản này"
                } else {
                    Toast.makeText(this@ForgotPasswordActivity, "Đã cập nhật mật khẩu trên thiết bị. Hãy đăng nhập lại.", Toast.LENGTH_LONG).show()
                    finish()
                }
            }
        }
    }
}
