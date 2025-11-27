package com.xcube.construction

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.xcube.construction.databinding.ActivityForgotPasswordBinding

class ForgotPassword : AppCompatActivity() {
    private lateinit var binding: ActivityForgotPasswordBinding
    private lateinit var btn_submit: AppCompatButton
    private lateinit var context: Context
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityForgotPasswordBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        supportActionBar?.hide()
        context = this
        bootStrapInit()
    }


    private fun bootStrapInit() {
        initializeViews()
        initializeListeners()


    }

    private fun initializeViews() {
        binding.apply {
            btn_submit = submit
        }

    }

    private fun initializeListeners() {
        Log.e("TAG", "initializeListeners: btn submit", )
        btn_submit.setOnClickListener {
            Log.e("TAG", "initializeListeners: btn submit233333333333", )
            startActivity(Intent(context, OTPActivity::class.java))
            finish()
        }

    }

    override fun onBackPressed() {
        super.onBackPressed()
    }

}