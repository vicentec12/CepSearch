package com.vicentec12.cepsearch.data.mapper

import com.vicentec12.cepsearch.data.local.entity.AddressEntity
import com.vicentec12.cepsearch.data.remote.dto.AddressDto

fun AddressEntity.toDto() = AddressDto(
    cep = cep,
    publicPlace = publicPlace,
    complement = complement,
    district = district,
    city = city,
    state = state,
)

fun AddressDto.toEntity() = AddressEntity(
    id = 0,
    cep = cep,
    publicPlace = publicPlace,
    complement = complement,
    district = district,
    city = city,
    state = state,
)
