package com.xcube.construction.dashboard.setting.vendorProfile

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.xcube.construction.xcubeLib.retrofit.dataModel.VendorImageListDataModel
@Composable
fun ImageCard(imageItem: VendorImageListDataModel) {
    Card(
        modifier = Modifier
            .wrapContentWidth()
            .wrapContentHeight().padding(end = 15.dp),

        elevation = CardDefaults.cardElevation(5.dp),
        colors = CardDefaults.cardColors(contentColor = Color.White)
        
    ) {
        AsyncImage(
            model = imageItem.image_url,
            contentDescription = imageItem.image_desc,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(200.dp)

        )
    }
}


@Composable
fun ImageList(imageList: List<VendorImageListDataModel>, modifier: Modifier) {
    LazyRow(
        modifier = modifier
            //.wrapContentHeight()
            .height(200.dp) // <-- Set a fixed or max height

    ) {
        items(imageList) { image ->
            ImageCard(image)
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun myImageScreen() {

    val sampleImages = listOf(
        VendorImageListDataModel(1, "firstImage", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTZO2xAmzc5nUF56AT-zB1SSQcADVKRE2nWqg&s"),
        VendorImageListDataModel(2, "firstImage", "https://thumbs.dreamstime.com/b/under-construction-site-3-14413497.jpg"),
        VendorImageListDataModel(3, "firstImage", "https://images.squarespace-cdn.com/content/v1/62ff891a2b4e2453e8aebfb8/22fa3318-6e85-4329-b344-c220b88ea506/City+Place+Project+_Granite+Construction+Feb+6+2020-20.jpg"),
        VendorImageListDataModel(4, "firstImage", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTHmhj1jeBwRXOt_RwPfzlCgZXAsfkdB1vhPA&s"),
        VendorImageListDataModel(5, "firstImage", "https://professional.photo/wp-content/uploads/2019/03/Professional-Photographer-in-Houston-Construction-Photography-Expert-Mauricio-Ramirez-v009-compressor.jpg")
    )

    ImageList(
        sampleImages,
        modifier = Modifier
    ) // No extra padding


}







