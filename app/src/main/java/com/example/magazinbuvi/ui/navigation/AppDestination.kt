package com.example.magazinbuvi.ui.navigation

sealed class AppDestination(val route: String) {
    object Splash : AppDestination("splash")
    object Login : AppDestination("login")
    object Register : AppDestination("register")
    object Catalog : AppDestination("catalog")
    object ProductDetails : AppDestination("product/{productId}") {
        fun createRoute(productId: Int) = "product/$productId"
    }
    object Cart : AppDestination("cart")
    object Checkout : AppDestination("checkout")
    object Orders : AppDestination("orders")
    object Profile : AppDestination("profile")
    object Admin : AppDestination("admin")
}
