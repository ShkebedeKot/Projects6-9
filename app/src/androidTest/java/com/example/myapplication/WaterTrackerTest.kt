package com.example.myapplication

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Rule
import org.junit.Test

class WaterTrackerTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testAddWaterButton() {
        composeTestRule.setContent {
            WaterTracker()
        }

        composeTestRule.onNodeWithText("0 мл").assertIsDisplayed()
        val addButton = composeTestRule.onNodeWithText("+250 мл")
        addButton.assertIsDisplayed()

        // Нажимаем 3 раза -> должно стать 750 мл
        repeat(3) {
            addButton.performClick()
        }
        composeTestRule.onNodeWithText("750 мл").assertIsDisplayed()
    }
    @Test
    fun testFinishDayAndStreakCounter() {
        composeTestRule.setContent {
            WaterTracker()
        }

        val addButton = composeTestRule.onNodeWithText("+250 мл")
        val finishDayButton = composeTestRule.onNodeWithText("Завершить день")

        finishDayButton.assertIsDisplayed()
        composeTestRule.onNodeWithText("Дней подряд (от 1500 мл): 0").assertIsDisplayed()

        repeat(6) {
            addButton.performClick()
        }
        finishDayButton.performClick()

        composeTestRule.onNodeWithText("0 мл").assertIsDisplayed()
        composeTestRule.onNodeWithText("Дней подряд (от 1500 мл): 1").assertIsDisplayed()
        
        addButton.performClick()
        finishDayButton.performClick()

        composeTestRule.onNodeWithText("Дней подряд (от 1500 мл): 0").assertIsDisplayed()
    }
}
