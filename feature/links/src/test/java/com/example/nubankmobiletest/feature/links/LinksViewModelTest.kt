package com.example.nubankmobiletest.feature.links

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.nubankmobiletest.domain.links.model.LinkModel
import com.example.nubankmobiletest.domain.links.model.OperationResult
import com.example.nubankmobiletest.domain.links.usecase.ShortenLinkUseCase
import com.example.nubankmobiletest.feature.links.viewmodel.LinksViewModel
import io.mockk.coEvery
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class LinksViewModelTest
{

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val shortenLinkUseCase = mockk<ShortenLinkUseCase>()
    private lateinit var viewModel: LinksViewModel

    @Before
    fun setup() {
        viewModel = LinksViewModel(shortenLinkUseCase)
    }

    @Test
    fun `when link is shortened, it is appended on the beginning of history links list`() = runTest {

        val originalUrl = "https://google.com"
        val shortUrl = "https://url-shortener-server.onrender.com/api/alias/12345"
        val alias = "12345"

        val linkModel = LinkModel(originalUrl, shortUrl, alias)
        val mockLinkResult = OperationResult.Success(linkModel)

        coEvery {
            shortenLinkUseCase(originalUrl)
        } returns mockLinkResult

        viewModel.onShortenClicked(originalUrl)

        val history = viewModel.historyLinks.value
        assertEquals(1, history.size)
        assertEquals(linkModel.originalURL, history[0].originalURL)
        assertEquals(linkModel.shortUrl, history[0].shortUrl)
        assertEquals(linkModel.alias, history[0].alias)

    }

    @Test
    fun `when shortening service fails, history links list remains unchanged, with zero items`() = runTest {

        val originalUrl = "https://google.com"
        val mockLinkResult = OperationResult.Error("HTTP 400 Bad Request")

        coEvery {
            shortenLinkUseCase(originalUrl)
        } returns mockLinkResult

        viewModel.onShortenClicked(originalUrl)

        val history = viewModel.historyLinks.value
        assertEquals(0, history.size)

    }

    @Test
    fun `when shortening service fails, errorEvent shows the correct message`() = runTest {

        val originalUrl = "https://google.com"
        val mockLinkResult = OperationResult.Error("URL shortening service unavailable !\n Try again!")

        coEvery {
            shortenLinkUseCase(originalUrl)
        } returns mockLinkResult

        var errorMessage = ""

        val job = launch (UnconfinedTestDispatcher()){
            viewModel.errorEvent.collect { errorMessage = it  }
        }

        viewModel.onShortenClicked(originalUrl)

        assertEquals("URL shortening service unavailable !\n Try again!", errorMessage)

        job.cancel()

    }
}