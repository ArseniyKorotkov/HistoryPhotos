package by.arsy.historyphotos.feature.places.presentation.viewModel

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers

sealed interface DispatcherProvider {
    val dispatcher: CoroutineDispatcher

    data object Main : DispatcherProvider {
        override val dispatcher: CoroutineDispatcher = Dispatchers.Main
    }

    data object IO : DispatcherProvider {
        override val dispatcher: CoroutineDispatcher = Dispatchers.IO
    }

    data object Default : DispatcherProvider {
        override val dispatcher: CoroutineDispatcher = Dispatchers.Default
    }
}
