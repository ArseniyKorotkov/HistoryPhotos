package by.arsy.historyphotos.feature.places.data.di

import by.arsy.historyphotos.feature.places.data.ImageRepositoryImpl
import by.arsy.historyphotos.feature.places.data.mapper.ImageMapper
import by.arsy.historyphotos.feature.places.data.storage.ImageStorage
import by.arsy.historyphotos.feature.places.domain.ImageRepository
import org.koin.dsl.module

val dataModule =
    module {
        single<ImageStorage> { ImageStorage() }
        single<ImageMapper> { ImageMapper() }
        single<ImageRepository> {
            ImageRepositoryImpl(
                imageStorage = get(),
                imageMapper = get(),
            )
        }
    }
