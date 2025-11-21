package com.aditya.cartapp.presentation.navigation

import kotlinx.serialization.Serializable


@Serializable
sealed class Routes {

    @Serializable
    object ProductList : Routes()

    @Serializable
    object Cart: Routes()


}