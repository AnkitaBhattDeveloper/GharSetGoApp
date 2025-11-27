package com.xcube.construction.xcubeLib.components.helper

import android.content.Context
import android.content.Intent
import android.preference.PreferenceManager
import java.util.Locale

object LocaleHelper {

    fun changeLanguage(context: Context, languageCode: String, targetClass: Class<*>) {
        persistLanguage(context, languageCode)
        val intent = Intent(context, targetClass)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TASK or Intent.FLAG_ACTIVITY_NEW_TASK
        context.startActivity(intent)
    }


    fun setLocale(context: Context, language: String): Context {
        val locale = Locale(language)
        Locale.setDefault(locale)

        val resources = context.resources
        val config = resources.configuration
        config.setLocale(locale)
        return context.createConfigurationContext(config)

    }


    fun persistLanguage(context: Context, language: String) {
        val prefs = context.getSharedPreferences("app_lang", Context.MODE_PRIVATE)
        prefs.edit().putString("app_lang", language).apply()
    }

    fun getLanguage(context: Context): String {
        val pref = context.getSharedPreferences("app_lang", Context.MODE_PRIVATE)
        return pref.getString("app_lang", Locale.getDefault().language) ?: "en"
    }


}