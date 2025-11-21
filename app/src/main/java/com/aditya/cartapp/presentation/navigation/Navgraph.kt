package com.aditya.cartapp.presentation.navigation

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.aditya.cartapp.presentation.feature.cart.CartScreen
import com.aditya.cartapp.presentation.feature.product.ProductListScreen


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation(navController: NavHostController, modifier: Modifier) {


        NavHost(
            navController = navController,
            startDestination = Routes.ProductList,

            ) {

            composable<Routes.ProductList> {
                ProductListScreen(navController = navController)
            }

            composable<Routes.Cart> {
                CartScreen(navController = navController)
            }

    }


}