package gbcorp.c002.vertexhalo.pro.di

import gbcorp.c002.vertexhalo.pro.data.datastore.VRTXHOnboardingPrefs
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val dataStoreModule = module {
    single { VRTXHOnboardingPrefs(androidContext()) }
}