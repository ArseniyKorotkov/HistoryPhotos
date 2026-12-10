package by.arsy.historyphotos.feature.places.presentation.ui

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import by.arsy.historyphotos.feature.places.presentation.viewModel.PlacesUiState
import by.arsy.historyphotos.feature.places.presentation.viewModel.PlacesViewModel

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

        is PlacesUiState.Error -> {
            Text(
                text = "Loading wrong",
                modifier = modifier,
            )
        }
    }
}
