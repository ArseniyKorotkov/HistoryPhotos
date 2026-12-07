package by.arsy.historyphotos.feature.places.di

import by.arsy.historyphotos.feature.places.data.di.dataModule
import by.arsy.historyphotos.feature.places.domain.di.domainModule
import by.arsy.historyphotos.feature.places.presentation.di.presentationModule
import org.koin.dsl.module

val placesModule =
    module {
        includes(
            dataModule,
            domainModule,
            presentationModule,
        )
    }
