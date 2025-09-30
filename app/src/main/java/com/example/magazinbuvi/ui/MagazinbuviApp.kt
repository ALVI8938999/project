package com.example.magazinbuvi.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.navArgument
import androidx.navigation.compose.rememberNavController
import com.example.magazinbuvi.ui.components.BottomNavigationBar
import com.example.magazinbuvi.ui.navigation.AppDestination
import com.example.magazinbuvi.ui.screens.AdminScreen
import com.example.magazinbuvi.ui.screens.CartScreen
import com.example.magazinbuvi.ui.screens.CatalogScreen
import com.example.magazinbuvi.ui.screens.CheckoutScreen
import com.example.magazinbuvi.ui.screens.LoginScreen
import com.example.magazinbuvi.ui.screens.OrdersScreen
import com.example.magazinbuvi.ui.screens.ProductDetailScreen
import com.example.magazinbuvi.ui.screens.ProfileScreen
import com.example.magazinbuvi.ui.screens.RegisterScreen
import com.example.magazinbuvi.ui.screens.SplashScreen
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MagazinbuviApp(viewModel: AppViewModel) {
    val navController = rememberNavController()
    val snackbarHostState = remember { SnackbarHostState() }

    val currentBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStackEntry?.destination?.route

    val userState by viewModel.currentUser.collectAsStateWithLifecycle()
    val catalogState by viewModel.catalogState.collectAsStateWithLifecycle()
    val cartState by viewModel.cartState.collectAsStateWithLifecycle()
    val ordersState by viewModel.ordersState.collectAsStateWithLifecycle()
    val profileState by viewModel.profileState.collectAsStateWithLifecycle()
    val adminState by viewModel.adminState.collectAsStateWithLifecycle()
    val message by viewModel.message.collectAsStateWithLifecycle()

    val inlineMessageRoutes = setOf(
        AppDestination.Login.route,
        AppDestination.Register.route,
        AppDestination.Profile.route,
        AppDestination.Checkout.route,
        AppDestination.Admin.route
    )

    LaunchedEffect(message, currentRoute) {
        val text = message
        if (!text.isNullOrBlank() && currentRoute !in inlineMessageRoutes) {
            snackbarHostState.showSnackbar(text)
            viewModel.clearMessage()
        }
    }

    LaunchedEffect(userState?.id) {
        if (userState != null && currentRoute in setOf(AppDestination.Login.route, AppDestination.Register.route)) {
            navController.navigate(AppDestination.Catalog.route) {
                popUpTo(AppDestination.Login.route) { inclusive = true }
                launchSingleTop = true
            }
        }
    }

    val showBottomBar = currentRoute in listOf(
        AppDestination.Catalog.route,
        AppDestination.Cart.route,
        AppDestination.Orders.route,
        AppDestination.Profile.route
    )

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        bottomBar = {
            if (showBottomBar) {
                BottomNavigationBar(
                    currentRoute = currentRoute,
                    onNavigate = { route ->
                        if (route != null && route != currentRoute) {
                            navController.navigate(route) {
                                launchSingleTop = true
                                restoreState = true
                                popUpTo(AppDestination.Catalog.route)
                            }
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = AppDestination.Splash.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(AppDestination.Splash.route) {
                SplashScreen(
                    isLoggedIn = userState != null,
                    onLoggedIn = {
                        navController.navigate(AppDestination.Catalog.route) {
                            popUpTo(AppDestination.Splash.route) { inclusive = true }
                        }
                    },
                    onLogin = {
                        navController.navigate(AppDestination.Login.route) {
                            popUpTo(AppDestination.Splash.route) { inclusive = true }
                        }
                    }
                )
            }
            composable(AppDestination.Login.route) {
                LoginScreen(
                    onLogin = { email, password -> viewModel.login(email, password) },
                    onNavigateToRegister = {
                        navController.navigate(AppDestination.Register.route)
                    },
                    message = message,
                    onMessageShown = viewModel::clearMessage
                )
            }
            composable(AppDestination.Register.route) {
                RegisterScreen(
                    onRegister = { name, email, phone, password, address ->
                        viewModel.register(name, email, phone, password, address)
                    },
                    onBackToLogin = { navController.popBackStack() },
                    message = message,
                    onMessageShown = viewModel::clearMessage
                )
            }
            composable(AppDestination.Catalog.route) {
                CatalogScreen(
                    state = catalogState,
                    onSearchChange = { query -> viewModel.updateFilter { it.copy(query = query) } },
                    onToggleFeatured = { onlyFeatured -> viewModel.updateFilter { it.copy(onlyFeatured = onlyFeatured) } },
                    onBrandSelected = { brand -> viewModel.updateFilter { it.copy(brand = brand) } },
                    onCategorySelected = { selectedCategory ->
                        viewModel.updateFilter { current -> current.copy(category = selectedCategory, subCategory = null) }
                    },
                    onSubCategorySelected = { sub -> viewModel.updateFilter { it.copy(subCategory = sub) } },
                    onProductSelected = { productId ->
                        navController.navigate(AppDestination.ProductDetails.createRoute(productId))
                    },
                    onAddToCart = { product ->
                        val size = product.sizes.firstOrNull()
                        if (size != null) {
                            viewModel.addToCart(product.id, size, 1)
                        }
                    }
                )
            }
            composable(
                route = AppDestination.ProductDetails.route,
                arguments = listOf(navArgument("productId") { type = NavType.IntType })
            ) { backStackEntry ->
                val productId = backStackEntry.arguments?.getInt("productId") ?: 0
                ProductDetailScreen(
                    product = viewModel.findProduct(productId),
                    onBack = { navController.popBackStack() },
                    onAddToCart = { size -> viewModel.addToCart(productId, size, 1) }
                )
            }
            composable(AppDestination.Cart.route) {
                CartScreen(
                    state = cartState,
                    onIncrement = { item -> viewModel.updateCartItem(item.product.id, item.size, item.quantity + 1) },
                    onDecrement = { item -> viewModel.updateCartItem(item.product.id, item.size, item.quantity - 1) },
                    onRemove = { item -> viewModel.removeCartItem(item.product.id, item.size) },
                    onCheckout = {
                        navController.navigate(AppDestination.Checkout.route)
                    }
                )
            }
            composable(AppDestination.Checkout.route) {
                CheckoutScreen(
                    cartState = cartState,
                    defaultAddress = profileState.user?.address.orEmpty(),
                    onConfirm = { address, payment ->
                        viewModel.placeOrder(address, payment)
                    },
                    message = message,
                    onMessageShown = viewModel::clearMessage,
                    onOrderSuccess = {
                        navController.navigate(AppDestination.Orders.route) {
                            popUpTo(AppDestination.Cart.route) { inclusive = true }
                            launchSingleTop = true
                        }
                    }
                )
            }
            composable(AppDestination.Orders.route) {
                OrdersScreen(state = ordersState)
            }
            composable(AppDestination.Profile.route) {
                ProfileScreen(
                    state = profileState,
                    message = message,
                    onMessageShown = viewModel::clearMessage,
                    onSave = { name, phone, address -> viewModel.updateProfile(name, phone, address) },
                    onLogout = {
                        viewModel.logout()
                        navController.navigate(AppDestination.Login.route) {
                            popUpTo(AppDestination.Catalog.route) { inclusive = true }
                        }
                    },
                    onOpenAdmin = if (userState?.isAdmin == true) {
                        {
                            navController.navigate(AppDestination.Admin.route)
                        }
                    } else null
                )
            }
            composable(AppDestination.Admin.route) {
                AdminScreen(
                    state = adminState,
                    message = message,
                    onMessageShown = viewModel::clearMessage,
                    onSaveProduct = { viewModel.saveProduct(it) },
                    onDeleteProduct = { viewModel.deleteProduct(it) },
                    onUpdateOrderStatus = { id, status -> viewModel.updateOrderStatus(id, status) },
                    onToggleUserAdmin = { id, isAdmin -> viewModel.updateUserAdmin(id, isAdmin) },
                    onCreateAdmin = { name, email, phone, password, address ->
                        viewModel.createAdmin(name, email, phone, password, address)
                    },
                    currentUserId = userState?.id
                )
            }
        }
    }

}
