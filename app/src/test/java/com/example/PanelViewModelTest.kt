package com.example

import com.example.ui.PanelFeedback
import com.example.ui.PanelViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class PanelViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun initialState_matchesDemoDefaults() {
        val viewModel = PanelViewModel()
        val state = viewModel.uiState.value

        assertFalse(state.aimbotEnabled)
        assertTrue(state.aimFovEnabled)
        assertEquals(90, state.fovSize)
        assertFalse(state.enemyLocationEnabled)
        assertFalse(state.silentAimEnabled)
        assertTrue(state.redNumberEnabled)
        assertEquals(2, state.activeOptionCount)
        assertFalse(state.isDemoApplied)
        assertNull(state.feedbackMessage)
    }

    @Test
    fun togglesAndReset_restoreDefaultValues() = runTest(testDispatcher) {
        val viewModel = PanelViewModel()

        viewModel.setAimbotEnabled(true)
        viewModel.setEnemyLocationEnabled(true)
        viewModel.setSilentAimEnabled(true)
        viewModel.updateFovSize(145)
        viewModel.applyDemo()

        var state = viewModel.uiState.value
        assertTrue(state.aimbotEnabled)
        assertEquals(145, state.fovSize)
        assertEquals(5, state.activeOptionCount)
        assertTrue(state.isDemoApplied)
        assertEquals(PanelFeedback.SETTINGS_UPDATED, state.feedbackMessage)

        viewModel.resetPanel()
        state = viewModel.uiState.value
        assertFalse(state.aimbotEnabled)
        assertTrue(state.aimFovEnabled)
        assertEquals(90, state.fovSize)
        assertFalse(state.enemyLocationEnabled)
        assertFalse(state.silentAimEnabled)
        assertTrue(state.redNumberEnabled)
        assertFalse(state.isDemoApplied)
        assertEquals(PanelFeedback.PANEL_RESET, state.feedbackMessage)

        advanceTimeBy(2700L)
        assertNull(viewModel.uiState.value.feedbackMessage)
    }
}
