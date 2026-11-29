package by.arsy.historyphotos.feature.places.presentation.viewModel

import by.arsy.historyphotos.feature.places.domain.ImageModel

data class UiState(
    val imageList: List<ImageModel> = listOf(),
    val imageDownloadState: ImageDownloadState = ImageDownloadState.Loading,
)

sealed interface ImageDownloadState {
    data object Loading : ImageDownloadState

    data object Complete : ImageDownloadState
}
