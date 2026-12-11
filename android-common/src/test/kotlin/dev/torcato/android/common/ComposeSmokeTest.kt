package dev.torcato.android.common

import androidx.compose.material3.Text
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/** Proves the Compose + Robolectric unit-test setup works on the JVM. */
@RunWith(AndroidJUnit4::class)
public class ComposeSmokeTest {
    @get:Rule
    public val composeTestRule = createComposeRule()

    @Test
    public fun rendersComposeContent() {
        composeTestRule.setContent { Text("android-common") }

        composeTestRule.onNodeWithText("android-common").assertIsDisplayed()
    }
}
