package com.example.budgetplanner.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.budgetplanner.data.repository.SettingsRepository
import com.example.budgetplanner.domain.model.AppSettings
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SettingsUiState(
    val darkThemeEnabled: Boolean = false,
    val currencyCode: String = "USD",
    val isLoading: Boolean = false
)

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val settingsRepository: SettingsRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(SettingsUiState(isLoading = true))
    val uiState = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            settingsRepository.observeSettings().collectLatest { settings ->
                _uiState.update {
                    it.copy(
                        darkThemeEnabled = settings.darkThemeEnabled,
                        currencyCode = settings.currencyCode,
                        isLoading = false
                    )
                }
            }
        }
    }

    fun updateDarkTheme(enabled: Boolean) {
        viewModelScope.launch {
            val current = _uiState.value
            settingsRepository.saveSettings(
                AppSettings(
                    darkThemeEnabled = enabled,
                    currencyCode = current.currencyCode
                )
            )
        }
    }

    fun updateCurrency(currencyCode: String) {
        viewModelScope.launch {
            val current = _uiState.value
            settingsRepository.saveSettings(
                AppSettings(
                    darkThemeEnabled = current.darkThemeEnabled,
                    currencyCode = currencyCode
                )
            )
        }
    }
}
