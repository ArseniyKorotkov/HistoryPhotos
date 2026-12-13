package by.arsy.historyphotos.feature.places.presentation.di

import by.arsy.di.CoroutineDispatcherProvider
import by.arsy.di.DispatcherProvider
import by.arsy.historyphotos.feature.places.presentation.viewModel.PlacesViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val presentationModule =
    module {
        single<DispatcherProvider> { CoroutineDispatcherProvider() }
        viewModel {
            PlacesViewModel(
                getImagesUseCase = get(),
                dispatcherProvider = get(),
            )
        }
    }
