package com.xcube.construction.dashboard.job

import android.content.Context
import android.os.Bundle
import androidx.compose.ui.platform.ComposeView
import androidx.navigation.ui.AppBarConfiguration
import com.xcube.construction.dashboard.setting.vendorProfile.myImageScreen
import com.xcube.construction.databinding.ActivityJobDetailBinding
import com.xcube.construction.xcubeLib.components.BaseAPC

class JobDetailActivity : BaseAPC() {

    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var binding: ActivityJobDetailBinding
    private lateinit var compose_view: ComposeView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityJobDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        bootStrapInit()
    }


    override val context: Context
        get() = this

    override fun bootStrapInit() {
        initializeViews()
    }

    override fun initializeViews() {
     binding.apply {
         compose_view = composeView
         incCustomToolbarLayout.tvToolbarHeading.text = "Job Detail"
     }

        compose_view.setContent {
            myImageScreen()
        }
    }

    override fun initializeInputs() {
        TODO("Not yet implemented")
    }

    override fun initializeListeners() {
        TODO("Not yet implemented")
    }



}