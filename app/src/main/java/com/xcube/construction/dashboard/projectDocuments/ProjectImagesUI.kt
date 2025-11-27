package com.xcube.construction.dashboard.projectDocuments

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.xcube.construction.xcubeLib.retrofit.dataModel.ProjectImageDataModel

@Composable
fun PreviewProjectImagesUI(itemImage: ProjectImageDataModel) {
    Box {
        Card {
            AsyncImage(
                model = itemImage.imageLink,
                contentDescription = "",
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(200.dp)
            )
        }
    }
}

@Composable
fun projectImageCard(imageModel: List<ProjectImageDataModel>, modifier: Modifier) {

    LazyVerticalGrid(
        columns = GridCells.Fixed(2), // You can adjust the number of columns here
        contentPadding = PaddingValues(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = modifier
    ) {
        items(imageModel) { image ->
            PreviewProjectImagesUI(image)
        }
    }


}


@Composable
fun projectListScreen() {
    val sampleList = listOf(
        ProjectImageDataModel(
            1,
            "site1",
            "jpg",
            "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTZO2xAmzc5nUF56AT-zB1SSQcADVKRE2nWqg&s"
        ),
        ProjectImageDataModel(
            1,
            "site1",
            "jpg",
            "https://thumbs.dreamstime.com/b/under-construction-site-3-14413497.jpg"
        ),
        ProjectImageDataModel(
            1,
            "site1",
            "jpg",
            "https://images.squarespace-cdn.com/content/v1/62ff891a2b4e2453e8aebfb8/22fa3318-6e85-4329-b344-c220b88ea506/City+Place+Project+_Granite+Construction+Feb+6+2020-20.jpg"
        ),
        ProjectImageDataModel(
            1,
            "site1",
            "jpg",
            "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTHmhj1jeBwRXOt_RwPfzlCgZXAsfkdB1vhPA&s"
        ),
        ProjectImageDataModel(
            1,
            "site1",
            "jpg",
            "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTZO2xAmzc5nUF56AT-zB1SSQcADVKRE2nWqg&s"
        ),
        ProjectImageDataModel(
            1,
            "site1",
            "jpg",
            "https://professional.photo/wp-content/uploads/2019/03/Professional-Photographer-in-Houston-Construction-Photography-Expert-Mauricio-Ramirez-v009-compressor.jpg"
        ),
        ProjectImageDataModel(
            1,
            "site1",
            "jpg",
            "https://thumbs.dreamstime.com/b/under-construction-site-3-14413497.jpg"
        ),
        ProjectImageDataModel(
            1,
            "site1",
            "jpg",
            "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTZO2xAmzc5nUF56AT-zB1SSQcADVKRE2nWqg&s"
        ),
        ProjectImageDataModel(
            1,
            "site1",
            "jpg",
            "https://images.squarespace-cdn.com/content/v1/62ff891a2b4e2453e8aebfb8/22fa3318-6e85-4329-b344-c220b88ea506/City+Place+Project+_Granite+Construction+Feb+6+2020-20.jpg"
        )
    )
    projectImageCard(sampleList, modifier = Modifier)

}