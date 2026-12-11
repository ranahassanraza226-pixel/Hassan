package com.example.ui

import androidx.compose.runtime.Immutable

enum class PanelFeedback {
    SETTINGS_UPDATED,
    PANEL_RESET
}

@Immutable
data class PanelUiState(
    val aimbotEnabled: Boolean = false,
    val aimFovEnabled: Boolean = true,
    val fovSize: Int = 90,
    val enemyLocationEnabled: Boolean = false,
    val silentAimEnabled: Boolean = false,
    val redNumberEnabled: Boolean = true,
    val isDemoApplied: Boolean = false,
    val feedbackMessage: PanelFeedback? = null
) {
    val activeOptionCount: Int
        get() = listOf(
            aimbotEnabled,
            aimFovEnabled,
            enemyLocationEnabled,
            silentAimEnabled,
            redNumberEnabled
        ).count { it }
}
