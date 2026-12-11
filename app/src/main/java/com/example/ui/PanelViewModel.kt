package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class PanelViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(PanelUiState())
    val uiState: StateFlow<PanelUiState> = _uiState.asStateFlow()

    private var feedbackJob: Job? = null

    fun setAimbotEnabled(enabled: Boolean) {
        _uiState.update { it.copy(aimbotEnabled = enabled) }
    }

    fun setAimFovEnabled(enabled: Boolean) {
        _uiState.update { it.copy(aimFovEnabled = enabled) }
    }

    fun updateFovSize(size: Int) {
        val clamped = size.coerceIn(10, 180)
        _uiState.update { it.copy(fovSize = clamped) }
    }

    fun setEnemyLocationEnabled(enabled: Boolean) {
        _uiState.update { it.copy(enemyLocationEnabled = enabled) }
    }

    fun setSilentAimEnabled(enabled: Boolean) {
        _uiState.update { it.copy(silentAimEnabled = enabled) }
    }

    fun setRedNumberEnabled(enabled: Boolean) {
        _uiState.update { it.copy(redNumberEnabled = enabled) }
    }

    fun applyDemo() {
        _uiState.update {
            it.copy(
                isDemoApplied = true,
                feedbackMessage = PanelFeedback.SETTINGS_UPDATED
            )
        }
        scheduleFeedbackDismiss()
    }

    fun resetPanel() {
        _uiState.value = PanelUiState(
            feedbackMessage = PanelFeedback.PANEL_RESET
        )
        scheduleFeedbackDismiss()
    }

    private fun scheduleFeedbackDismiss() {
        feedbackJob?.cancel()
        feedbackJob = viewModelScope.launch {
            delay(2600L)
            _uiState.update { it.copy(feedbackMessage = null) }
        }
    }
}
