package com.vicentec12.cepsearch.data.repository

import com.vicentec12.cepsearch.data.remote.dto.AddressDto
import kotlinx.coroutines.flow.Flow

interface AddressRepository {
    fun getAddress(cep: String): Flow<AddressDto>
}
