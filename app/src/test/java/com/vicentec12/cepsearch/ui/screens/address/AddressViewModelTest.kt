package com.vicentec12.cepsearch.ui.screens.address

import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd
import androidx.compose.runtime.snapshots.Snapshot
import com.google.gson.JsonSyntaxException
import com.vicentec12.cepsearch.R
import com.vicentec12.cepsearch.data.repository.AddressRepository
import com.vicentec12.cepsearch.ui.UiState
import com.vicentec12.cepsearch.ui.mappers.toUiModel
import com.vicentec12.cepsearch.ui.model.ErrorUiModel
import com.vicentec12.cepsearch.utils.mocks.mockAddressDto
import com.vicentec12.cepsearch.utils.rules.MainDispatcherRule
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import java.net.UnknownHostException
import kotlin.test.assertEquals
import kotlin.time.Duration.Companion.microseconds

@OptIn(ExperimentalCoroutinesApi::class)
class AddressViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val repository = mockk<AddressRepository>()
    private lateinit var viewModel: AddressViewModel

    @Before
    fun setUp() {
        viewModel = AddressViewModel(repository)
    }

    @Test
    fun `given getAddress when success with delay then state must be loading`() = runTest {
        // Arrange
        val cep = "00000-000"
        every { repository.getAddress(cep) } returns flow {
            delay(1.microseconds)
        }
        viewModel.searchState.setTextAndPlaceCursorAtEnd(cep)
        Snapshot.sendApplyNotifications()// remover
        // Act
        viewModel.getAddress()
        // Assert
        verify(exactly = 1) { repository.getAddress(cep) }
        assert(viewModel.uiState.value is UiState.Loading)
    }

    @Test
    fun `given getAddress when success then state must be success and returns AddressUiModel`() =
        runTest {
            // Arrange
            val cep = "00000-000"
            val dtoMock = mockAddressDto()
            every { repository.getAddress(cep) } returns flowOf(dtoMock)
            viewModel.searchState.setTextAndPlaceCursorAtEnd(cep)
            Snapshot.sendApplyNotifications() // remover
            // Act
            viewModel.getAddress()
            // Assert
            verify(exactly = 1) { repository.getAddress(cep) }
            assertEquals(
                dtoMock.toUiModel(),
                (viewModel.uiState.value as? UiState.Success<*>)?.result
            )
        }

    @Test
    fun `given getAddress when get address error then state must be error and returns AddressUiModel`() =
        runTest {
            // Arrange
            val cep = "00000-000"
            val expectedError = ErrorUiModel(R.string.address_error_request)
            every { repository.getAddress(cep) } returns flow {
                throw JsonSyntaxException("")
            }
            viewModel.searchState.setTextAndPlaceCursorAtEnd(cep)
            Snapshot.sendApplyNotifications() // remover
            // Act
            viewModel.getAddress()
            // Assert
            verify(exactly = 1) { repository.getAddress(cep) }
            assertEquals(expectedError, (viewModel.uiState.value as? UiState.Error)?.error)
        }

    @Test
    fun `given getAddress when get address network error then state must be error and returns AddressUiModel`() =
        runTest {
            // Arrange
            val cep = "00000-000"
            val expectedError = ErrorUiModel(R.string.address_error_no_conection)
            every { repository.getAddress(cep) } returns flow {
                throw UnknownHostException()
            }
            viewModel.searchState.setTextAndPlaceCursorAtEnd(cep)
            Snapshot.sendApplyNotifications() // remover
            // Act
            viewModel.getAddress()
            // Assert
            verify(exactly = 1) { repository.getAddress(cep) }
            assertEquals(expectedError, (viewModel.uiState.value as? UiState.Error)?.error)
        }

    @Test
    fun `given getAddress when cep is invalid then state must be error and returns ErrorUiModel`() =
        runTest {
            // Arrange
            val invalidCep = "00000-00"
            val expectedError = ErrorUiModel(R.string.address_error_cep_invalid)
            viewModel.searchState.setTextAndPlaceCursorAtEnd(invalidCep)
            Snapshot.sendApplyNotifications() // remover
            // Act
            viewModel.getAddress()
            // Assert
            verify(exactly = 0) { repository.getAddress(any()) }
            assertEquals(expectedError, (viewModel.uiState.value as? UiState.Error)?.error)
        }

    @Test
    fun `given clearSearchInputText then searchState must be empty state must be null`() =
        runTest {
            // Arrange
            val cep = "00000-000"
            val dtoMock = mockAddressDto()
            every { repository.getAddress(cep) } returns flowOf(dtoMock)
            viewModel.searchState.setTextAndPlaceCursorAtEnd(cep)
            Snapshot.sendApplyNotifications()
            viewModel.getAddress()
            advanceUntilIdle()
            // Act
            viewModel.clearSearchInputText()
            Snapshot.sendApplyNotifications()
            advanceUntilIdle()
            // Assert
            assertEquals("", viewModel.searchState.text)
            assertNull(viewModel.uiState.value)
        }
}