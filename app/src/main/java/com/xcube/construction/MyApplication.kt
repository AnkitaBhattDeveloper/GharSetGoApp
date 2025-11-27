package com.xcube.construction

import android.app.Application
import android.content.Context
import com.xcube.construction.xcubeLib.components.helper.LocaleHelper

class MyApplication : Application() {
    override fun attachBaseContext(base: Context?) {
        super.attachBaseContext(base?.let {
            LocaleHelper.setLocale(
                it,
                LocaleHelper.getLanguage(it)
            )
        })

    }

    override fun onCreate() {
        super.onCreate()
    }
}