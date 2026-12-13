package by.arsy.historyphotos.feature.places.presentation.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import by.arsy.di.DispatcherProvider
import by.arsy.historyphotos.feature.places.domain.GetImagesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.IOException
import kotlin.coroutines.cancellation.CancellationException

class PlacesViewModel(
    private val getImagesUseCase: GetImagesUseCase,
    private val dispatcherProvider: DispatcherProvider,
) : ViewModel() {
    private val _placesUiState = MutableStateFlow<PlacesUiState>(value = PlacesUiState.Loading)
    val placesUiState = _placesUiState.asStateFlow()

    init {
        updateImages()
    }

    fun updateImages() {
        _placesUiState.update { PlacesUiState.Loading }

        viewModelScope.launch(context = dispatcherProvider.io) {
            val result = runCatching { getImagesUseCase.execute() }

            result
                .onSuccess { images ->
                    _placesUiState.update { PlacesUiState.Content(images = images) }
                }.onFailure { throwable ->
                    if (throwable is CancellationException) throw throwable

                    val reason = loadingErrorReason(throwable)
                    _placesUiState.update { PlacesUiState.Error(errorReason = reason) }
                }
        }
    }

    private fun loadingErrorReason(throwable: Throwable): LoadingError =
        when (throwable) {
            is IOException -> LoadingError.NO_INTERNET
            else -> LoadingError.UNKNOWN
        }
}
