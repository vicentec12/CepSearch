package com.vicentec12.cepsearch.ui.screens.address

import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotDisplayed
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performImeAction
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextInput
import com.vicentec12.cepsearch.R
import com.vicentec12.cepsearch.data.repository.AddressRepository
import com.vicentec12.cepsearch.ui.UiState
import com.vicentec12.cepsearch.ui.components.TAG_CENTER_CIRCULAR_PROGRESS_INDICATOR
import com.vicentec12.cepsearch.ui.model.AddressUiModel
import com.vicentec12.cepsearch.ui.model.ErrorUiModel
import com.vicentec12.cepsearch.ui.theme.CepSearchTheme
import com.vicentec12.cepsearch.utils.BaseScreenTest
import com.vicentec12.cepsearch.utils.mocks.mockAddressUiModel
import com.vicentec12.cepsearch.utils.mocks.mockCityCepAddressUiModel
import io.mockk.mockk
import io.mockk.spyk
import io.mockk.verify
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class AddressScreenTest : BaseScreenTest() {

    private val repositoryMock = mockk<AddressRepository>(relaxed = true)
    private lateinit var addressViewModel: AddressViewModel

    override fun setUp() {
        addressViewModel = spyk(AddressViewModel(repositoryMock))
    }

    @Test
    fun `given any UI State then displays search bar`() {
        // Arrange
        setContent()
        // Act
        composeTestRule
            .onNodeWithText(context.getString(R.string.search_cep))
            .performTextInput("00000000")
        // Assert
        composeTestRule.onNodeWithText("00000-000").assertIsDisplayed()
    }

    @Test
    fun `given loading UI State then displays loading component`() {
        // Arrange
        val mockUiState = UiState.Loading
        setContent(mockUiState)
        // Assert
        composeTestRule
            .onNodeWithTag(TAG_CENTER_CIRCULAR_PROGRESS_INDICATOR)
            .assertIsDisplayed()
    }

    @Test
    fun `given success UI State then displays address details component`() {
        // Arrange
        val mockAddressUiModel = mockAddressUiModel()
        val mockUiState = UiState.Success(mockAddressUiModel)
        setContent(mockUiState)
        // Assert
        composeTestRule.onNodeWithText(mockAddressUiModel.cep).assertIsDisplayed()
        composeTestRule.onNodeWithText(context.getString(R.string.address_label_cep))
            .assertIsDisplayed()
        composeTestRule.onNodeWithText(mockAddressUiModel.district.orEmpty()).assertIsDisplayed()
        composeTestRule.onNodeWithText(context.getString(R.string.address_label_district))
            .assertIsDisplayed()
        composeTestRule.onNodeWithText(mockAddressUiModel.complement.orEmpty()).assertIsDisplayed()
        composeTestRule.onNodeWithText(context.getString(R.string.address_label_complement))
            .assertIsDisplayed()
        composeTestRule.onNodeWithText(mockAddressUiModel.publicPlace.orEmpty()).assertIsDisplayed()
        composeTestRule.onNodeWithText(context.getString(R.string.address_label_publicPlace))
            .assertIsDisplayed()
        composeTestRule.onNodeWithText(context.getString(R.string.address_label_city))
            .performScrollTo().assertIsDisplayed()
        composeTestRule.onNodeWithText(mockAddressUiModel.city).performScrollTo()
            .assertIsDisplayed()
        composeTestRule.onNodeWithText(context.getString(R.string.address_label_state))
            .performScrollTo().assertIsDisplayed()
        composeTestRule.onNodeWithText(mockAddressUiModel.state).performScrollTo()
            .assertIsDisplayed()
    }

    @Test
    fun `given success UI State when city cep then displays address details component without publicPlace, district and complement`() {
        // Arrange
        val mockAddressUiModel = mockCityCepAddressUiModel()
        val mockUiState = UiState.Success(mockAddressUiModel)
        setContent(mockUiState)
        // Assert
        composeTestRule.onNodeWithText(mockAddressUiModel.cep).assertIsDisplayed()
        composeTestRule.onNodeWithText(context.getString(R.string.address_label_cep))
            .assertIsDisplayed()
        composeTestRule.onNodeWithText(context.getString(R.string.address_label_district))
            .assertIsNotDisplayed()
        composeTestRule.onNodeWithText(context.getString(R.string.address_label_complement))
            .assertIsNotDisplayed()
        composeTestRule.onNodeWithText(context.getString(R.string.address_label_publicPlace))
            .assertIsNotDisplayed()
        composeTestRule.onNodeWithText(context.getString(R.string.address_label_city))
            .performScrollTo().assertIsDisplayed()
        composeTestRule.onNodeWithText(mockAddressUiModel.city).performScrollTo()
            .assertIsDisplayed()
        composeTestRule.onNodeWithText(context.getString(R.string.address_label_state))
            .performScrollTo().assertIsDisplayed()
        composeTestRule.onNodeWithText(mockAddressUiModel.state).performScrollTo()
            .assertIsDisplayed()
    }

    @Test
    fun `given error UI State then displays error component`() {
        // Arrange
        val mockErrorUiModel = ErrorUiModel(R.string.address_error_cep_invalid)
        val mockUiState = UiState.Error(mockErrorUiModel)
        setContent(mockUiState)
        // Assert
        composeTestRule.onNodeWithText(context.getString(R.string.address_error_cep_invalid))
            .assertIsDisplayed()
    }

    @Test
    fun `given search bar when click clear button then invokes onClearInputText`() {
        // Arrange
        var isClearInputTextClicked = false
        val mockTextFieldState = TextFieldState("00000-000")
        val onClearInputTextMock = {
            isClearInputTextClicked = true
        }
        setContent(
            searchState = mockTextFieldState,
            onClearInputText = onClearInputTextMock,
        )
        // Act
        composeTestRule.onNodeWithContentDescription(
            context.getString(R.string.search_clear_text)
        ).performClick()
        // Assert
        assertTrue(isClearInputTextClicked)
    }

    @Test
    fun `given search bar when search ime button then invokes onSearch`() {
        // Arrange
        var isImeSearchClicked = false
        val onSearch = {
            isImeSearchClicked = true
        }
        setContent(onSearch = onSearch)
        // Act
        composeTestRule
            .onNodeWithText(context.getString(R.string.search_cep))
            .performImeAction()
        // Assert
        assertTrue(isImeSearchClicked)
    }

    @Test
    fun `given AddressRoute when type on search bar then asserts view model searchState with mask`() {
        // Arrange
        setRouteContent()
        // Act
        composeTestRule
            .onNodeWithText(context.getString(R.string.search_cep))
            .performTextInput("00000000")
        // Assert
        assertEquals("00000-000", addressViewModel.searchState.text)
    }

    @Test
    fun `given AddressRoute when click on search bar clear text then view model searchState must be empty`() {
        // Arrange
        addressViewModel.searchState.setTextAndPlaceCursorAtEnd("00000-000")
        setRouteContent()
        // Act
        composeTestRule.onNodeWithContentDescription(
            context.getString(R.string.search_clear_text)
        ).performClick()
        // Assert
        verify(exactly = 1) { addressViewModel.clearSearchInputText() }
        assertTrue(addressViewModel.searchState.text.isEmpty())
    }

    @Test
    fun `given AddressRoute when ime search click then view model getAddress must be called`() {
        // Arrange
        addressViewModel.searchState.setTextAndPlaceCursorAtEnd("00000-000")
        setRouteContent()
        // Act
        composeTestRule.onNodeWithText("00000-000").performImeAction()
        // Assert
        verify(exactly = 1) { addressViewModel.getAddress() }
    }

    private fun setContent(
        uiState: UiState<AddressUiModel?>? = null,
        searchState: TextFieldState = TextFieldState(),
        onSearch: () -> Unit = {},
        onClearInputText: () -> Unit = {},
        modifier: Modifier = Modifier,
    ) {
        composeTestRule.setContent {
            CepSearchTheme {
                AddressScreen(
                    uiState = uiState,
                    searchState = searchState,
                    onSearch = onSearch,
                    onClearInputText = onClearInputText,
                    modifier = modifier,
                )
            }
        }
    }

    private fun setRouteContent() {
        composeTestRule.setContent {
            CepSearchTheme {
                AddressRoute(viewModel = addressViewModel)
            }
        }
    }
}