package com.xcube.construction.dashboard.createProject

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.motionEventSpy
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.max
import androidx.compose.ui.unit.sp
import com.xcube.construction.R


@Preview(showBackground = true)
@Composable
fun AddressFormPreview() {
    val Poppins = FontFamily(
        Font(R.font.poppins) // ensure this font is present in res/font
    )
    val customTextStyle = TextStyle(
        fontFamily = Poppins,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        color = Color(0xFF9E9E9E) // grey_text_color
    )
    MaterialTheme(
        typography = Typography(
            bodyLarge = customTextStyle
        )
    ) {
        AddressForm(customTextStyle)
    }
    //  textField()
}

@Composable
fun AddressForm(textStyle: TextStyle) {
    Box(modifier = Modifier.fillMaxSize()) { // <-- fillMaxSize to give full screen constraint
        Column(
            modifier = Modifier
                .wrapContentHeight()
                .padding(vertical = 5.dp), verticalArrangement = Arrangement.SpaceEvenly
        ) {

            AddressField(label = "House No. *","House No.", textStyle)
            AddressField(label = "Street Address *","Street Address", textStyle)
            AddressField(label = "Locality / Area *","Locality / Area", textStyle)
            AddressField(label = "City *","City", textStyle)
            AddressField(label = "State *","State", textStyle)
            AddressField(label = "Postal Code *","Postal Code", textStyle)
            AddressField(label = "Postal Code *","Postal Code", textStyle)
            AddressField(label = "Landmark *","Landmark", textStyle)

        }
    }
}


@Composable
fun AddressField(label: String,hint:String, textStyle: TextStyle) {
    var text = rememberSaveable { mutableStateOf("") }
    Text(
        text = label,
        style = textStyle,
        modifier = Modifier.padding(5.dp)
    )

    OutlinedTextField(
        value = text.value,
        onValueChange = { text.value = it },
        placeholder = { Text(text = "Enter $hint") },
        modifier = Modifier
            .fillMaxWidth(),
        maxLines = 5,
        shape = RoundedCornerShape(20.dp),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            focusedIndicatorColor = Color.LightGray,
            unfocusedIndicatorColor = Color.LightGray,
            cursorColor = Color.Black
        ),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
        singleLine = true,
        textStyle= TextStyle(color = Color.Black)
    )
    Spacer(modifier = Modifier.height(12.dp))

}

@Composable
fun ContactFormPreview() {
    val popins = FontFamily(Font(R.font.poppins))
    val customTextStyle = TextStyle(
        fontFamily = popins,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        color = Color(0xFF9E9E9E) // grey_text_color
    )
    MaterialTheme(
        typography = Typography(
            bodyLarge = customTextStyle
        )
    ) {
        ContactForm(customTextStyle)
    }
}


@Composable
fun ContactForm(textStyle: TextStyle) {
    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .wrapContentHeight()
                .padding(5.dp)
        ) {
            contactField("Mobile Number*","Mobile Number", textStyle)
            contactField("Alternate Mobile Number*","Alternate Mobile Number", textStyle)
        }
    }

}


@Composable
fun contactField(label: String,hint:String, textStyle: TextStyle) {

    val text = remember { mutableStateOf("") }

    Text(text = label, style = textStyle, modifier = Modifier.padding(5.dp))

    OutlinedTextField(
        value = text.value, onValueChange = { text.value = it },
        placeholder = { Text(text = "Enter $hint")},
        modifier = Modifier.fillMaxSize(),
        maxLines = 5,
        shape = RoundedCornerShape(20.dp),
        colors = TextFieldDefaults.colors(focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent, focusedIndicatorColor = Color.LightGray, unfocusedIndicatorColor = Color.LightGray, cursorColor = Color.Black),

        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
        singleLine = true,
        textStyle= TextStyle(color = Color.Black)
    )
    Spacer(modifier = Modifier.height(12.dp))


}


