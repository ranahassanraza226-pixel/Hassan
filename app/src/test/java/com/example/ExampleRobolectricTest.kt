package com.example

import android.content.Context
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.test.core.app.ApplicationProvider
import com.example.ui.PanelScreen
import com.example.ui.theme.HassanPanelTheme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun readAppNameFromContext() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("Hassan Panel", appName)
    }

    @Test
    fun panelScreen_applyAndResetFlow_showsExpectedFeedback() {
        composeTestRule.setContent {
            HassanPanelTheme {
                PanelScreen()
            }
        }

        composeTestRule.onNodeWithText("HASSAN VVIP PANEL").assertIsDisplayed()
        composeTestRule.onNodeWithTag("fov_value_text").performScrollTo().assertIsDisplayed()

        composeTestRule.onNodeWithTag("switch_aimbot", useUnmergedTree = true).performScrollTo().performClick()
        composeTestRule.onNodeWithTag("apply_demo_button").performScrollTo().performClick()
        composeTestRule.onNodeWithTag("feedback_toast").performScrollTo().assertIsDisplayed()
        composeTestRule.onNodeWithText("Settings updated ✓").assertIsDisplayed()

        composeTestRule.onNodeWithTag("reset_panel_button").performScrollTo().performClick()
        composeTestRule.onNodeWithTag("feedback_toast").performScrollTo().assertIsDisplayed()
        composeTestRule.onNodeWithText("Panel reset ✓").assertIsDisplayed()
    }
}
