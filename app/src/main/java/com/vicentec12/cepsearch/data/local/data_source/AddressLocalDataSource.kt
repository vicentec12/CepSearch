package com.vicentec12.cepsearch.data.local.data_source

import com.vicentec12.cepsearch.data.local.entity.AddressEntity
import kotlinx.coroutines.flow.Flow

interface AddressLocalDataSource {

    suspend fun getAddressByCep(cep: String): AddressEntity?

    suspend fun add(addressEntity: AddressEntity): Long
}