
package com.example.tiffin.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tiffin.data.Analytics
import com.example.tiffin.data.AppPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

sealed interface LaunchUiState {
    data object Loading : LaunchUiState
    data class Ready(val showPaywall: Boolean) : LaunchUiState
}

class AppLaunchViewModel(
    private val preferences: AppPreferences,
    private val analytics: Analytics
) : ViewModel() {

    private val _uiState =
        MutableStateFlow<LaunchUiState>(LaunchUiState.Loading)

    val uiState: StateFlow<LaunchUiState> = _uiState

    // Check launch count only once for each ViewModel instance
    private var initialized = false

    fun checkAppLaunch() {
        if (initialized) return
        initialized = true

        viewModelScope.launch {

            // Track app opening once per ViewModel instance
            analytics.trackEvent("app_opened")

            val isPaid = preferences.isPaid.first()

            if (isPaid) {
                _uiState.value = LaunchUiState.Ready(false)
                return@launch
            }

            // Increase launch count for this app launch
            preferences.incrementLaunchCount()

            val count = preferences.launchCount.first()

            // Show paywall on third launch
            _uiState.value = LaunchUiState.Ready(count >= 3)
        }
    }

    // Save demo purchase and track event after successful saving
    fun onPurchaseCompleted() {
        viewModelScope.launch {

            val purchaseTime = System.currentTimeMillis()

            // Save purchase status and timestamp in DataStore
            preferences.savePurchase(purchaseTime)

            // Track purchase only after DataStore save succeeds
            analytics.trackEvent("demo_purchase_completed")

            // Update the app state after purchase
            _uiState.value = LaunchUiState.Ready(false)
        }
    }
}
