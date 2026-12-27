
package com.example.tiffin.ui.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

import com.example.tiffin.data.AppPreferences
import com.example.tiffin.data.KitchenRepository
import com.example.tiffin.data.LogcatAnalytics
import com.example.tiffin.ui.screens.*
import com.example.tiffin.viewmodel.*

object AppRoutes {
    const val KITCHENS = "kitchens"
    const val DETAIL = "detail/{kitchenId}"
    const val PAYWALL = "paywall"

    fun detail(kitchenId: Int) = "detail/$kitchenId"
}

@Composable
fun AppNavigation() {

    val context = LocalContext.current.applicationContext
    val navController = rememberNavController()

    // Initialize app preferences and kitchen repository
    val preferences = remember {
        AppPreferences(context)
    }

    val repository = remember {
        KitchenRepository(context)
    }

    // Create analytics logger
    val analytics = remember {
        LogcatAnalytics()
    }

    // Factory for KitchenViewModel
    val kitchenFactory = remember {
        object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(
                modelClass: Class<T>
            ): T {
                if (modelClass.isAssignableFrom(KitchenViewModel::class.java)) {
                    @Suppress("UNCHECKED_CAST")
                    return KitchenViewModel(repository) as T
                }
                throw IllegalArgumentException("Unknown ViewModel")
            }
        }
    }

    // Factory for AppLaunchViewModel
    val launchFactory = remember {
        object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(
                modelClass: Class<T>
            ): T {
                if (modelClass.isAssignableFrom(AppLaunchViewModel::class.java)) {
                    @Suppress("UNCHECKED_CAST")
                    return AppLaunchViewModel(
                        preferences,
                        analytics
                    ) as T
                }
                throw IllegalArgumentException("Unknown ViewModel")
            }
        }
    }

    // Create ViewModels
    val kitchenViewModel: KitchenViewModel = viewModel(
        factory = kitchenFactory
    )

    val launchViewModel: AppLaunchViewModel = viewModel(
        factory = launchFactory
    )

    // Observe kitchen loading state
    val kitchenState by kitchenViewModel.uiState.collectAsStateWithLifecycle()

    // Observe app launch state
    val launchState by launchViewModel.uiState.collectAsStateWithLifecycle()

    // Observe demo purchase status
    val isPaid by preferences.isPaid.collectAsStateWithLifecycle(
        initialValue = false
    )

    // Observe saved purchase timestamp
    val purchaseTime by preferences.purchaseTime.collectAsStateWithLifecycle(
        initialValue = 0L
    )

    // Load data and check launch count once
    LaunchedEffect(Unit) {
        launchViewModel.checkAppLaunch()
        kitchenViewModel.loadKitchens()
    }

    when (val state = launchState) {

        LaunchUiState.Loading -> {

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        is LaunchUiState.Ready -> {

            // Choose initial screen based on purchase and launch status
            val startRoute = if (state.showPaywall && !isPaid) {
                AppRoutes.PAYWALL
            } else {
                AppRoutes.KITCHENS
            }

            NavHost(
                navController = navController,
                startDestination = startRoute
            ) {

                // Kitchen List Screen
                composable(AppRoutes.KITCHENS) {

                    // Track when Kitchen List becomes visible
                    LaunchedEffect(Unit) {
                        analytics.trackEvent("kitchen_list_viewed")
                    }

                    when (val kitchen = kitchenState) {

                        KitchenUiState.Loading -> {
                            KitchenListScreen(
                                kitchens = emptyList(),
                                isLoading = true,
                                errorMessage = null,
                                onKitchenClick = {},
                                onRetry = {}
                            )
                        }

                        is KitchenUiState.Success -> {
                            KitchenListScreen(
                                kitchens = kitchen.kitchens,
                                isLoading = false,
                                errorMessage = null,

                                onKitchenClick = { id ->
                                    navController.navigate(
                                        AppRoutes.detail(id)
                                    )
                                },

                                onRetry = {
                                    kitchenViewModel.retryLoading()
                                }
                            )
                        }

                        is KitchenUiState.Error -> {
                            KitchenListScreen(
                                kitchens = emptyList(),
                                isLoading = false,
                                errorMessage = kitchen.message,
                                onKitchenClick = {},

                                onRetry = {
                                    kitchenViewModel.retryLoading()
                                }
                            )
                        }
                    }
                }

                // Kitchen Detail Screen
                composable(
                    route = AppRoutes.DETAIL,
                    arguments = listOf(
                        navArgument("kitchenId") {
                            type = NavType.IntType
                        }
                    )
                ) { entry ->

                    val kitchenId =
                        entry.arguments?.getInt("kitchenId")

                    val kitchens =
                        (kitchenState as? KitchenUiState.Success)
                            ?.kitchens.orEmpty()

                    val selectedKitchen =
                        kitchens.find { it.id == kitchenId }

                    if (selectedKitchen != null) {

                        // Track detail screen when selected kitchen changes
                        LaunchedEffect(selectedKitchen.id) {
                            analytics.trackEvent("kitchen_detail_viewed")
                        }

                        KitchenDetailScreen(
                            kitchen = selectedKitchen,
                            isPaid = isPaid,

                            onSubscribeClick = {

                                if (!isPaid) {

                                    // Track subscribe button click
                                    analytics.trackEvent("subscribe_clicked")

                                    navController.navigate(
                                        AppRoutes.PAYWALL
                                    )
                                }
                            }
                        )
                    }
                }

                // Paywall Screen
                composable(AppRoutes.PAYWALL) {

                    PaywallScreen(
                        purchaseTimeMillis = purchaseTime,

                        onPurchaseClick = {

                            // Save purchase and track after successful save
                            launchViewModel.onPurchaseCompleted()

                            // Return to Kitchen List and clear Paywall
                            navController.navigate(AppRoutes.KITCHENS) {

                                popUpTo(AppRoutes.PAYWALL) {
                                    inclusive = true
                                }

                                launchSingleTop = true
                            }
                        }
                    )
                }
            }
        }
    }
}
