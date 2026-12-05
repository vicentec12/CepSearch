package com.vicentec12.cepsearch.ui.model

data class AddressUiModel(
    val cep: String,
    val publicPlace: String?,
    val complement: String?,
    val district: String?,
    val city: String,
    val state: String,
)
