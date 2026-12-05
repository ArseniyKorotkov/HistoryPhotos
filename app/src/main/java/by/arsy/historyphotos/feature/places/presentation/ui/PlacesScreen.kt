package by.arsy.historyphotos.feature.places.presentation.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import by.arsy.historyphotos.feature.places.domain.ImageModel
import by.arsy.historyphotos.presentation.theme.HistoryPhotosTheme
import coil3.compose.AsyncImage

@Composable
fun PlacesScreen(
    imageList: List<ImageModel>,
    modifier: Modifier = Modifier,
) {
    Box(
        contentAlignment = Alignment.TopStart,
        modifier = modifier,
    ) {
        LazyColumn {
            items(
                items = imageList,
                key = { it.id },
            ) { imageEntity ->
                ImageRow(
                    imageEntity = imageEntity,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }
    }
}

@Composable
private fun ImageRow(
    imageEntity: ImageModel,
    modifier: Modifier = Modifier,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier,
    ) {
        AsyncImage(
            model = imageEntity.imageUrl,
            contentDescription = null,
            modifier = Modifier.size(50.dp),
        )
        Text(
            text = imageEntity.title,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PlaceScreenPreview() {
    HistoryPhotosTheme {
        PlacesScreen(
            imageList =
                listOf(
                    ImageModel(
                        id = 801671,
                        title = "Перекрёсток улиц Советской и Ленинской",
                        imageUrl = "/f/0/o/f0o4h75hj65k7jexwq.jpg",
                    ),
                    ImageModel(
                        id = 530072,
                        title = "Беларуская кантора Дзяржаўнага банка СССР",
                        imageUrl = "3/s/q/3sq6yxxuzafzcpy2dr.jpg",
                    ),
                ),
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ImageRowPreview() {
    HistoryPhotosTheme {
        ImageRow(
            imageEntity =
                ImageModel(
                    id = 801671,
                    title = "Перекрёсток улиц Советской и Ленинской",
                    imageUrl = "/f/0/o/f0o4h75hj65k7jexwq.jpg",
                ),
        )
    }
}
