package by.arsy.historyphotos.feature.places.presentation.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import by.arsy.historyphotos.feature.places.domain.ImageModel
import by.arsy.historyphotos.feature.places.presentation.viewModel.PlacesUiState
import by.arsy.historyphotos.feature.places.presentation.viewModel.PlacesViewModel
import coil3.compose.AsyncImage

@Composable
fun PlacesRoute(
    viewModel: PlacesViewModel,
    modifier: Modifier = Modifier,
) {
    val placesUiState by viewModel.placesUiState.collectAsStateWithLifecycle()

    when (val state = placesUiState) {
        is PlacesUiState.Loading ->
            Text(
                text = "Loading...",
                modifier = modifier,
            )

        is PlacesUiState.Content ->
            PlacesScreen(
                imageList = state.images,
                modifier = modifier,
            )
    }
}

@Composable
private fun PlacesScreen(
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
