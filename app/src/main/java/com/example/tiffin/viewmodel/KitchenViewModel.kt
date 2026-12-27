
package com.example.tiffin.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tiffin.data.KitchenRepository
import com.example.tiffin.model.Kitchen
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

sealed interface KitchenUiState {
    data object Loading : KitchenUiState
    data class Success(val kitchens: List<Kitchen>) : KitchenUiState
    data class Error(val message: String) : KitchenUiState
}

class KitchenViewModel(
    private val repository: KitchenRepository
) : ViewModel() {

    private val _uiState =
        MutableStateFlow<KitchenUiState>(KitchenUiState.Loading)

    val uiState: StateFlow<KitchenUiState> = _uiState

    private var hasLoaded = false

    fun loadKitchens() {
        if (hasLoaded) return

        viewModelScope.launch {
            _uiState.value = KitchenUiState.Loading

            try {
                val kitchens = withContext(Dispatchers.IO) {
                    repository.getKitchens()
                }

                _uiState.value = KitchenUiState.Success(kitchens)
                hasLoaded = true

            } catch (e: Exception) {
                _uiState.value = KitchenUiState.Error(
                    e.message ?: "Something went wrong"
                )
            }
        }
    }

    fun retryLoading() {
        hasLoaded = false
        loadKitchens()
    }
}
