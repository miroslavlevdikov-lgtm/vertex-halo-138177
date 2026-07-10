package gbcorp.c002.vertexhalo.pro

import android.app.Application
import gbcorp.c002.vertexhalo.pro.di.dataModule
import gbcorp.c002.vertexhalo.pro.di.dispatcherModule
import gbcorp.c002.vertexhalo.pro.di.viewModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin

class VRTXHApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        val appModules = dataModule + viewModule + dispatcherModule

        startKoin {
            androidLogger()
            androidContext(this@VRTXHApplication)
            modules(appModules)
        }
    }
}