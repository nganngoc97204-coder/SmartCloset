package com.example.smartcloset

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import kotlinx.coroutines.launch

class SignUpActivity : AppCompatActivity() {
    private val dao by lazy { SmartClosetDatabase.getDatabase(this).smartClosetDao() }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign_up)
        val tilName = findViewById<TextInputLayout>(R.id.tilFullName)
        val tilEmail = findViewById<TextInputLayout>(R.id.tilSignUpEmail)
        val tilPassword = findViewById<TextInputLayout>(R.id.tilSignUpPassword)
        val tilConfirm = findViewById<TextInputLayout>(R.id.tilConfirmPassword)
        val etName = findViewById<TextInputEditText>(R.id.etFullName)
        val etEmail = findViewById<TextInputEditText>(R.id.etSignUpEmail)
        val etPassword = findViewById<TextInputEditText>(R.id.etSignUpPassword)
        val etConfirm = findViewById<TextInputEditText>(R.id.etConfirmPassword)
        findViewById<ImageButton>(R.id.btnBackSignUp).setOnClickListener { finish() }
        findViewById<TextView>(R.id.tvBackToLogin).setOnClickListener { finish() }

        findViewById<MaterialButton>(R.id.btnRegister).setOnClickListener {
            val name = etName.text?.toString()?.trim().orEmpty()
            val email = etEmail.text?.toString()?.trim()?.lowercase().orEmpty()
            val password = etPassword.text?.toString().orEmpty()
            val confirm = etConfirm.text?.toString().orEmpty()
            listOf(tilName, tilEmail, tilPassword, tilConfirm).forEach { it.error = null }
            when {
                name.isBlank() -> { tilName.error = "Vui lòng nhập họ và tên"; return@setOnClickListener }
                !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() -> { tilEmail.error = "Email chưa đúng định dạng"; return@setOnClickListener }
                password.length < 8 -> { tilPassword.error = "Mật khẩu cần ít nhất 8 ký tự"; return@setOnClickListener }
                password != confirm -> { tilConfirm.error = "Mật khẩu nhập lại chưa khớp"; return@setOnClickListener }
            }
            lifecycleScope.launch {
                if (dao.getUser(email) != null) { tilEmail.error = "Email này đã được đăng ký"; return@launch }
                try {
                    dao.insertUser(UserEntity(email, name, PasswordUtil.hash(password)))
                    SessionManager(this@SignUpActivity).signIn(email)
                    startActivity(Intent(this@SignUpActivity, HomeActivity::class.java).putExtra("USER_EMAIL", email))
                    finishAffinity()
                } catch (_: Exception) { tilEmail.error = "Không thể tạo tài khoản, vui lòng thử lại" }
            }
        }
    }
}
