package com.vicentec12.cepsearch.ui.mappers

import com.vicentec12.cepsearch.data.remote.dto.AddressDto
import com.vicentec12.cepsearch.ui.model.AddressUiModel

fun AddressDto.toUiModel() = AddressUiModel(
    cep = cep,
    publicPlace = publicPlace,
    complement = complement,
    district = district,
    city = city,
    state = state,
)