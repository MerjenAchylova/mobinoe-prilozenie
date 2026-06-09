package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import com.example.myapplication.ui.*
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    private val shopViewModel: ShopViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApplicationTheme {
                var isSplashFinished by remember { mutableStateOf(false) }

                if (!isSplashFinished) {
                    SplashScreen(onFinished = { isSplashFinished = true })
                } else {
                    val userState by shopViewModel.userState.collectAsStateWithLifecycle()

                    if (!userState.isLoggedIn) {
                        LoginScreen(viewModel = shopViewModel, onLoginSuccess = {})
                    } else {
                        MainAppScaffold(
                            navController = rememberNavController(),
                            viewModel = shopViewModel,
                            userState = userState
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun MainAppScaffold(
    navController: NavHostController,
    viewModel: ShopViewModel,
    userState: UserState
) {
    val items = listOf(
        Triple(AppRoutes.HOME, "Главная", Icons.Default.Home),
        Triple(AppRoutes.CATEGORIES, "Каталог", Icons.Default.List),
        Triple(AppRoutes.CART, "Корзина", Icons.Default.ShoppingCart),
        Triple(AppRoutes.PROFILE, "Профиль", Icons.Default.Person)
    )
    var selectedRoute by remember { mutableStateOf(AppRoutes.HOME) }

    Scaffold(
        bottomBar = {
            NavigationBar {
                items.forEach { (route, label, icon) ->
                    NavigationBarItem(
                        icon = { Icon(icon, label) },
                        label = { Text(label) },
                        selected = selectedRoute == route,
                        onClick = {
                            selectedRoute = route
                            navController.navigate(route) {
                                popUpTo(AppRoutes.HOME) { inclusive = false }
                                launchSingleTop = true
                            }
                        }
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = AppRoutes.HOME,
            modifier = Modifier.padding(padding)
        ) {
            composable(AppRoutes.HOME) {
                HomeScreen(
                    userName = userState.name,
                    viewModel = viewModel,
                    onNavigateToCatalog = {
                        navController.navigate(AppRoutes.CATEGORIES)
                    }
                )
            }

            composable(AppRoutes.CATEGORIES) {
                CategoriesScreen(
                    viewModel = viewModel,
                    onCategoryClick = { category ->
                        navController.navigate(AppRoutes.catalogRoute(category))
                    },
                    onCartClick = { navController.navigate(AppRoutes.CART) }
                )
            }

            composable(AppRoutes.CATALOG) { backStackEntry ->
                val category = backStackEntry.arguments?.getString("category") ?: return@composable
                CatalogScreen(
                    viewModel = viewModel,
                    category = category,
                    onBack = { navController.popBackStack() },
                    onProductClick = { id ->
                        navController.navigate(AppRoutes.detailRoute(id))
                    },
                    onCartClick = { navController.navigate(AppRoutes.CART) }
                )
            }

            composable(AppRoutes.DETAIL) { backStackEntry ->
                val id = backStackEntry.arguments?.getString("id") ?: return@composable
                ProductDetailScreen(
                    viewModel = viewModel,
                    productId = id,
                    onBack = { navController.popBackStack() },
                    onCartClick = { navController.navigate(AppRoutes.CART) }
                )
            }

            composable(AppRoutes.CART) {
                CartScreen(viewModel = viewModel, onBack = { navController.popBackStack() })
            }

            composable(AppRoutes.PROFILE) {
                ProfileScreen(viewModel = viewModel, userState = userState)
            }
        }
    }
}