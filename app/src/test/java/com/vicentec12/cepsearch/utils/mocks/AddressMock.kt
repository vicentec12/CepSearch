package com.vicentec12.cepsearch.utils.mocks

import com.vicentec12.cepsearch.data.local.entity.AddressEntity
import com.vicentec12.cepsearch.data.remote.dto.AddressDto
import com.vicentec12.cepsearch.ui.model.AddressUiModel

fun mockAddressDto() = AddressDto(
    cep = "00000-000",
    publicPlace = "Rua teste",
    complement = "teste",
    district = "Bairro Teste",
    city = "Cidade Teste",
    state = "Estado Teste,"
)

fun mockAddressEntity() = AddressEntity(
    id = 1,
    cep = "00000-000",
    publicPlace = "Rua teste",
    complement = "teste",
    district = "Bairro Teste",
    city = "Cidade Teste",
    state = "Estado Teste,"
)

fun mockAddressUiModel() = AddressUiModel(
    cep = "00000-000",
    publicPlace = "Rua teste",
    complement = "teste",
    district = "Bairro Teste",
    city = "Cidade Teste",
    state = "Estado Teste,"
)

fun mockCityCepAddressUiModel() = AddressUiModel(
    cep = "00000-000",
    publicPlace = null,
    complement = null,
    district = null,
    city = "Cidade Teste",
    state = "Estado Teste,"
)
