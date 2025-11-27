package com.xcube.construction

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.text.Spannable
import android.text.SpannableString
import android.text.Spanned
import android.text.TextPaint
import android.text.method.LinkMovementMethod
import android.text.style.ClickableSpan
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.xcube.construction.databinding.ActivityLoginScreenBinding

class LoginScreen : AppCompatActivity() {

    private lateinit var context: Context
    private lateinit var tv_createAccnt: TextView
    private lateinit var tv_forgot_pass: TextView
    private lateinit var btn_login: AppCompatButton
    private lateinit var binding: ActivityLoginScreenBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityLoginScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        supportActionBar?.hide()

        context = this
        bootStarpInit()


    }

    private fun bootStarpInit() {
        initializeViews()
        initializeInputs()
        initializeListeners()
    }


    private fun initializeViews() {
        binding.apply {
            tv_createAccnt = tvSignUp
            tv_forgot_pass = tvForgotPassword
            btn_login = btnLogin
        }
    }

    private fun initializeInputs() {
        val textView = findViewById<TextView>(R.id.tv_sign_up)

        val fullText = "Didn't have an account? Create an Account"
        val spannable = SpannableString(fullText)

        val clickableSpan = object : ClickableSpan() {
            override fun onClick(widget: View) {
                startActivity(Intent(context,SignUpScreen::class.java))
                finish()
            }

            override fun updateDrawState(ds: TextPaint) {
                super.updateDrawState(ds)
                ds.color = ContextCompat.getColor(context, R.color.teal_700) // Color fix
                ds.isUnderlineText = false
                ds.typeface = Typeface.DEFAULT_BOLD
            }
        }

        val startIndex = fullText.indexOf("Create an Account")
        val endIndex = startIndex + "Create an Account".length

        spannable.setSpan(clickableSpan, startIndex, endIndex, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)

        textView.text = spannable
        textView.movementMethod = LinkMovementMethod.getInstance()
        textView.highlightColor = Color.TRANSPARENT

    }


    private fun initializeListeners() {
        tv_forgot_pass.setOnClickListener{
            startActivity(Intent(context,ForgotPassword::class.java))
            finish()
        }
        btn_login.setOnClickListener{
            startActivity(Intent(context,DashboardActivity::class.java))
            finish()
        }
        Toast.makeText(context, "btn clicked", Toast.LENGTH_SHORT).show()

    }


    /*
        private fun setBtn() {
            val brush = Brush.linearGradient(
                colors = listOf(Color.Yellow, Color.Yellow)
            )

            composeView.setContent {
                val screenWidth = LocalConfiguration.current.screenWidthDp.dp
                val buttonWidth = screenWidth * 0.8f
                val brush = Brush.linearGradient(
                    colors = listOf(Color.Yellow, Color.Yellow)
                )

                MaterialTheme {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color.Transparent),
                        contentAlignment = Alignment.TopCenter // Move button to bottom
                    ) {
                        Button(
                            onClick = { initializeListeners() },
                            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                            shape = RoundedCornerShape(16.dp),
                            contentPadding = PaddingValues(),
                            modifier = Modifier
                                .width(buttonWidth)
                                .height(50.dp)
                                .padding(bottom = 40.dp) // Add space from bottom
                        ) {
                            Box(
                                modifier = Modifier
                                    .background(brush, shape = RoundedCornerShape(16.dp))
                                    .fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("Sign in", color = Color.Black)
                            }
                        }
                    }
                }
            }

        }
    */

}