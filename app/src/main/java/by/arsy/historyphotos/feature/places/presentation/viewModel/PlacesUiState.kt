package by.arsy.historyphotos.feature.places.presentation.viewModel

import by.arsy.historyphotos.feature.places.domain.ImageModel
import okio.IOException

sealed interface PlacesUiState {
    data object Loading : PlacesUiState

    data class Content(
        val images: List<ImageModel>,
    ) : PlacesUiState

    data class Error(
        val exception: IOException,
    ) : PlacesUiState
}
