package by.arsy.historyphotos.app

import android.app.Application
import by.arsy.historyphotos.feature.places.di.placesModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@App)

            modules(
                placesModule,
            )
        }
    }
}
