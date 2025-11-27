package com.xcube.construction

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.material3.Text
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.airbnb.lottie.LottieAnimationView
import com.airbnb.lottie.LottieDrawable
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SplashScreen : AppCompatActivity() {

    private lateinit var loader: LottieAnimationView
    private lateinit var compose: ComposeView
    private lateinit var context: Context


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_splash_screen)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        supportActionBar?.hide()
        context = this
        loader = findViewById<LottieAnimationView>(R.id.iv_splash_loader)
        loader.playAnimation()
        loader.repeatCount = LottieDrawable.INFINITE


        compose = findViewById(R.id.tv_appName)
        val brush = Brush.linearGradient(
            colors = listOf(Color.Magenta, Color.Blue)
        )

        compose.setContent {
            Text(
                text = "House Builder",
                style = TextStyle(
                    brush = brush,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Cursive

                )
            )
        }


        CoroutineScope(Dispatchers.Main).launch {
            delay(3000)
            redirectedScreen()
        }


    }


    private fun redirectedScreen() {
        startActivity(Intent(context, LoginScreen::class.java))
        finish()
    }


}

