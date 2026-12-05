package com.vicentec12.cepsearch.utils

import android.content.Context
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.test.core.app.ApplicationProvider
import org.junit.Before
import org.junit.Rule
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(application = android.app.Application::class)
abstract class BaseScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()
    protected lateinit var context: Context

    @Before
    fun before() {
        context = ApplicationProvider.getApplicationContext()
        setUp()
    }

    protected open fun setUp() {}
}