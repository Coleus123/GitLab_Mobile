package com.example.project.core.network

import android.content.Context
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import android.util.Base64
import androidx.core.content.edit
import com.example.project.app.di.AppScope
import java.security.KeyStore
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec
import javax.inject.Inject

@AppScope
class ApiConfigRepositoryImpl @Inject constructor(
    context: Context
) : ApiConfigRepository {

    private val prefs = context.getSharedPreferences("api_config", Context.MODE_PRIVATE)
    private val keyStore = KeyStore.getInstance("AndroidKeyStore").apply { load(null) }

    override suspend fun saveConfig(config: ApiConfig) {
        val cipher = Cipher.getInstance(TRANSFORMATION).apply {
            init(Cipher.ENCRYPT_MODE, key())
        }
        prefs.edit {
            putString(KEY_BASE_URL, config.baseUrl)
                .putString(KEY_TOKEN, encode(cipher.doFinal(config.apiToken.toByteArray())))
                .putString(KEY_IV, encode(cipher.iv))
        }
    }

    override suspend fun getConfig(): ApiConfig? {
        val baseUrl = prefs.getString(KEY_BASE_URL, null) ?: return null
        val token = prefs.getString(KEY_TOKEN, null) ?: return null
        val iv = prefs.getString(KEY_IV, null) ?: return null
        val cipher = Cipher.getInstance(TRANSFORMATION).apply {
            init(Cipher.DECRYPT_MODE, key(), GCMParameterSpec(128, decode(iv)))
        }
        return ApiConfig(baseUrl, String(cipher.doFinal(decode(token))))
    }

    override suspend fun clearConfig() {
        prefs.edit { clear() }
        keyStore.deleteEntry(ALIAS)
    }

    private fun encode(data: ByteArray) =
        Base64.encodeToString(data, Base64.NO_WRAP)

    private fun decode(data: String) =
        Base64.decode(data, Base64.NO_WRAP)

    private fun key(): SecretKey =
        (keyStore.getKey(ALIAS, null) as? SecretKey)
            ?: KeyGenerator.getInstance("AES", "AndroidKeyStore").apply {
                init(
                    KeyGenParameterSpec.Builder(
                        ALIAS,
                        KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT
                    )
                        .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
                        .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
                        .setKeySize(256)
                        .build()
                )
            }.generateKey()

    private companion object {
        const val ALIAS = "gitlab_api_token"
        const val TRANSFORMATION = "AES/GCM/NoPadding"
        const val KEY_BASE_URL = "base_url"
        const val KEY_TOKEN = "api_token"
        const val KEY_IV = "api_token_iv"
    }
}