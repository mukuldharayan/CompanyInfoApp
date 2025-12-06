package com.example.configurableinfoapp

import android.content.Context
import com.google.gson.Gson
import android.util.Log
import java.nio.charset.Charset

object ConfigManager {
    private var config: AppConfig? = null

    fun loadConfig(context: Context) {
        try {
            val input = context.assets.open("app_config.json")
            val json = input.bufferedReader().use { it.readText() }
            config = Gson().fromJson(json, AppConfig::class.java)
            Log.d("ConfigManager", "Config loaded OK")
        } catch (e: Exception) {
            Log.e("ConfigManager", "Error loading config", e)
            config = AppConfig()
        }
    }

    fun getConfig(): AppConfig = config ?: AppConfig()
}