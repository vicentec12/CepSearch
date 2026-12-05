package com.vicentec12.cepsearch.ui

import com.vicentec12.cepsearch.ui.model.ErrorUiModel

sealed interface UiState<out T> {
    object Loading : UiState<Nothing>
    class Success<T>(val result: T) : UiState<T>
    class Error(val error: ErrorUiModel) : UiState<Nothing>
}