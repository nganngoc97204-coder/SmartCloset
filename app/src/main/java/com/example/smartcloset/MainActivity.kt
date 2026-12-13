package com.example.smartcloset

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private val dao by lazy { SmartClosetDatabase.getDatabase(this).smartClosetDao() }
    private val session by lazy { SessionManager(this) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tilEmail = findViewById<TextInputLayout>(R.id.tilEmail)
        val tilPassword = findViewById<TextInputLayout>(R.id.tilPassword)
        val etEmail = findViewById<TextInputEditText>(R.id.etEmail)
        val etPassword = findViewById<TextInputEditText>(R.id.etPassword)
        val tvSubtitle = findViewById<TextView>(R.id.tvSubtitle)
        val btnLogin = findViewById<MaterialButton>(R.id.btnLogin)
        tvSubtitle.text = "Tủ đồ thông minh cho mỗi ngày\nTài khoản demo: demo@smartcloset.app  •  SmartCloset123"
        btnLogin.isEnabled = false

        lifecycleScope.launch {
            val demoEmail = "demo@smartcloset.app"
            if (dao.getUser(demoEmail) == null) {
                dao.insertUser(UserEntity(demoEmail, "Tủ Đồ Thông Minh Guest", PasswordUtil.hash("SmartCloset123")))
            }
            val activeEmail = session.currentEmail()
            if (activeEmail != null && dao.getUser(activeEmail) != null) openHome(activeEmail)
            else if (activeEmail != null) session.signOut()
            btnLogin.isEnabled = true
        }

        btnLogin.setOnClickListener {
            val email = etEmail.text?.toString()?.trim()?.lowercase().orEmpty()
            val password = etPassword.text?.toString().orEmpty()
            tilEmail.error = null; tilPassword.error = null
            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                tilEmail.error = "Vui lòng nhập email hợp lệ"; return@setOnClickListener
            }
            if (password.isBlank()) { tilPassword.error = "Vui lòng nhập mật khẩu"; return@setOnClickListener }
            lifecycleScope.launch {
                val user = dao.getUser(email)
                if (user == null || !PasswordUtil.verify(password, user.passwordHash)) {
                    tilPassword.error = "Email hoặc mật khẩu chưa chính xác"
                } else {
                    session.signIn(user.email)
                    openHome(user.email)
                }
            }
        }
        findViewById<TextView>(R.id.tvForgotPassword).setOnClickListener { startActivity(Intent(this, ForgotPasswordActivity::class.java)) }
        findViewById<TextView>(R.id.tvSignUp).setOnClickListener { startActivity(Intent(this, SignUpActivity::class.java)) }
    }

    private fun openHome(email: String) {
        startActivity(Intent(this, HomeActivity::class.java).putExtra("USER_EMAIL", email))
        finish()
    }
}
