package gbcorp.c002.vertexhalo.pro.di

import gbcorp.c002.vertexhalo.pro.ui.viewmodel.AppViewModel
import gbcorp.c002.vertexhalo.pro.ui.viewmodel.CartViewModel
import gbcorp.c002.vertexhalo.pro.ui.viewmodel.CheckoutViewModel
import gbcorp.c002.vertexhalo.pro.ui.viewmodel.VRTXHOnboardingVM
import gbcorp.c002.vertexhalo.pro.ui.viewmodel.OrderViewModel
import gbcorp.c002.vertexhalo.pro.ui.viewmodel.ProductDetailsViewModel
import gbcorp.c002.vertexhalo.pro.ui.viewmodel.ProductViewModel
import gbcorp.c002.vertexhalo.pro.ui.viewmodel.VRTXHSplashVM
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModule = module {
    viewModel {
        AppViewModel(
            cartRepository = get()
        )
    }

    viewModel {
        VRTXHSplashVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        VRTXHOnboardingVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        ProductViewModel(
            productRepository = get(),
            cartRepository = get(),
        )
    }

    viewModel {
        ProductDetailsViewModel(
            productRepository = get(),
            cartRepository = get(),
        )
    }

    viewModel {
        CheckoutViewModel(
            cartRepository = get(),
            productRepository = get(),
            orderRepository = get(),
        )
    }

    viewModel {
        CartViewModel(
            cartRepository = get(),
            productRepository = get(),
        )
    }

    viewModel {
        OrderViewModel(
            orderRepository = get(),
        )
    }
}