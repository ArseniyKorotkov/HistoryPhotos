package by.arsy.historyphotos.feature.places.domain.di

import by.arsy.historyphotos.feature.places.domain.GetImagesUseCase
import org.koin.dsl.module

val domainModule =
    module {
        factory {
            GetImagesUseCase(
                imageRepository = get(),
            )
        }
    }
