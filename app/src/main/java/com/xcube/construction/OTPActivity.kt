package com.xcube.construction

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.widget.AppCompatButton
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.xcube.construction.databinding.ActivityOtpactivityBinding
import com.xcube.construction.resetPassword.ResetPassword
import com.xcube.construction.xcubeLib.components.BaseAPC

class OTPActivity : BaseAPC() {
    private lateinit var binding: ActivityOtpactivityBinding
    private lateinit var compose_view: ComposeView
    private lateinit var btn_submit: AppCompatButton
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityOtpactivityBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        supportActionBar?.hide()
        bootStrapInit()
    }

    override val context: Context
        get() = this

    override fun bootStrapInit() {
        initializeViews()
        initializeListeners()

    }


    override fun initializeViews() {
        binding.apply {
            compose_view = otpComposeView
            btn_submit = btnSubmit

        }
        compose_view.setContent {
            //OtpComposable()
            PreviewOtpComposable()
        }
    }

    override fun initializeInputs() {

    }

    override fun initializeListeners() {
        btn_submit.setOnClickListener {
            startActivity(Intent(context, ResetPassword::class.java))
            finish()
        }
    }





    @Preview(showBackground = true, heightDp = 200, widthDp = 130)
    @Composable
    private fun PreviewOtpComposable() {
        //OtpComposable()
        OTPInputView { otp ->
            Log.e("TAG", "OtpComposable: otp -- $otp ")

        }
    }


    @Composable
    private fun OTPInputView(
        otpLength: Int = 4,
        onOtpComplete: (String) -> Unit
    ) {
        val otpValue = remember { mutableStateListOf(*Array(otpLength) { "" }) }
        val focusRequesters = remember { List(otpLength) { FocusRequester() } }

        Row(
            horizontalArrangement = Arrangement.spacedBy(20.dp),
            modifier = Modifier
                .padding(horizontal = 15.dp)
                .padding(vertical = 10.dp)
                .wrapContentWidth()
                .wrapContentHeight(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            repeat(otpLength) { index ->
                OutlinedTextField(
                    value = otpValue[index],
                    onValueChange = { value ->
                        if (value.length <= 1 && value.all { it.isDigit() }) {
                            otpValue[index] = value

                            if (value.isNotEmpty() && index < otpLength - 1) {
                                focusRequesters[index + 1].requestFocus()
                            }

                            val currentOtp = otpValue.joinToString("")
                            if (currentOtp.length == otpLength) {
                                onOtpComplete(currentOtp)
                            }
                        }
                    },
                    modifier = Modifier
                        .width(50.dp)
                        .height(50.dp)
                        .focusRequester(focusRequesters[index]), // 🟢 Apply the focus requester
                    textStyle = TextStyle(
                        fontSize = 20.sp,
                        textAlign = TextAlign.Center,
                        fontFamily = FontFamily.Serif
                    ),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp)
                )
            }
        }

        /*// 🟡 Focus the first box on start
        LaunchedEffect(Unit) {
            delay(300) // Optional: give the UI some time to draw
            focusRequesters.firstOrNull()?.requestFocus()
        }*/
    }
    override fun onBackPressed() {
        super.onBackPressed()
    }
}