package com.vicentec12.cepsearch.ui.screens.address

import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.clearText
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vicentec12.cepsearch.R
import com.vicentec12.cepsearch.data.repository.AddressRepository
import com.vicentec12.cepsearch.ui.UiState
import com.vicentec12.cepsearch.ui.mappers.toUiModel
import com.vicentec12.cepsearch.ui.model.AddressUiModel
import com.vicentec12.cepsearch.ui.model.ErrorUiModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch
import java.net.UnknownHostException

class AddressViewModel(
    private val repository: AddressRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<AddressUiModel?>?>(null)
    val uiState = _uiState.asStateFlow()

    val searchState = TextFieldState()
    private val cepSnapshotFlow = snapshotFlow { searchState.text.length }
        .distinctUntilChanged()

    init {
        viewModelScope.launch {
            cepSnapshotFlow.collect { length ->
                if (length == 0) {
                    _uiState.value = null
                }
            }
        }
    }

    fun getAddress() {
        if (_uiState.value !is UiState.Loading) {
            viewModelScope.launch {
                val cep = searchState.text.toString()
                if (isValidCep(cep)) {
                    repository.getAddress(cep)
                        .onStart { _uiState.value = UiState.Loading }
                        .map { it.toUiModel() }
                        .catch {
                            _uiState.value = UiState.Error(
                                getErrorUiEntity(it)
                            )
                        }
                        .collectLatest {
                            _uiState.value = UiState.Success(it)
                        }
                } else {
                    _uiState.value = UiState.Error(
                        ErrorUiModel(R.string.address_error_cep_invalid)
                    )
                }
            }
        }
    }

    fun clearSearchInputText() {
        searchState.clearText()
    }

    private fun isValidCep(cep: String) = Regex("^\\d{5}-\\d{3}$").matches(cep)

    private fun getErrorUiEntity(error: Throwable) = ErrorUiModel(
        when (error) {
            is UnknownHostException -> R.string.address_error_no_conection
            else -> R.string.address_error_request
        }
    )
}
