package com.xcube.construction.dashboard.payment

import android.content.Context
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardElevation
import androidx.compose.material3.Icon
import androidx.compose.material3.Shapes
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.xcube.construction.R
import com.xcube.construction.xcubeLib.retrofit.dataModel.TransactionHistoryDataModel


@Composable
fun PreviewTransaction(context: Context, list: List<TransactionHistoryDataModel>) {
    val popins = FontFamily(Font(R.font.poppins))
    val color = Color(ContextCompat.getColor(context, R.color.d_blue))
    val customTextStyle = TextStyle(
        fontSize = 15.sp,
        fontWeight = FontWeight.Bold,
        fontFamily = popins,
    )

    LazyColumn(modifier = Modifier.padding(vertical = 20.dp, horizontal = 5.dp)) {
        list.forEach { transactionDay ->
            item {
                Text(
                    text = transactionDay.date,
                    style = customTextStyle,
                    color = color,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp)
                )

            }
            items(transactionDay.m) { item ->
                TransactionField(
                    textStyle = customTextStyle,
                    item.name,
                    item.location,
                    item.time,
                    item.payment,
                    context,
                    userImage = null
                )

            }

        }
    }
}

@Composable
fun TransactionField(
    textStyle: TextStyle,
    name: String,
    location: String,
    time: String,
    pay: String,
    context: Context,
    userImage: ImageBitmap?
) {
    val color = Color(ContextCompat.getColor(context, R.color.extra_l_yellow))
    val payColor = Color(ContextCompat.getColor(context, R.color.green))
    val textColor = Color(ContextCompat.getColor(context, R.color.extra_l_black))

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp)
            .background(color = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(10.dp)


    ) {
        Row(
            modifier = Modifier
                .background(color = Color.White)
                .padding(5.dp)
        ) {
            Box(
                modifier = Modifier
                    .padding(10.dp)
                    .size(40.dp)
                    .clip(RoundedCornerShape(100))
                    .border(1.dp, Color.Gray, RoundedCornerShape(100))
                    .background(color = color),
                contentAlignment = Alignment.Center
            ) {
                if (userImage != null) {
                    Image(
                        bitmap = userImage,
                        contentDescription = "User Image",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    val initials = name.split(" ")
                        .mapNotNull { it.firstOrNull()?.toString()?.uppercase() }
                        .take(2)
                        .joinToString("")

                    Text(
                        text = initials,
                        color = textColor,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(vertical = 5.dp)
            ) {
                Text(
                    text = name,
                    style = textStyle,
                    modifier = Modifier.padding(horizontal = 5.dp)
                )
                Text(
                    text = location, modifier = Modifier.padding(horizontal = 5.dp)
                )
            }
            Column() {
                Text(
                    text = "\u20B9 $pay", // INR symbol
                    style = textStyle,
                    modifier = Modifier
                        .align(alignment = Alignment.CenterHorizontally),
                    color = payColor
                )

                Row(verticalAlignment = Alignment.CenterVertically) {
                   /* Icon(
                        imageVector = Icons.Default.AccessTime,
                        contentDescription = "time",
                        modifier = Modifier.size(20.dp),
                        tint = Color.Gray
                    )
                    Spacer(modifier = Modifier.width(2.dp))*/
                    Text(
                        text = time, // INR symbol
                        modifier = Modifier
                            .padding(
                                horizontal = 5.dp
                            )
                            .align(alignment = Alignment.CenterVertically)
                    )
                }
            }
        }
    }

}