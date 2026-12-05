package com.vicentec12.cepsearch.data.remote.data_source

import com.vicentec12.cepsearch.data.remote.dto.AddressDto

interface AddressRemoteDataSource {
    suspend fun getAddress(cep: String): AddressDto
}