package by.arsy.historyphotos.feature.places.presentation.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import by.arsy.historyphotos.feature.places.domain.GetImagesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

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
        viewModelScope.launch {
            withContext(dispatcherProvider.dispatcher) {
                _placesUiState.update {
                    PlacesUiState.Content(images = getImagesUseCase.execute())
                }
            }
        }
    }
}
