package com.vicentec12.cepsearch.ui.screens.address

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSearchBarState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.vicentec12.cepsearch.R
import com.vicentec12.cepsearch.ui.UiState
import com.vicentec12.cepsearch.ui.components.CenterCircularProgressIndicator
import com.vicentec12.cepsearch.ui.components.CepSearchBar
import com.vicentec12.cepsearch.ui.model.AddressUiModel
import com.vicentec12.cepsearch.ui.model.ErrorUiModel
import com.vicentec12.cepsearch.ui.theme.dimen4x
import com.vicentec12.cepsearch.ui.theme.dimen8x
import org.koin.androidx.compose.koinViewModel

@Composable
fun AddressRoute(
    modifier: Modifier = Modifier,
    viewModel: AddressViewModel = koinViewModel(),
) {
    val uiState = viewModel.uiState.collectAsStateWithLifecycle()
    AddressScreen(
        uiState = uiState.value,
        searchState = viewModel.searchState,
        onSearch = viewModel::getAddress,
        onClearInputText = viewModel::clearSearchInputText,
        modifier = modifier,
    )
}

@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun AddressScreen(
    uiState: UiState<AddressUiModel?>?,
    searchState: TextFieldState,
    onSearch: () -> Unit,
    onClearInputText: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val searchBarState = rememberSearchBarState()
    Scaffold(
        modifier = modifier,
        topBar = {
            CepSearchBar(
                state = searchBarState,
                inputState = searchState,
                onSearch = onSearch,
                onClearInputText = onClearInputText,
                modifier = Modifier.padding(dimen8x),
            )
        },
    ) { innerPadding ->
        AddressContent(
            uiState = uiState,
            modifier = modifier
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding)
                .imePadding(),
        )
    }
}

@Composable
private fun AddressContent(
    uiState: UiState<AddressUiModel?>?,
    modifier: Modifier = Modifier,
) {
    when (uiState) {
        is UiState.Success -> uiState.result?.let {
            AddressSuccess(
                address = it,
                modifier = modifier
            )
        }

        is UiState.Error -> AddressError(
            error = uiState.error,
            modifier = modifier,
        )

        is UiState.Loading -> CenterCircularProgressIndicator(
            modifier = modifier
        )

        else -> {}
    }
}

@Composable
private fun AddressSuccess(
    address: AddressUiModel,
    modifier: Modifier,
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(start = dimen8x, bottom = dimen8x, end = dimen8x)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(vertical = dimen4x)
        ) {
            AddressInfo(stringResource(R.string.address_label_cep), address.cep)
            AddressInfo(stringResource(R.string.address_label_publicPlace), address.publicPlace)
            AddressInfo(stringResource(R.string.address_label_complement), address.complement)
            AddressInfo(stringResource(R.string.address_label_district), address.district)
            AddressInfo(stringResource(R.string.address_label_city), address.city)
            AddressInfo(stringResource(R.string.address_label_state), address.state, false)
        }
    }
}

@Composable
private fun AddressInfo(
    title: String,
    description: String?,
    showDivider: Boolean = true,
) {
    if (description?.isNotEmpty() == true) {
        Text(
            text = title,
            modifier = Modifier.padding(top = dimen4x, end = dimen8x, start = dimen8x)
        )
        Text(
            text = description,
            modifier = Modifier.padding(bottom = dimen4x, end = dimen8x, start = dimen8x)
        )
        if (showDivider) {
            HorizontalDivider()
        }
    }
}

@Composable
private fun AddressError(
    error: ErrorUiModel,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(start = dimen8x, bottom = dimen8x, end = dimen8x)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(all = dimen4x),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = Icons.Outlined.WarningAmber,
                contentDescription = stringResource(R.string.address_error_icon_description),
                modifier = Modifier.size(64.dp),
            )
            Text(
                text = stringResource(error.message),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = dimen4x)
            )
        }
    }
}
