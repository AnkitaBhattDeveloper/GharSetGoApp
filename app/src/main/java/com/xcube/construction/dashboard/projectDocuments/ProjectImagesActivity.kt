package com.xcube.construction.dashboard.projectDocuments

import android.content.Context
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.platform.ComposeView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.xcube.construction.R
import com.xcube.construction.databinding.ActivityProjectImagesBinding
import com.xcube.construction.xcubeLib.components.BaseAPC

class ProjectImagesActivity : BaseAPC() {
    private lateinit var compose_view: ComposeView
    private lateinit var binding: ActivityProjectImagesBinding
    override val context: Context
        get() = this


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityProjectImagesBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        bootStrapInit()


    }


    override fun bootStrapInit() {
        initializeViews()
    }

    override fun initializeViews() {
       binding.apply {
           compose_view = composeView
       }
        compose_view.setContent {
            projectListScreen()
        }
    }

    override fun initializeInputs() {
        TODO("Not yet implemented")
    }

    override fun initializeListeners() {
        TODO("Not yet implemented")
    }


}