package com.example.calculator.data.security

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey

class PassKeyStorage(context: Context) {

    private val masterKey = MasterKey.Builder(context)
        .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
        .build()

    private val prefs = EncryptedSharedPreferences.create(
        context,
        "passkey_prefs",
        masterKey,
        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
    )

    fun savePassKey(pin: String) {
        prefs.edit().putString("PASS_KEY", pin).apply()
    }

    fun getPassKey(): String? {
        return prefs.getString("PASS_KEY", null)
    }

    fun clear() {
        prefs.edit().remove("PASS_KEY").apply()
    }

    fun isCreated(): Boolean = prefs.contains("PASS_KEY")
}
