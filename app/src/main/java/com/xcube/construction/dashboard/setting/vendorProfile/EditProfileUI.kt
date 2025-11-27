package com.xcube.construction.dashboard.setting.vendorProfile

import android.content.Context
import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
import com.xcube.construction.R
import com.xcube.construction.dashboard.createProject.AddressField
import com.xcube.construction.dashboard.createProject.AddressForm
import com.xcube.construction.xcubeLib.retrofit.ApiClient
import com.xcube.construction.xcubeLib.retrofit.viewModel.ProfileViewModel
import androidx.lifecycle.viewmodel.compose.viewModel


@Composable
fun PreviewEditProfile(context: Context, profileViewModel: ProfileViewModel) {
    //val profileViewModel: ProfileViewModel = viewModel(LocalViewModelStoreOwner.current!!)

    val states = profileViewModel.states

    val cities = profileViewModel.cities


    Log.e("TAG", "PreviewEditProfile: states -- ${states.value} ")
    Log.e("TAG", "PreviewEditProfile: cities -- ${cities.value} ")
    // Trigger the API call when this composable appears
    LaunchedEffect(Unit) {
        Log.e("TAG", "launhed effects:  ")
        profileViewModel.fetchStates()
    }

    val Poppins = FontFamily(
        Font(R.font.poppins)
    )


    val customTextStyle = TextStyle(
        fontFamily = Poppins,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        color = Color(0xFF9E9E9E)
    )

    MaterialTheme(
        typography = Typography(bodyLarge = customTextStyle)
    ) {
        EditProfileForm(customTextStyle, context)
    }
}


@Composable
fun EditProfileForm(textStyle: TextStyle, context: Context) {
    Box(modifier = Modifier.fillMaxSize()) { // <-- fillMaxSize to give full screen constraint
        Column(
            modifier = Modifier
                .wrapContentHeight()
                .padding(vertical = 5.dp), verticalArrangement = Arrangement.SpaceEvenly
        ) {

            EditProfileField(label = "Full Name *", "Full Name", textStyle, context)
            EditProfileField(label = "Phone Number *", "Mobile Number", textStyle, context)
            EditProfileField(label = "Email Address *", "Email Address", textStyle, context)
            EditProfileField(label = "Date of Birth", "Date of Birth", textStyle, context)
            EditProfileField(label = "State *", "State", textStyle, context)
            EditProfileField(label = "City *", "City", textStyle, context)
            EditProfileField(label = "Postal Code *", "Postal Code", textStyle, context)

        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditProfileField(label: String, hint: String, textStyle: TextStyle, context: Context) {
    val text = remember { mutableStateOf("") }
    val expanded = remember { mutableStateOf(false) }

    val textColor = Color(ContextCompat.getColor(context, R.color.extra_l_black))
    Text(text = label, style = textStyle, color = textColor, modifier = Modifier.padding(5.dp))

    // Use dropdown for "State *"
    if (label == "State *" || label == "City *") {
        val viewModel: ProfileViewModel = viewModel(LocalViewModelStoreOwner.current!!)
        val stateList = viewModel.states.value.map { it.name }
        val cityList = viewModel.cities.value.map { it.name }

        androidx.compose.material3.ExposedDropdownMenuBox(
            expanded = expanded.value,
            onExpandedChange = { expanded.value = !expanded.value }
        ) {
            OutlinedTextField(
                value = text.value,
                onValueChange = { text.value = it },
                placeholder = { Text("Enter $hint") },
                readOnly = true,
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxSize(),
                trailingIcon = {
                    androidx.compose.material3.ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded.value)
                },
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.LightGray,
                    unfocusedIndicatorColor = Color.LightGray,
                    cursorColor = Color.Black
                ),
                textStyle = TextStyle(color = Color.Black)
            )

            ExposedDropdownMenu(
                expanded = expanded.value,
                onDismissRequest = { expanded.value = false }
            ) {
                stateList.forEach { state ->
                    androidx.compose.material3.DropdownMenuItem(
                        text = { Text(state) },
                        onClick = {
                            text.value = state
                            expanded.value = false
                        }
                    )
                }
            }

            ExposedDropdownMenu(
                expanded = expanded.value,
                onDismissRequest = { expanded.value = false }
            ) {
                cityList.forEach { state ->
                    androidx.compose.material3.DropdownMenuItem(
                        text = { Text(state) },
                        onClick = {
                            text.value = state
                            expanded.value = false
                        }
                    )
                }
            }



        }
    } else {
        // Regular text field
        OutlinedTextField(
            value = text.value,
            onValueChange = { text.value = it },
            placeholder = { Text("Enter $hint") },
            modifier = Modifier.fillMaxSize(),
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
            textStyle = TextStyle(color = Color.Black)
        )
    }

    Spacer(modifier = Modifier.height(12.dp))
}
