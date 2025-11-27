package com.xcube.construction.dashboard.setting.language

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.xcube.construction.DashboardActivity
import com.xcube.construction.R
import com.xcube.construction.dashboard.setting.SettingFragment
import com.xcube.construction.xcubeLib.components.helper.LocaleHelper
import com.xcube.construction.xcubeLib.retrofit.dataModel.LanguageDataModel

@Composable
fun previewLanguage(context: Context) {
    val popins = FontFamily(Font(R.font.poppins))

    val customTextStyle = TextStyle(
        fontFamily = popins,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        color = Color(0xFF9E9E9E)
    )

    val languages = listOf(
        LanguageDataModel("অসমীয়া", "Assamese", "as"),
        LanguageDataModel("বাংলা", "Bengali", "bn"),
        LanguageDataModel("English", "English", "en"),
        LanguageDataModel("ગુજરાતી", "Gujarati", "gu"),
        LanguageDataModel("हिन्दी", "Hindi", "hi"),
        LanguageDataModel("मराठी", "Marathi", "mr"),
        LanguageDataModel("ਪੰਜਾਬੀ", "Punjabi", "pa"),
        LanguageDataModel("संस्कृतम्", "Sanskrit", "sa"),
        LanguageDataModel("தமிழ்", "Tamil", "ta"),
        LanguageDataModel("తెలుగు", "Telugu", "te"),
        LanguageDataModel("اُردُو", "Urdu", "ur"),
    )

    // Fix: Give LazyVerticalGrid bounded height
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(18.dp)
    ) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            horizontalArrangement = Arrangement.spacedBy(20.dp),
            modifier = Modifier.fillMaxSize() // important to constrain the height!
        ) {
            items(languages) { (native, english, code) ->
                LanguageField(label = english, sub_label = native, textStyle = customTextStyle) {
                    LocaleHelper.changeLanguage(
                        context = context,
                        code,
                        DashboardActivity::class.java
                    )
                }

            }
        }
    }
}


@Composable
fun LanguageField(sub_label: String, label: String, textStyle: TextStyle, onClick: () -> Unit) {
    val popins = FontFamily(Font(R.font.poppins))
    // val customColor = Color(ContextCompat.getColor(context, R.color.extra_l_black))
    Box(
        modifier = Modifier
            .border(
                width = 1.dp,
                color = Color.LightGray,
                shape = RoundedCornerShape(10.dp)
            )
            .padding(10.dp)
            .clickable { onClick() }
    ) {

        Column {
            Text(
                text = label,
                fontFamily = popins,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier
                    .wrapContentHeight()
                    .padding(horizontal = 4.dp, vertical = 4.dp)
            )
            Text(
                text = sub_label,
                style = textStyle,
                modifier = Modifier
                    .wrapContentHeight()
                    .padding(horizontal = 4.dp)
            )
        }
    }

}