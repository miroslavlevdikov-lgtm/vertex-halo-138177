package gbcorp.c002.vertexhalo.pro.di

import gbcorp.c002.vertexhalo.pro.data.repository.CartRepository
import gbcorp.c002.vertexhalo.pro.data.repository.VRTXHOnboardingRepo
import gbcorp.c002.vertexhalo.pro.data.repository.OrderRepository
import gbcorp.c002.vertexhalo.pro.data.repository.ProductRepository

import org.koin.core.qualifier.named
import org.koin.dsl.module

val dataModule = module {
    includes(databaseModule, dataStoreModule)

    single {
        VRTXHOnboardingRepo(
            vrtxhOnboardingStoreManager = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single { ProductRepository() }

    single {
        CartRepository(
            cartItemDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single {
        OrderRepository(
            orderDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }
}