package com.example.smartcloset

import android.util.Base64
import java.security.SecureRandom
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.PBEKeySpec

object PasswordUtil {
    private const val ITERATIONS = 120_000
    private const val KEY_LENGTH = 256

    fun hash(password: String): String {
        val salt = ByteArray(16).also { SecureRandom().nextBytes(it) }
        val derived = derive(password, salt, ITERATIONS)
        return "pbkdf2-sha256\$$ITERATIONS\$${Base64.encodeToString(salt, Base64.NO_WRAP)}\$${Base64.encodeToString(derived, Base64.NO_WRAP)}"
    }

    fun verify(password: String, stored: String): Boolean {
        return try {
            val parts = stored.split('$')
            if (parts.size != 4 || parts[0] != "pbkdf2-sha256") return false
            val iterations = parts[1].toInt()
            val salt = Base64.decode(parts[2], Base64.NO_WRAP)
            val expected = Base64.decode(parts[3], Base64.NO_WRAP)
            val actual = derive(password, salt, iterations)
            java.security.MessageDigest.isEqual(expected, actual)
        } catch (_: Exception) { false }
    }

    private fun derive(password: String, salt: ByteArray, iterations: Int): ByteArray {
        val spec = PBEKeySpec(password.toCharArray(), salt, iterations, KEY_LENGTH)
        return try { SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).encoded }
        finally { spec.clearPassword() }
    }
}
