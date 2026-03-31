package com.example.nubankmobiletest.feature.links

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.TestDispatcher
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.rules.TestWatcher
import org.junit.runner.Description

@OptIn(ExperimentalCoroutinesApi::class)
class MainDispatcherRule(
    val testDispatcher: TestDispatcher = UnconfinedTestDispatcher()
) : TestWatcher() {
    override fun starting(description: Description) {
        // Redirects all calls to Dispatchers.Main to our test dispatcher
        Dispatchers.setMain(testDispatcher)
    }

    override fun finished(description: Description) {
        // Cleans up so other tests aren't affected
        Dispatchers.resetMain()
    }
}