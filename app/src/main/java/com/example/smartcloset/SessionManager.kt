package com.example.smartcloset

import android.content.Context

class SessionManager(context: Context) {
    private val prefs = context.getSharedPreferences("smart_closet_session", Context.MODE_PRIVATE)
    fun signIn(email: String) { prefs.edit().putString(KEY_EMAIL, email).apply() }
    fun currentEmail(): String? = prefs.getString(KEY_EMAIL, null)
    fun signOut() { prefs.edit().remove(KEY_EMAIL).apply() }
    companion object { private const val KEY_EMAIL = "current_user_email" }
}
