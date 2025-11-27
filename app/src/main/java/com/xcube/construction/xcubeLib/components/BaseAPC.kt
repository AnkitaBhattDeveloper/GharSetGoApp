package com.xcube.construction.xcubeLib.components

import android.content.Context
import androidx.appcompat.app.AppCompatActivity

abstract class BaseAPC():AppCompatActivity() {
    abstract val context:Context
    abstract fun bootStrapInit()
    abstract fun initializeViews()
    abstract fun initializeInputs()
    abstract fun initializeListeners()

}