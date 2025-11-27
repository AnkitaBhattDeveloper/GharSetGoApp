package com.xcube.construction.dashboard.projectDocuments

import android.util.Log
import android.widget.Space
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.xcube.construction.R
import com.xcube.construction.dashboard.createProject.AddressForm
import androidx.compose.ui.text.TextStyle
import com.xcube.construction.xcubeLib.retrofit.dataModel.ProjectDocDataModel
import com.xcube.construction.xcubeLib.retrofit.dataModel.VendorImageListDataModel

@Preview(showBackground = true)
@Composable
fun PreviewProjectDocumentUI() {
    Log.e("TAG", "ProjectDocumentUI: ---- Project Document ")

    val Poppins = FontFamily(
        Font(R.font.poppins) // ensure this font is present in res/font
    )
    val customTextStyle = androidx.compose.ui.text.TextStyle(
        fontFamily = Poppins,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        color = Color.Black // grey_text_color
    )

    val documentList = listOf(
        ProjectDocDataModel(1, "Construction Plan", "pdf",""),
        ProjectDocDataModel(2, "Site Inspection Report","pdf", ""),
        ProjectDocDataModel(3, "Safety Guidelines","doc", ""),
        ProjectDocDataModel(4, "Material Checklist","doc", ""),
        ProjectDocDataModel(5, "Work Progress Report","pdf", "")

    )


    MaterialTheme(
        typography = Typography(
            bodyLarge = customTextStyle
        )
    ) {
        documentListScreen(documentList, customTextStyle)

    }


}

@Composable
fun DocumentField(documentName: String,extension:String, textStyle: TextStyle) {
    var value = remember { mutableStateOf("") }

    Row(
        // <- start of the main Row
        horizontalArrangement = Arrangement.Start,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Card(
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.padding(8.dp),
            border = BorderStroke(1.dp, Color.LightGray),
            colors = CardColors(Color.White, Color.White, Color.White, Color.White)
        ) {
            Row(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically // Align Text and Image vertically centered
            ) {
                Image(
                    painter = if (extension == "pdf") painterResource(id = R.drawable.file) else painterResource(id = R.drawable.doc_file),
                    contentDescription = "image",
                    modifier = Modifier
                        .size(30.dp)
                        .padding(end = 8.dp) // Padding between image and text
                )
                Text(text = documentName, style = textStyle)
                Spacer(modifier = Modifier.weight(1f)) // 👈 Pushes "uploaded on" to the right

                Image(
                    painter = painterResource(id = R.drawable.download),
                    contentDescription = "",
                    modifier = Modifier
                        .padding(start = 8.dp)
                        .size(20.dp)
                )
            }
        }
    }
}

@Composable
fun documentListScreen(documentList: List<ProjectDocDataModel>, textStyle: TextStyle) {
    LazyColumn {
        items(documentList.size) { index ->
            DocumentField(documentName = documentList[index].docName, extension = documentList[index].extension, textStyle = textStyle)
        }
    }


}

