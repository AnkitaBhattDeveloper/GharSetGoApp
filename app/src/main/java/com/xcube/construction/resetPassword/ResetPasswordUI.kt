package com.xcube.construction.resetPassword

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.xcube.construction.R


@Preview(showBackground = true, heightDp = 200, widthDp = 130)
@Composable
fun PreviewPasswordInputField() {
    var newPassword by rememberSaveable { mutableStateOf("") }
    var confirmPassword by rememberSaveable { mutableStateOf("") }
    val font = FontFamily(Font(R.font.poppins))


    Log.e("TAG", "PreviewPasswordInputField: new password-- $newPassword" )
    Log.e("TAG", "PreviewPasswordInputField: confirm password-- $confirmPassword" )

    Column {
        passwordInputFieldPreview(
            passwordValue = newPassword,
            onPasswordChange = { newPassword = it },
            hint = "New password",
            font = font
        )
        passwordInputFieldPreview(
            passwordValue = confirmPassword,
            onPasswordChange = { confirmPassword = it },
            hint = "Confirm new password",
            font = font
        )
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun passwordInputFieldPreview(
    passwordValue: String,
    onPasswordChange: (String) -> Unit,
    hint: String,
    modifier: Modifier = Modifier,
    font: FontFamily
) {
    var passwordVisible by remember { mutableStateOf(false) }
    var textColor = colorResource(id = R.color.drawable_color)


    TextField(
        value = passwordValue,
        onValueChange = onPasswordChange,
        placeholder = { Text(text=hint) },
        textStyle = TextStyle(
            fontSize = 15.sp,
            fontFamily = font,
            color = textColor
        ), modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 10.dp)
            .shadow(10.dp, shape = RoundedCornerShape(10.dp))
            .background(Color.White, shape = RoundedCornerShape(10.dp)),
        shape = RoundedCornerShape(10.dp),
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Lock,
                contentDescription = "Password Icon",
                tint = textColor,
                modifier = modifier
                    .width(18.dp)
                    .height(18.dp)
            )

        },
        trailingIcon = {
            var image = if (passwordVisible)
                Icons.Default.Visibility
            else
                Icons.Default.VisibilityOff
            IconButton(onClick = { passwordVisible = !passwordVisible }) {
                Icon(
                    imageVector = image,
                    contentDescription = if (passwordVisible) "Hide password" else "Show password"
                )
            }

        },
        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
        colors = TextFieldDefaults.textFieldColors(
            containerColor = Color.White,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            disabledIndicatorColor = Color.Transparent
        )


    )


}